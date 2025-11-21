package com.FoodDelivery.restaurantservices.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Null;

public class IteamMenuDto {
	
	private String iteamName;
	
	@Min(value=1,message="Price should be atleast 1")
	private double iteamPrice;
	public IteamMenuDto(String iteamName, double iteamPrice) {
		super();
		this.iteamName = iteamName;
		this.iteamPrice = iteamPrice;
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
	
	

}
