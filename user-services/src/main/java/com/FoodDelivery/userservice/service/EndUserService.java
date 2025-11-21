package com.FoodDelivery.userservice.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.FoodDelivery.userservice.Dtos.*;
import com.FoodDelivery.userservice.Dao.EndUsers;
import com.FoodDelivery.userservice.Exception.UserfoundException;
import com.FoodDelivery.userservice.Repository.UserRepo;

import jakarta.validation.Valid;

@Service
public class EndUserService {
	private UserRepo userRepo;
	
	EndUserService(UserRepo userRepo){
		this.userRepo=userRepo;
	}	
	


	public ResponseEntity<UserResponceDto> CreateUser( @Valid@RequestBody UserRequestDto userDto) {
		EndUsers endUser = null;
		if(userRepo.findbyUser_email(userDto.getUserEmail())!=null) {
			throw new UserfoundException("User with email "+userDto.getUserEmail()+" already exists");
		}else {
			endUser = new EndUsers(userDto.getUserName(),userDto.getUserEmail(),userDto.getUserPassword());
		}
		EndUsers resultendUser= userRepo.save(endUser); 
		UserResponceDto responseDto = new UserResponceDto(resultendUser.getUserId(),resultendUser.getUserName(),resultendUser.getUserEmail());
		
		
		return ResponseEntity.status(201).body(responseDto);
	}



	public ResponseEntity<List<UserResponceDto>> getAllUsers() {
		List<EndUsers> users = userRepo.findAll();
		List<UserResponceDto> userDtos = users.stream()
				.map(user -> new UserResponceDto(user.getUserId(), user.getUserName(), user.getUserEmail()))
				.toList();
		return ResponseEntity.status(HttpStatus.OK).body(userDtos);
	}



	public ResponseEntity<UserResponceDto> getUserById(long userId) {
		EndUsers users=userRepo.findById(userId).orElseThrow(()->new UserfoundException("User with id "+userId+" not found"));
		
		
		return ResponseEntity.status(HttpStatus.OK).body(new UserResponceDto(users.getUserId(),users.getUserName(),users.getUserEmail()));
	}
}
