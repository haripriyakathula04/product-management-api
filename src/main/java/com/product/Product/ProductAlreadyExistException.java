package com.product.Product;

public class ProductAlreadyExistException extends RuntimeException{
	public  ProductAlreadyExistException(String message) {
		super(message);
	}

}
