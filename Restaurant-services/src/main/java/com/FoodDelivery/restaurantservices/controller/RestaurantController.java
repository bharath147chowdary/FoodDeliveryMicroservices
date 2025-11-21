package com.FoodDelivery.restaurantservices.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.FoodDelivery.restaurantservices.dtos.RequestRestaurantDto;
import com.FoodDelivery.restaurantservices.dtos.ResponceRestaurantDto;
import com.FoodDelivery.restaurantservices.service.RestroService;

import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/Restaurant")
public class RestaurantController {
	
	private RestroService restoService;
	RestaurantController(RestroService restoService){
		this.restoService=restoService;
	}
	
	@PostMapping("/add")
	public ResponseEntity<Object> addRestarent(@Valid @RequestBody RequestRestaurantDto resDto) {
		
		String str=restoService.addRestarent(resDto);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(str);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<ResponceRestaurantDto>> getAllRestarent() {
		List<ResponceRestaurantDto>  responceRequestList;
		responceRequestList = restoService.getAllRestarent();
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(responceRequestList); 
	}
	
	@GetMapping("/{restroId}")
	public ResponseEntity<ResponceRestaurantDto> getRestarentById(@PathVariable(value = "restroId") Long restroId) {
		ResponceRestaurantDto responceRequest;
		responceRequest = restoService.getRestarentById(restroId);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(responceRequest); 
	}
	
	@GetMapping("/name/{restroName}")
	public ResponseEntity<ResponceRestaurantDto> getRestarentByName(@PathParam(value = "restroName") String restroName) {
		ResponceRestaurantDto responceRequest;
		responceRequest = restoService.getRestarentByName(restroName);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(responceRequest); 
	}
	
	@DeleteMapping("/delete/{restroId}")
	public ResponseEntity<String> deleteRestarentById(@PathParam(value = "restroId") Long restroId) {
		String responceRequest;
		responceRequest = restoService.deleteRestarentById(restroId);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(responceRequest); 
	}
	

}
