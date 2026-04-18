package com.predin.service;

import com.predin.dto.DashboardResponse;
import com.predin.model.Restaurant;
import com.predin.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {
    @Autowired private RestaurantService restSvc;
    @Autowired private BookingRepository bookingRepo;
    @Autowired private TableRepository tableRepo;
    @Autowired private MenuItemRepository menuRepo;

    public DashboardResponse getDashboard(Long restId, String ownerEmail) {
        Restaurant r = restSvc.findById(restId);
        if (!r.getOwner().getEmail().equals(ownerEmail)) throw new RuntimeException("Not your restaurant");
        return DashboardResponse.builder()
            .restaurantName(r.getName()).restaurantCity(r.getCity())
            .totalBookings(bookingRepo.countByRestaurant(restId))
            .pendingBookings(bookingRepo.countByRestaurantAndStatus(restId,"PENDING"))
            .confirmedBookings(bookingRepo.countByRestaurantAndStatus(restId,"CONFIRMED"))
            .completedBookings(bookingRepo.countByRestaurantAndStatus(restId,"COMPLETED"))
            .cancelledBookings(bookingRepo.countByRestaurantAndStatus(restId,"CANCELLED"))
            .rejectedBookings(bookingRepo.countByRestaurantAndStatus(restId,"REJECTED"))
            .totalTables(tableRepo.countByRestaurantRestaurantId(restId))
            .availableTables(tableRepo.countByRestaurantRestaurantIdAndStatus(restId,"AVAILABLE"))
            .occupiedTables(tableRepo.countByRestaurantRestaurantIdAndStatus(restId,"OCCUPIED"))
            .totalMenuItems(menuRepo.countByRestaurantRestaurantId(restId))
            .build();
    }
}
