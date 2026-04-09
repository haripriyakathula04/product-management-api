package com.product.Product;

public class NoProductsPresentInDB  extends RuntimeException{
	public  NoProductsPresentInDB(String message) {
		super(message);
	}

}
