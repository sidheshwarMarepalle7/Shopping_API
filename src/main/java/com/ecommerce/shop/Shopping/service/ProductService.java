package com.ecommerce.shop.Shopping.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.shop.Shopping.entity.Product;
import com.ecommerce.shop.Shopping.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;

	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	public Product addProduct(Product product) {
		try {
		
			Product savedProduct = productRepository.save(product);
				System.err.println("added product: " + savedProduct.toString());
			if (savedProduct != null) {
				return savedProduct;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public Product getProductById(int id) {
		try {
			Optional<Product> product = productRepository.findById(id);
			if (product.isPresent()) {
				return product.get();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
