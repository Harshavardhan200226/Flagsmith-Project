package com.normal.entity;
 
import jakarta.persistence.*;
 
/** A booking request submitted from the website form. */
@Entity
@Table(name = "visit_requests")
public class VisitRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public String name;
    public String phone;
    @Column(length = 500)
    public String message;
    public String urgency;
    public String status = "new";
    public String created;
}
