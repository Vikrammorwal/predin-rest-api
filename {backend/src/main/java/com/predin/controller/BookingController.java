package com.predin.controller;
import com.predin.dto.*;
import com.predin.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="*")
public class BookingController {
    @Autowired private BookingService svc;

    @PostMapping("/customer/bookings")
    public ResponseEntity<ApiResponse<BookingResponse>> create(@Valid @RequestBody BookingRequest req, Authentication auth) {
        BookingResponse b = svc.create(req, auth.getName());
        return ResponseEntity.ok(ApiResponse.ok("Booking created! Code: "+b.getConfirmationCode(), b));
    }

    @GetMapping("/customer/bookings")
    public ResponseEntity<ApiResponse<List<BookingResponse>>> myBookings(Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Your bookings", svc.getCustomerBookings(auth.getName())));
    }

    @GetMapping("/customer/bookings/{id}")
    public ResponseEntity<ApiResponse<BookingResponse>> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Booking found", svc.getById(id)));
    }

    @DeleteMapping("/customer/bookings/{id}/cancel")
    public ResponseEntity<ApiResponse<BookingResponse>> cancel(@PathVariable Long id, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Booking cancelled", svc.cancel(id, auth.getName())));
    }

    @GetMapping("/owner/restaurants/{restId}/bookings")
    public ResponseEntity<ApiResponse<List<BookingResponse>>> restBookings(@PathVariable Long restId, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Bookings", svc.getRestaurantBookings(restId, auth.getName())));
    }

    @GetMapping("/owner/restaurants/{restId}/bookings/pending")
    public ResponseEntity<ApiResponse<List<BookingResponse>>> pending(@PathVariable Long restId, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Pending bookings", svc.getPending(restId, auth.getName())));
    }

    @PatchMapping("/owner/bookings/{id}/status")
    public ResponseEntity<ApiResponse<BookingResponse>> status(@PathVariable Long id,
            @Valid @RequestBody BookingStatusRequest req, Authentication auth) {
        return ResponseEntity.ok(ApiResponse.ok("Status updated to "+req.getStatus(),
            svc.updateStatus(id, req.getStatus(), auth.getName())));
    }
}
