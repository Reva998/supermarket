package com.flm.dop;

import jakarta.persistence.Id;

public class ProductModel {
	
	
		@Id
	private int product_id;
	@Override
		public String toString() {
			return "ProductEnt [product_id=" + product_id + ", product_name=" + product_name + ", product_qunatity="
					+ product_qunatity + ", product_location=" + product_location + "]";
		}
	public ProductModel() {
		
		}
	public ProductModel(int product_id, String product_name, int product_qunatity, String product_location) {
			
			this.product_id = product_id;
			this.product_name = product_name;
			this.product_qunatity = product_qunatity;
			this.product_location = product_location;
		}
	private String product_name;
	private int product_qunatity;
	private String product_location;
	public int getProduct_id() {
		return product_id;
	}
	public void setProduct_id(int product_id) {
		this.product_id = product_id;
	}
	public String getProduct_name() {
		return product_name;
	}
	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	}
	public int getProduct_qunatity() {
		return product_qunatity;
	}
	public void setProduct_qunatity(int product_qunatity) {
		this.product_qunatity = product_qunatity;
	}
	public String getProduct_location() {
		return product_location;
	}
	public void setProduct_location(String product_location) {
		this.product_location = product_location;
	}

	
}
