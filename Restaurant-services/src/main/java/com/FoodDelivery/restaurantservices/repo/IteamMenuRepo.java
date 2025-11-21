package com.FoodDelivery.restaurantservices.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.FoodDelivery.restaurantservices.Dao.IteamMenu;

@Repository
public interface IteamMenuRepo extends JpaRepository<IteamMenu, Long> {
//	public List<IteamMenu> saveAllItems(Iterable<IteamMenu> entities);

}
