package com.ecommerce.shop.Shopping.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties.Http;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.shop.Shopping.dto.ProductResponse;
import com.ecommerce.shop.Shopping.entity.Product;
import com.ecommerce.shop.Shopping.service.ProductService;

import jakarta.servlet.http.HttpServlet;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@PostMapping("/add")
	public ProductResponse addProduct(@RequestBody Product product) {
		
		Product addedProduct = productService.addProduct(product);
		if (addedProduct != null) {
			System.err.println("saved product: " + addedProduct.toString());
			return new ProductResponse(200, "Product added successfully", addedProduct);
		} else {
			return new ProductResponse(400, "Failed to add product", product);
		}
	}

	@GetMapping("/item/{id}")
	public ProductResponse getProductById(@PathVariable("id") int id) {
		Product product = productService.getProductById(id);
		if (product != null) {
			return new ProductResponse(200, "Product fetched successfully", product);
		} else {
			return new ProductResponse(400, "Product not available", product);
		}

	}
}
