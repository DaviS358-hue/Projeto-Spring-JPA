package com.educandoweb.course.repositories;

import com.educandoweb.course.entites.Category;

import org.springframework.data.jpa.repository.JpaRepository;





public interface CategoryRepositories extends JpaRepository<Category, Long> {
	
	
}
