package com.normal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.normal.model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long>{

}
