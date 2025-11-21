package com.FoodDelivery.restaurantservices.dtos;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ResponceRestaurantDto {
	private Long restarentId;
	private String restarentName;
	private String location;
	private String restarentPhone;
	private String restarentEmail;
	List<ResponceIteamMenuDto> iteamMenu;
	public ResponceRestaurantDto(Long restarentId, String restarentName, String location, String restarentPhone,
			String restarentEmail, List<ResponceIteamMenuDto> iteamMenu) {
		super();
		this.restarentId = restarentId;
		this.restarentName = restarentName;
		this.location = location;
		this.restarentPhone = restarentPhone;
		this.restarentEmail = restarentEmail;
		this.iteamMenu = iteamMenu;
	}
	public Long getRestarentId() {
		return restarentId;
	}
	public void setRestarentId(Long restarentId) {
		this.restarentId = restarentId;
	}
	public String getRestarentName() {
		return restarentName;
	}
	public void setRestarentName(String restarentName) {
		this.restarentName = restarentName;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getRestarentPhone() {
		return restarentPhone;
	}
	public void setRestarentPhone(String restarentPhone) {
		this.restarentPhone = restarentPhone;
	}
	public String getRestarentEmail() {
		return restarentEmail;
	}
	public void setRestarentEmail(String restarentEmail) {
		this.restarentEmail = restarentEmail;
	}
	public List<ResponceIteamMenuDto> getIteamMenu() {
		return iteamMenu;
	}
	public void setIteamMenu(List<ResponceIteamMenuDto> iteamMenu) {
		this.iteamMenu = iteamMenu;
	}

	

}