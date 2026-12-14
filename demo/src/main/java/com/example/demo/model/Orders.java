package com.example.demo.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.CascadeType;

@Entity 
@Table(name= "orders")
public class Orders {


     @Id 
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user_id;

    //Set an address via id to any Orders records
    @ManyToOne(optional = false)
    @JoinColumn(name = "address_id")
    private Addresses address_id;
     
    @CreationTimestamp
    @Column(name = "order_date")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
      private LocalDateTime order_date;
    

    @Column(name = "status")
      private String status;

    @Column(name = "sub_total")
      private double sub_total;

    @Column(name = "tax_total")
      private double tax_total;

    @Column(name = "shipping_total")
      private double shipping_total;

    @Column(name = "total_amount")
      private double total_amount;

    @Column(name = "discount_amount")
      private double discount_amount;


    @Column(name = "tracking_number")
    private String tracking_number;

    @OneToMany(mappedBy = "order_id", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private  List<OrderItems> order_items = new ArrayList<>(); 


}
