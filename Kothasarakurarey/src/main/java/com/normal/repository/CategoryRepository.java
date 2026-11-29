package com.normal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.normal.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{

}
