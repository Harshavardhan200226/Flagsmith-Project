package com.normal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.normal.model.Image;

public interface ImageRepository extends JpaRepository<Image, Long> {

}
