package com.predin.repository;

import com.predin.model.RestaurantTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TableRepository extends JpaRepository<RestaurantTable, Long> {
    List<RestaurantTable> findByRestaurantRestaurantId(Long restaurantId);
    List<RestaurantTable> findByRestaurantRestaurantIdAndStatus(Long restaurantId, String status);

    @Query("SELECT t FROM RestaurantTable t WHERE t.restaurant.restaurantId = :restaurantId " +
           "AND t.status = 'AVAILABLE' " +
           "AND t.tableId NOT IN (" +
           "  SELECT b.table.tableId FROM Booking b " +
           "  WHERE b.restaurant.restaurantId = :restaurantId " +
           "  AND b.bookingDate = :date " +
           "  AND b.status IN ('PENDING','CONFIRMED')" +
           ")")
    List<RestaurantTable> findAvailableTables(Long restaurantId, LocalDate date);
	long countByRestaurantRestaurantId(Long restId);
	long countByRestaurantRestaurantIdAndStatus(Long restId, String string);
}
