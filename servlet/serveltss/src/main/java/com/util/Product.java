package com.util;

public class Product {
	private String id;
	private String name;
	private String category;
	private double price;
	private boolean available;
	
	
	public Product() {
		super();
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public Product(String id, String name, String category, double price, boolean available) {
		super();
		this.id = id;
		this.name = name;
		this.category = category;
		this.price = price;
		this.available = available;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public boolean isAvailable() {
		System.out.println(available);
		return available;
	}
	public void setAvailable(boolean available) {
		this.available = available;
	}
	
	
	
}
