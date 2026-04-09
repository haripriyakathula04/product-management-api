package com.product.Product;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ProductExceptions {
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleProductNotFound(ProductNotFoundException e) {
		Map<String, Object> error=new HashMap<>();
		error.put("Error", e.getMessage());
		error.put("time", LocalTime.now());
		error.put("Status", HttpStatus.NOT_FOUND);
		
		ResponseEntity<Map<String, Object>> entity=new  ResponseEntity<Map<String,Object>>(error, HttpStatus.NOT_FOUND);
		return entity;
	}
	
	@ExceptionHandler(ProductAlreadyExistException.class)
	public ResponseEntity<Map<String, Object>> handleProductAlreadyExists(ProductAlreadyExistException e) {
		Map<String, Object> error=new HashMap<>();
		error.put("Error", e.getMessage());
		error.put("time", LocalTime.now());
		error.put("Status", HttpStatus.CONFLICT);
		
		ResponseEntity<Map<String, Object>> entity=new  ResponseEntity<Map<String,Object>>(error, HttpStatus.CONFLICT);
		return entity;
	}
	
	@ExceptionHandler(NoProductsPresentInDB.class)
	public ResponseEntity<Map<String, Object>> handleNoProductsPresent(NoProductsPresentInDB e) {
		Map<String, Object> error=new HashMap<>();
		error.put("Error", e.getMessage());
		error.put("time", LocalTime.now());
		error.put("Status", HttpStatus.NO_CONTENT);
		
		ResponseEntity<Map<String, Object>> entity=new  ResponseEntity<Map<String,Object>>(error, HttpStatus.NO_CONTENT);
		return entity;
	}
}
