package com.Ayan_Sports.serviceIMPL;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Ayan_Sports.entites.Product;
import com.Ayan_Sports.repository.ProductRepository;
import com.Ayan_Sports.service.ProductService;

@Service
public class ProductServiceIMPL implements ProductService {
	
	@Autowired
	private ProductRepository repository;

	@Override
	public Product saveProduct(Product product) {
		// TODO Auto-generated method stub
		return repository.save(product);
	}

	@Override
	public List<Product> getAllProduct() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	@Override
	public Product getProductById(int id) {
		// TODO Auto-generated method stub
		return repository.findById(id).orElse(null);
	}

	@Override
	public void deleteById(int id) {
		// TODO Auto-generated method stub
		repository.deleteById(id);
	}

}
