package com.Ayan_Sports.entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String title;
	private String age;
	private double price;
	private double mrp;
	private String path;
	private String brand;
	private String category;
	private String description;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public double getMrp() {
		return mrp;
	}
	public void setMrp(double mrp) {
		this.mrp = mrp;
	}
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Product(int id, String title, String age, double price, double mrp, String path, String brand,
			String category, String description) {
		super();
		this.id = id;
		this.title = title;
		this.age = age;
		this.price = price;
		this.mrp = mrp;
		this.path = path;
		this.brand = brand;
		this.category = category;
		this.description = description;
	}
	@Override
	public String toString() {
		return "Product [id=" + id + ", title=" + title + ", age=" + age + ", price=" + price + ", mrp=" + mrp
				+ ", path=" + path + ", brand=" + brand + ", category=" + category + ", description=" + description
				+ "]";
	}
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
