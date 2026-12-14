package com.educandoweb.course.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.educandoweb.course.entites.User;
import com.educandoweb.course.repositories.UserRepositories;

@Service
public class UserService {
	
	@Autowired
	private UserRepositories userRepositories;
	
	public  List<User> findAll(){
		return this.userRepositories.findAll();
	}
	
	public User findById(Long id) {
	 Optional<User> obj = 	this.userRepositories.findById(id);
	 return obj.get();
	}

	public User inser(User obj){
		return this.userRepositories.save(obj);
	}

	public void delete(Long id){
		this.userRepositories.deleteById(id);
	}
	
}
