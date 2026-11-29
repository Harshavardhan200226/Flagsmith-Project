package com.normal.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.util.Arrays;
import java.util.List;

@Entity
@Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public String name;
    public String category;
    public double price;
    @Column(length = 500)
    public String description;
    public String emoji;
    @JsonIgnore
    @Column(name = "sizes")
    public String sizesCsv;
    public int stock;

    public Product() {}

    public Product(String name, String category, double price, String description,
                   String emoji, String sizesCsv, int stock) {
        this.name = name; this.category = category; this.price = price;
        this.description = description; this.emoji = emoji; this.sizesCsv = sizesCsv; this.stock = stock;
    }

    // The frontend expects "sizes" as a list
    @JsonProperty("sizes")
    public List<String> getSizes() { return Arrays.asList(sizesCsv.split(",")); }
}