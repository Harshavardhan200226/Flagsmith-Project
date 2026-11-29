package com.normal.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public Long productId;
    public String name;
    public String size;
    public int qty;
    public double price;
}
