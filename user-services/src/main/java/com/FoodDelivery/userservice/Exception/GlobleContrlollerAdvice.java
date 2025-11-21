package com.FoodDelivery.userservice.Exception;

//import org.apache.hc.core5.http.HttpStatus;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.FoodDelivery.userservice.Dtos.*;

@ControllerAdvice
public class GlobleContrlollerAdvice {
	
	@ExceptionHandler(UserfoundException.class)
	public ResponseEntity<com.FoodDelivery.userservice.Dtos.FailureDto> handleUserFoundException(UserfoundException ex) {
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new FailureDto(ex.getMessage().toString(), HttpStatus.NOT_FOUND, "UserAlready Exists"));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<FailureDto> handleUserFoundException(Exception ex) {
		
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new FailureDto(ex.getMessage().toString(), HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error"));
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<FailureDto> handleArgumentValidException(MethodArgumentNotValidException ex) {
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new FailureDto("Bad Request", HttpStatus.BAD_REQUEST,ex.getMessage().toString() ));
	}
	

}
