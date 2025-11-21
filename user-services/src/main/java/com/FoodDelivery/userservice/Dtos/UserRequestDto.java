package com.FoodDelivery.userservice.Dtos;

import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import io.micrometer.common.lang.NonNull;
import jakarta.validation.constraints.Pattern;
@Validated
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserRequestDto {

	
	@Pattern(regexp="^[a-zA-Z ]{2,30}$",message="Invalid name format")
	@NonNull
	private String userName;
	@Pattern(regexp="^(.+)@(.+)$",message="Invalid email format")
	private String userEmail;
	@Pattern(regexp="^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,20}$",message="Password must be 8-20 characters long, include at least one digit, one uppercase letter, one lowercase letter, one special character and have no spaces.")
	private String userPassword;
	
	
	
	public UserRequestDto( String userName, String userEmail, String userPassword) {
		super();
		this.userName = userName;
		this.userEmail = userEmail;
		this.userPassword = userPassword;
	}
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public String getUserPassword() {
		return userPassword;
	}
	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}
	@Override
	public String toString() {
		return "UserRequestDto [ userName=" + userName + ", userEmail=" + userEmail
				+ ", userPassword=" + userPassword + "]";
	}


}
