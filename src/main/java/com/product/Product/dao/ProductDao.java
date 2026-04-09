package com.product.Product.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.product.Product.dto.Product;
import com.product.Product.repository.ProductRepository;

@Repository
public class ProductDao {
	@Autowired
	private ProductRepository repository;
	
	public Product saveProduct(Product product) {
		return repository.save(product);
	}
	
	public Optional<Product> findProductById(int id) {
		return repository.findById(id);
	}
	
	public Product updateProduct(Product product) {
		return repository.save(product);
	}
	
	public void removeProduct(int id) {
		 repository.deleteById(id);
	}
	
	public List<Product> findAllProducts() {
		return repository.findAll();
	}
	
	//pagination
	public Page<Product> getPages(Pageable pageable) {
		return repository.findAll(pageable);
	}
	
	public void removeAllProducts() {
		repository.deleteAll();
	}
}
