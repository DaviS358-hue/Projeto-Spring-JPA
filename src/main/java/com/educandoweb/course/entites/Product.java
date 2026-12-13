package com.educandoweb.course.entites;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.LongToDoubleFunction;
import org.hibernate.annotations.ManyToAny;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;


@Entity
@Table(name = "tb_product")
public class Product implements  Serializable{
	private static final long serialVersionUID = 1L;
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idLong;
	private String nameString;
	private String descriptionString;
	private Double priceDouble;
	private String imgUrlString;
	
	@ManyToMany
	@JoinTable(name = "tb_product_category",joinColumns = @JoinColumn(name = "product_id"),
	inverseJoinColumns = @JoinColumn(name = "category_id"))
	private Set<Category> categories = new HashSet<>();
	
	@OneToMany(mappedBy = "id.product")
	private Set<OrderItem> items = new HashSet<>();	
	public Product() {}
	
	
	public Product(Long idLong, String nameString, String descriptionString, Double priceDouble, String imgUrlString) {
		
		this.idLong = idLong;
		this.nameString = nameString;
		this.descriptionString = descriptionString;
		this.priceDouble = priceDouble;
		this.imgUrlString = imgUrlString;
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
	public String getDescriptionString() {
		return descriptionString;
	}
	public void setDescriptionString(String descriptionString) {
		this.descriptionString = descriptionString;
	}
	public Double getPriceDouble() {
		return priceDouble;
	}
	public void setPriceDouble(Double priceDouble) {
		this.priceDouble = priceDouble;
	}
	public String getImgUrlString() {
		return imgUrlString;
	}
	public void setImgUrlString(String imgUrlString) {
		this.imgUrlString = imgUrlString;
	}

	public Set<Category> getCategory(){
		return this.categories;
	}
	
	@JsonIgnore
	public Set<Order> getOrders(){
		Set<Order> set = new HashSet<>();
		for(OrderItem x : items) {
			set.add(x.getOrder());
		}
		
		return set;
	}

	
	
	//hasCode and equals()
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
		Product other = (Product) obj;
		return Objects.equals(idLong, other.idLong);
	}
	
}
