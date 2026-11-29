package com.normal.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.apache.catalina.realm.JNDIRealm.User;

import jakarta.persistence.CascadeType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

public class Order {
@Id
@GeneratedValue(strategy=GenetationType.IDENTITY)
private Long orderId;
private LocalDate orderDate;
private BigDecimal totalAmount;
@Enumerated(EnumType.STRING)
private OrderStatus orderStatus;
@OneToMany(mappedBy="order", cascade=CascadeType.ALL,orphanRemoval=true)
private Set<OrderItem> orderItems=new HashSet<>();
@ManyToOne
@JoinColumn(name="user_id")
private User user;
}
