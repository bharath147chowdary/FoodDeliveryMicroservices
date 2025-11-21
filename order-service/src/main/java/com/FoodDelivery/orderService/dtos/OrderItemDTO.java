package com.FoodDelivery.orderService.dtos;

public class OrderItemDTO {

	private Long menuItemId;
    private int quantity;
	public OrderItemDTO(Long menuItemId, int quantity) {
		super();
		this.menuItemId = menuItemId;
		this.quantity = quantity;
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
    
    

    

}
  