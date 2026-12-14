package com.educandoweb.course.entites;

import java.io.Serializable;
import java.util.Objects;

import com.educandoweb.course.entites.pk.OrdemItemPK;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_order_item")
public class OrderItem implements  Serializable{

	private static final long serialVersionUID = 1L;
	
	@EmbeddedId
	private OrdemItemPK id = new OrdemItemPK();
	private Integer quanInteger;
	private Double priceDouble;
	
	public OrderItem(){
		
	}

	public OrderItem(Order order, Product product, Integer quanInteger, Double priceDouble) {
		this.id.setOrder(order);
		this.id.setProduct(product);
		this.quanInteger = quanInteger;
		this.priceDouble = priceDouble;
	}

	
	
	//get and setter
	@JsonIgnore
	public Order getOrder() {
		return id.getOrder();
	}

	public void setOrder(Order order) {
		id.setOrder(order);
	}
	
	
	public Product getProduct() {
		return id.getProduct();
	}

	public void setProduct(Product product) {
		id.setProduct(product);
	}

	public Integer getQuanInteger() {
		return quanInteger;
	}

	public void setQuanInteger(Integer quanInteger) {
		this.quanInteger = quanInteger;
	}

	public Double getPriceDouble() {
		return priceDouble;
	}

	public void setPriceDouble(Double priceDouble) {
		this.priceDouble = priceDouble;
	}
	

	public Double getSubTotal(){
		return priceDouble * quanInteger;
	}

	//hashCode and Equals
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		OrderItem other = (OrderItem) obj;
		return Objects.equals(id, other.id);
	}
	
	
	
	
	
	
}
