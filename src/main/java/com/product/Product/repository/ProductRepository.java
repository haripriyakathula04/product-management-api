package com.product.Product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.product.Product.dto.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{

}
