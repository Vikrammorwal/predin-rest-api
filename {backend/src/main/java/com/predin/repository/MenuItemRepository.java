package com.predin.repository;

import com.predin.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    List<MenuItem> findByRestaurantRestaurantId(Long restaurantId);
    List<MenuItem> findByRestaurantRestaurantIdAndIsAvailable(Long restaurantId, Integer isAvailable);
	long countByRestaurantRestaurantId(Long restId);
}
