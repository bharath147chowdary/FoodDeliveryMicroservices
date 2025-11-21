package com.FoodDelivery.restaurantservices.Dao;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class IteamMenu {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long iteamId;
	private String iteamName;
	private double iteamPrice;
	
	@ManyToOne()
	@JoinColumn(name="restaurant_id")
	private Restaurant restaurant;
	
	
	public IteamMenu() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public IteamMenu(String iteamName, double iteamPrice) {
		super();
		this.iteamName = iteamName;
		this.iteamPrice = iteamPrice;
	}
	public Long getIteamId() {
		return iteamId;
	}
	public void setIteamId(Long iteamId) {
		this.iteamId = iteamId;
	}
	public String getIteamName() {
		return iteamName;
	}
	public void setIteamName(String iteamName) {
		this.iteamName = iteamName;
	}
	public double getIteamPrice() {
		return iteamPrice;
	}
	public void setIteamPrice(double iteamPrice) {
		this.iteamPrice = iteamPrice;
	}

	public Restaurant getRestaurant() {
		return restaurant;
	}

	public void setRestaurant(Restaurant restaurant) {
		this.restaurant = restaurant;
	}
	
	
	
	
	
	
}
