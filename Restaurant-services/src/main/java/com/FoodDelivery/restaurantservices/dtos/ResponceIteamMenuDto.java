package com.FoodDelivery.restaurantservices.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Null;

public class ResponceIteamMenuDto {
	
	private long iteamId;
	private String iteamName;
	private double iteamPrice;
	public ResponceIteamMenuDto(long iteamId, String iteamName, double iteamPrice) {
		super();
		this.iteamId = iteamId;
		this.iteamName = iteamName;
		this.iteamPrice = iteamPrice;
	}
	public long getIteamId() {
		return iteamId;
	}
	public void setIteamId(long iteamId) {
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
	
	
	
	
	
	

}
