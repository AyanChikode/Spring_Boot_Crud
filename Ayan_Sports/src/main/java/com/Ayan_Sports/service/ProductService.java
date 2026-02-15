package com.Ayan_Sports.service;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.Ayan_Sports.entites.Product;

@Repository
public interface ProductService {
	
	Product saveProduct(Product product);
	
	List<Product> getAllProduct();
	
	Product getProductById(int id);
	
	void deleteById(int id);

}
