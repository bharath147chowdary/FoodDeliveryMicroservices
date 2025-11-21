package com.FoodDelivery.orderService.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Null;

public class IteamMenuDto {
	
	private long iteamId;
	private String iteamName;
	
	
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
	public long getIteamId() {
		return iteamId;
	}
	public void setIteamId(long iteamId) {
		this.iteamId = iteamId;
	}
	
	
	

}
