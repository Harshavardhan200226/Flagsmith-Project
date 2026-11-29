package com.normal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.normal.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
