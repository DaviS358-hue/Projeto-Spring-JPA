package com.educandoweb.course.services;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.educandoweb.course.repositories.CategoryRepositories;
import com.educandoweb.course.entites.Category;

@Service
public class CategoryService {
	
	@Autowired
	private CategoryRepositories categoryRepositories;
	
	public  List<Category> findAll(){
		return this.categoryRepositories.findAll();
	}
	
	public Category findById(Long id) {
	 Optional<Category> obj = 	this.categoryRepositories.findById(id);
	 return obj.get();
	}
	
}
