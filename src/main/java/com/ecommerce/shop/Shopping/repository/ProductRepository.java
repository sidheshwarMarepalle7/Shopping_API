package com.ecommerce.shop.Shopping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.shop.Shopping.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

}
