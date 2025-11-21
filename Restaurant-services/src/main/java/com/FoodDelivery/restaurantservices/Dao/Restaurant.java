package com.FoodDelivery.restaurantservices.Dao;

import java.util.List;

import org.hibernate.annotations.Cascade;
import org.springframework.stereotype.Service;

import com.FoodDelivery.restaurantservices.dtos.RequestRestaurantDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.validation.Valid;

@Entity
public class Restaurant {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String restaurantName;
	private String location;
	private String restaurantPhone;
	private String restaurantEmail;
	
	@OneToMany(mappedBy = "restaurant",cascade = jakarta.persistence.CascadeType.ALL,fetch = jakarta.persistence.FetchType.EAGER)
	 List<IteamMenu> iteamMenu;

	public Restaurant() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Restaurant( String restaurantName, String location, String restaurantPhone, String restaurantEmail,
			List<IteamMenu> iteamMenu) {
		super();
		this.restaurantName = restaurantName;
		this.location = location;
		this.restaurantPhone = restaurantPhone;
		this.restaurantEmail = restaurantEmail;
		this.iteamMenu = iteamMenu;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRestaurantName() {
		return restaurantName;
	}

	public void setRestaurantName(String restaurantName) {
		this.restaurantName = restaurantName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getRestaurantPhone() {
		return restaurantPhone;
	}

	public void setRestaurantPhone(String restaurantPhone) {
		this.restaurantPhone = restaurantPhone;
	}

	public String getRestaurantEmail() {
		return restaurantEmail;
	}

	public void setRestaurantEmail(String restaurantEmail) {
		this.restaurantEmail = restaurantEmail;
	}

	public List<IteamMenu> getIteamMenu() {
		return iteamMenu;
	}

	public void setIteamMenu(List<IteamMenu> iteamMenu) {
		this.iteamMenu = iteamMenu;
	}
	
	
	

}
