package com.normal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.normal.entity.ShopOrder;

public interface OrderRepository extends JpaRepository<ShopOrder, Long> {
    List<ShopOrder> findByUserIdOrderByIdDesc(Long userId);
}