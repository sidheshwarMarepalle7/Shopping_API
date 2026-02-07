package com.ecommerce.shop.Shopping.dto;

import com.ecommerce.shop.Shopping.entity.Product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {

	private int statusCode;
	private String message;
	private Product product;

	public ProductResponse() {
		// TODO Auto-generated constructor stub
	}

	public ProductResponse(int statusCode, String message, Product product) {
		super();
		this.statusCode = statusCode;
		this.message = message;
		this.product = product;
	}

	public int getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	@Override
	public String toString() {
		return "ProductResponse [statusCode=" + statusCode + ", message=" + message + ", product=" + product + "]";
	}

}
