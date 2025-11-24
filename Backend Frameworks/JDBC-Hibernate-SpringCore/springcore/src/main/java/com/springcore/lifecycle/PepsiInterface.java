package com.springcore.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class PepsiInterface implements InitializingBean,DisposableBean {
	private double price;

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public PepsiInterface() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "PepsiInterface [price=" + price + "]";
	}

	@Override
	public void destroy() throws Exception {
		System.out.println("Pepsi started");
		
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("Pepsi Destroyed");
		
	}
	
	
	
	
	
	

}
