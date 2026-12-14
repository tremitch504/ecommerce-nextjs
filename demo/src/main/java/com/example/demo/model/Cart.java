package com.example.demo.model;

import java.time.LocalDateTime;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
@Entity 
@Table(name= "cart")
public class Cart {

     @Id 
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//Many Carts belong to a user
 @ManyToOne(optional = false)
@JoinColumn(name = "user_id")
    private User user_id;

@CreationTimestamp
 @Column(name = "created_at", updatable = false)
@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
private LocalDateTime createdAt;
      

//List of Cart items that belong to a Cart
@OneToMany(mappedBy = "cart_id", cascade = CascadeType.REMOVE, orphanRemoval = true)
private List<CartItems> cartItems = new ArrayList<>();
}

