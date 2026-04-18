package com.predin.service;

import com.predin.dto.*;
import com.predin.model.*;
import com.predin.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {
    @Autowired private BookingRepository bookingRepo;
    @Autowired private TableRepository tableRepo;
    @Autowired private UserRepository userRepo;
    @Autowired private RestaurantService restSvc;
    @Autowired private TableService tableSvc;
    @Autowired private MenuService menuSvc;

    @Transactional
    public BookingResponse create(BookingRequest req, String customerEmail) {
        User customer = userRepo.findByEmail(customerEmail).orElseThrow(() -> new RuntimeException("Customer not found"));
        Restaurant rest = restSvc.findById(req.getRestaurantId());
        RestaurantTable table = tableSvc.findById(req.getTableId());
        if (!table.getRestaurant().getRestaurantId().equals(rest.getRestaurantId()))
            throw new RuntimeException("Table does not belong to this restaurant");
        if (req.getGuests() > table.getCapacity())
            throw new RuntimeException("Guests exceed table capacity of " + table.getCapacity());
        Booking b = Booking.builder().customer(customer).restaurant(rest).table(table)
            .bookingDate(req.getBookingDate()).bookingTime(req.getBookingTime())
            .guests(req.getGuests()).specialRequests(req.getSpecialRequests()).status("PENDING").build();
        if (req.getMenuItemId() != null) b.setMenuItem(menuSvc.findById(req.getMenuItemId()));
        table.setStatus("RESERVED");
        tableRepo.save(table);
        return toResponse(bookingRepo.save(b));
    }

    public List<BookingResponse> getCustomerBookings(String email) {
        User c = userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("Not found"));
        return bookingRepo.findByCustomerUserIdOrderByCreatedAtDesc(c.getUserId())
            .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<BookingResponse> getRestaurantBookings(Long restId, String ownerEmail) {
        Restaurant r = restSvc.findById(restId);
        if (!r.getOwner().getEmail().equals(ownerEmail)) throw new RuntimeException("Not your restaurant");
        return bookingRepo.findByRestaurantRestaurantIdOrderByBookingDateDescCreatedAtDesc(restId)
            .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<BookingResponse> getPending(Long restId, String ownerEmail) {
        Restaurant r = restSvc.findById(restId);
        if (!r.getOwner().getEmail().equals(ownerEmail)) throw new RuntimeException("Not your restaurant");
        return bookingRepo.findByRestaurantRestaurantIdAndStatus(restId, "PENDING")
            .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public BookingResponse getById(Long id) { return toResponse(findById(id)); }

    @Transactional
    public BookingResponse updateStatus(Long id, String status, String ownerEmail) {
        Booking b = findById(id);
        if (!b.getRestaurant().getOwner().getEmail().equals(ownerEmail)) throw new RuntimeException("Not authorized");
        b.setStatus(status);
        RestaurantTable t = b.getTable();
        switch(status) {
            case "CONFIRMED"  -> t.setStatus("OCCUPIED");
            case "REJECTED","CANCELLED","COMPLETED" -> t.setStatus("AVAILABLE");
        }
        tableRepo.save(t);
        return toResponse(bookingRepo.save(b));
    }

    @Transactional
    public BookingResponse cancel(Long id, String customerEmail) {
        Booking b = findById(id);
        if (!b.getCustomer().getEmail().equals(customerEmail)) throw new RuntimeException("Not your booking");
        if (!b.getStatus().equals("PENDING")) throw new RuntimeException("Only PENDING bookings can be cancelled");
        b.setStatus("CANCELLED");
        b.getTable().setStatus("AVAILABLE");
        tableRepo.save(b.getTable());
        return toResponse(bookingRepo.save(b));
    }

    public Booking findById(Long id) {
        return bookingRepo.findById(id).orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public BookingResponse toResponse(Booking b) {
        BookingResponse r = new BookingResponse();
        r.setBookingId(b.getBookingId()); r.setConfirmationCode(b.getConfirmationCode());
        r.setStatus(b.getStatus()); r.setBookingDate(b.getBookingDate());
        r.setBookingTime(b.getBookingTime()); r.setGuests(b.getGuests());
        r.setSpecialRequests(b.getSpecialRequests());
        r.setCreatedAt(b.getCreatedAt()); r.setUpdatedAt(b.getUpdatedAt());
        r.setCustomerId(b.getCustomer().getUserId()); r.setCustomerName(b.getCustomer().getFullName());
        r.setCustomerPhone(b.getCustomer().getPhone());
        r.setRestaurantId(b.getRestaurant().getRestaurantId()); r.setRestaurantName(b.getRestaurant().getName());
        r.setRestaurantAddress(b.getRestaurant().getAddress()); r.setRestaurantCity(b.getRestaurant().getCity());
        r.setTableId(b.getTable().getTableId()); r.setTableNumber(b.getTable().getTableNumber());
        r.setTableCapacity(b.getTable().getCapacity());
        if (b.getMenuItem() != null) {
            r.setMenuItemId(b.getMenuItem().getMenuId()); r.setMenuItemName(b.getMenuItem().getItemName());
            r.setMenuItemPrice(b.getMenuItem().getPrice());
        }
        return r;
    }

    public long count(Long restId) { return bookingRepo.countByRestaurant(restId); }
    public long countStatus(Long restId, String s) { return bookingRepo.countByRestaurantAndStatus(restId, s); }
}
