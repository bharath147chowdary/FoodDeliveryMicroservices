package com.FoodDelivery.orderService.dao;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long menuItemId;
    private int quantity;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private OrderDetaill order;

    // No-arg constructor required by JPA
    public OrderItem() {
    }

	public OrderItem( Long menuItemId, int quantity, OrderDetaill order) {
		super();
		this.menuItemId = menuItemId;
		this.quantity = quantity;
		this.order = order;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getMenuItemId() {
		return menuItemId;
	}

	public void setMenuItemId(Long menuItemId) {
		this.menuItemId = menuItemId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public OrderDetaill getOrder() {
		return order;
	}

	public void setOrder(OrderDetaill order) {
		this.order = order;
	}
    
    

    

}