package com.educandoweb.course.entites;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "tb_category")
public class Category implements Serializable{
	private static final long serialVersionUID = 1L;
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idLong;
	private String nameString;
	
	@JsonIgnore
	@ManyToMany(mappedBy = "categories" )
	private Set<Product> products = new HashSet<>();
	
	public Category() {}

	public Category(Long idLong, String nameString) {
		this.idLong = idLong;
		this.nameString = nameString;
	}

	//get and setter
	public Long getIdLong() {
		return idLong;
	}

	public void setIdLong(Long idLong) {
		this.idLong = idLong;
	}

	public String getNameString() {
		return nameString;
	}

	public void setNameString(String nameString) {
		this.nameString = nameString;
	}
	
	public Set<Product> getProducts(){
		return this.products;
	}

	//hashCode and Equals
	@Override
	public int hashCode() {
		return Objects.hash(idLong);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Category other = (Category) obj;
		return Objects.equals(idLong, other.idLong);
	}

	
	
	
}
	
	
