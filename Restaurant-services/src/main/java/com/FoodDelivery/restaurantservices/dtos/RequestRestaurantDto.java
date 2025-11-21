package com.FoodDelivery.restaurantservices.dtos;

import java.util.List;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RequestRestaurantDto {
	@NotNull
	@Size(min=3,message="Restarent name should have atleast 3 characters")
	private String restarentName;
	private String location;
	private String restarentPhone;
	@Pattern(regexp="^(.+)@(.+)$",message="Invalid email format")
	private String restarentEmail;
	List<IteamMenuDto> iteamMenu;
	public RequestRestaurantDto(
			String restarentName,
			String location, String restarentPhone,String restarentEmail,
//			@Pattern(regexp = "^(.+)@(.+)$", message = "Invalid email format") String restarentEmail,
			List<IteamMenuDto> iteamMenu) {
		super();
		this.restarentName = restarentName;
		this.location = location;
		this.restarentPhone = restarentPhone;
		this.restarentEmail = restarentEmail;
		this.iteamMenu = iteamMenu;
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
	public List<IteamMenuDto> getIteamMenu() {
		return iteamMenu;
	}
	public void setIteamMenu(List<IteamMenuDto> iteamMenu) {
		this.iteamMenu = iteamMenu;
	}
	@Override
	public String toString() {
		return "RequestRestarentDto  [restarentName=" + restarentName + ", location=" + location + ", restarentPhone="
				+ restarentPhone + ", restarentEmail=" + restarentEmail + ", iteamMenu=" + iteamMenu + "]";
	}
	
	
	
	
	}