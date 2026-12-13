package com.educandoweb.course.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.educandoweb.course.entites.Order;

import com.educandoweb.course.repositories.OrderRepositories;

@Service
public class OrderService {
	
	@Autowired
	private OrderRepositories orderRepositories;
	
	public  List<Order> findAll(){
		return this.orderRepositories.findAll();
	}
	
	public Order findById(Long id) {
	 Optional<Order> obj = 	this.orderRepositories.findById(id);
	 return obj.get();
	}
	
}
