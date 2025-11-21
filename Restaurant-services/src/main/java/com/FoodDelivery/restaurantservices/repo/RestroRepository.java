package com.FoodDelivery.restaurantservices.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.FoodDelivery.restaurantservices.Dao.Restaurant;

public interface RestroRepository extends JpaRepository<Restaurant, Long> {
	Restaurant findByRestaurantName(String restaurantName);
	@Query("SELECT CASE WHEN COUNT(r) > 0 THEN true ELSE false END FROM Restaurant r WHERE r.restaurantName = :restarentName")
	boolean existsByRestaurantName(String restarentName);
	
	
	
}
