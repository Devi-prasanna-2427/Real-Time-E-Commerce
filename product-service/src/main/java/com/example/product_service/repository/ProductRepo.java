package com.example.product_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.product_service.Entity.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {
	   List<Product> findByName(String name);

	    List<Product> findByPriceGreaterThan(double price);
}
