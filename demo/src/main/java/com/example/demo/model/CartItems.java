package com.example.demo.model;


import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity 
@Table(name= "cart_items")
public class CartItems {

     @Id   
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

     @ManyToOne(optional = false)
@JoinColumn(name = "cart_id")
    private Cart cart_id ;

     @ManyToOne(optional = false)
@JoinColumn(name = "product_id")
    private Products product_id;
}
