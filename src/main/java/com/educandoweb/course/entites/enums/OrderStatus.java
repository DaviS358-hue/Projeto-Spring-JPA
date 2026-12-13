package com.educandoweb.course.entites.enums;

public enum OrderStatus {
	
	WAITING_PAYMENT(1),
	PAID(2),
	SHIPPED(3),
	DELIVERED(4),
	CANCELED(5);
	
	private int code;
	
	private OrderStatus(int code) {
		this.code = code;  
	}
	
	public int getCode() {
		return this.code;
	}

	public static OrderStatus valueOf(int code) {
		for(OrderStatus valueOrderStatus : OrderStatus.values()) {
			if(valueOrderStatus.getCode() == code) {
				return valueOrderStatus;
			}
		}
		
		throw new IllegalArgumentException("Invalid OrderStatus code" );
	}
}
