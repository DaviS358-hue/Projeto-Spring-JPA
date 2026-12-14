package com.educandoweb.course.services;

import java.util.EmptyStackException;
import java.util.List;
import java.util.Optional;

import com.educandoweb.course.services.Exception.DataBaseException;
import com.educandoweb.course.services.Exception.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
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
	 return obj.orElseThrow(() -> new ResourceNotFoundException(id));
	}

	public User inser(User obj){
		return this.userRepositories.save(obj);
	}

	public void delete(Long id){
		try{
			this.userRepositories.deleteById(id);
		}catch (EmptyStackException e){
			throw new ResourceNotFoundException(id);
		} catch (DataIntegrityViolationException e) {
			throw new DataBaseException(e.getMessage());
		}
	}

	public User update(Long id,User obj){
		try{
			User entity = this.userRepositories.getReferenceById(id);
			update(entity,obj);
			return this.userRepositories.save(entity);
		}catch (EntityNotFoundException e){
			throw  new ResourceNotFoundException(e.getMessage());
		}
	}

	private void update(User entity, User obj){
		entity.setName(obj.getName());
		entity.setEmail(obj.getEmail());
		entity.setPhone(obj.getPhone());
	}
	
}
