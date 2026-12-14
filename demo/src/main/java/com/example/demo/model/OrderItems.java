package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Entity 
@Table(name= "order_items")
public class OrderItems {

     @Id 
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Foreign Key set for an order
    @ManyToOne(optional = false)
    @JoinColumn(name = "order_id")
    private Orders order_id;

     //Foreign Key set for an Product
    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id")
    private Products product_id;
}
