package com.predin.repository;

import com.predin.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByCustomerUserIdOrderByCreatedAtDesc(Long customerId);
    List<Booking> findByRestaurantRestaurantIdOrderByBookingDateDescCreatedAtDesc(Long restaurantId);
    List<Booking> findByRestaurantRestaurantIdAndStatus(Long restaurantId, String status);

    @Query("SELECT COUNT(b) FROM Booking b WHERE b.restaurant.restaurantId = :restaurantId AND b.status = :status")
    long countByRestaurantAndStatus(Long restaurantId, String status);

    @Query("SELECT COUNT(b) FROM Booking b WHERE b.restaurant.restaurantId = :restaurantId")
    long countByRestaurant(Long restaurantId);
}
