package com.FoodDelivery.userservice.userController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.FoodDelivery.userservice.Dtos.UserRequestDto;
import com.FoodDelivery.userservice.Dtos.UserResponceDto;
import com.FoodDelivery.userservice.service.EndUserService;

import io.swagger.v3.oas.annotations.Operation;

@RestController

@RequestMapping("/users")
public class controller {

	@Autowired
	private EndUserService endUserService;
	@PostMapping("/register")
	public ResponseEntity<UserResponceDto> CreateUser(@Validated @RequestBody UserRequestDto userDto) {

		return endUserService.CreateUser(userDto);
	}
	
	@GetMapping("/All")
	public ResponseEntity<List<UserResponceDto>> getAllUsers() {
	    return endUserService.getAllUsers();
	}
	
	@GetMapping("/User/{userId}")
	public ResponseEntity<UserResponceDto> getUserId(@PathVariable long userId){
		return endUserService.getUserById(userId);
	}
}
