package com.Ayan_Sports.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Ayan_Sports.Dto.ProductDto;
import com.Ayan_Sports.entites.Product;
import com.Ayan_Sports.service.ProductService;

@RestController
@RequestMapping("/products")
@CrossOrigin
public class ProductController {

	@Autowired
	private ProductService service;
	
	@PostMapping("/register")
	public ResponseEntity<Product>saveProduct(@RequestBody ProductDto productDto){
		Product product = new Product();
		product.setTitle(productDto.getTitle());
		product.setAge(productDto.getAge());
		product.setPrice(productDto.getPrice());
		product.setMrp(productDto.getMrp());
		product.setPath(productDto.getPath());
		product.setBrand(productDto.getBrand());
		product.setCategory(productDto.getCategory());
		product.setDescription(productDto.getDescription());
		
		Product savedProduct = service.saveProduct(product);
		return new ResponseEntity<>(savedProduct, HttpStatus.OK);
	}
	
	@GetMapping("/list")
	public ResponseEntity<List<Product>>getListOfAllProduct(){
		List<Product> products = service.getAllProduct();
		
		if(products == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(products,HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Product>getProductByid(@PathVariable("id") int id){
		Product product = service.getProductById(id);
		if(product == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(product,HttpStatus.OK);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteProductById(@PathVariable("id") int id) {

	    Product product = service.getProductById(id);  
	    if (product == null) {
	        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	    }

	    service.deleteById(id);   

	    return new ResponseEntity<>(HttpStatus.OK);
	}
	
	 @PutMapping("/update/{id}")
	    public ResponseEntity<Product> updateProduct(
	            @PathVariable int id,
	            @RequestBody ProductDto productDto) {

	        Product product = service.getProductById(id);

	        if (product == null) {
	            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	        }

	        product.setTitle(productDto.getTitle());
	        product.setAge(productDto.getAge());
	        product.setPrice(productDto.getPrice());
	        product.setMrp(productDto.getMrp());
	        product.setPath(productDto.getPath());
	        product.setBrand(productDto.getBrand());
	        product.setCategory(productDto.getCategory());
	        product.setDescription(productDto.getDescription());

	        Product updatedProduct = service.saveProduct(product);

	        return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
	    }
	}
