package com.educandoweb.course.services;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.educandoweb.course.repositories.CategoryRepositories;
import com.educandoweb.course.repositories.ProductRepositories;
import com.educandoweb.course.entites.Category;
import com.educandoweb.course.entites.Product;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepositories productRepositories;
	
	public  List<Product> findAll(){
		return this.productRepositories.findAll();
	}
	
	public Product findById(Long id) {
	 Optional<Product> obj = 	this.productRepositories.findById(id);
	 return obj.get();
	}
	
}
