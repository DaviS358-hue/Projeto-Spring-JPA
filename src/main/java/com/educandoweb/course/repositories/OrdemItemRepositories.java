package com.educandoweb.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.educandoweb.course.entites.OrderItem;



public interface OrdemItemRepositories extends JpaRepository<OrderItem, Long> {
	
	
}
