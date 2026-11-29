package com.normal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.normal.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

}
