package com.product.Product.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.product.Product.NoProductsPresentInDB;
import com.product.Product.ProductAlreadyExistException;
import com.product.Product.ProductNotFoundException;
import com.product.Product.dao.ProductDao;
import com.product.Product.dto.Product;

@Service
public class ProductService {
	@Autowired
	private ProductDao dao;
	
	public Product saveProduct(Product product) {
		Optional<Product> opt=dao.findProductById(product.getId());
		if(opt.isPresent())
			throw new ProductAlreadyExistException("Product already Present");
		return dao.saveProduct(product);
	}
	
	public Product findProduct(int id) {
		Optional<Product> opt=dao.findProductById(id);
		if(opt.isPresent())
			return opt.get();
		throw new ProductNotFoundException("Product not found");
	}
	
	public Product upadteProduct(Product product) {
		Optional<Product> opt=dao.findProductById(product.getId());
		if(opt.isPresent())
			return dao.updateProduct(product);
		throw new ProductNotFoundException("Product not exist");
	}
	
	public boolean removeProductById(int id) {
		Optional<Product> opt=dao.findProductById(id);
		if(opt.isPresent()) {
			dao.removeProduct(id);
			return true;
		}
		throw new ProductNotFoundException("Product Not Found with given id");
	}
	
	public List<Product> findAllProducts() {
		List<Product> products=dao.findAllProducts();
		if(products.isEmpty())
			throw new NoProductsPresentInDB("products table is empty");
		return products;
	}
	
	public Page<Product> getPages(Pageable pageable) {
		return dao.getPages(pageable);
	}
	
	public String removeAllProducts() {
		List<Product> products=dao.findAllProducts();
		if(products.isEmpty())
			throw new NoProductsPresentInDB("products table is already empty");
		dao.removeAllProducts();
		return "removed Successfully";
	}
}
