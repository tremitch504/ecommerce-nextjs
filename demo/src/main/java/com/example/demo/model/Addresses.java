package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Hibernate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.annotation.Generated;
import jakarta.persistence.CascadeType;

@Entity 
@Table(name = "addresses")
public class Addresses {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//We use a many-to-one relationship so that many Addresses can belong to one user
// @JoinColumn annotation specifies the foreign key column used to join two entity tables. It tells Hibernate exactly which physical column in the database links the current entity to another
@ManyToOne(optional = false)
@JoinColumn(name = "user_id")
    private User user_id;

    @Column(name = "type")
    private String type;

    @Column(name = "street", nullable = false, length = 512)
    private String street;

    @Column(name = "city", nullable = false)
     private String city;

    @Column(name = "country", nullable = false, length = 75)
     private String country;

    @Column(name = "zip_code", nullable = false)
     private String zip_code;

    @Column(name = "is_default")
     private boolean is_default;


     //A list of orders that belong to an address
    @OneToMany(mappedBy = "address_id", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private  List<Orders> orders = new ArrayList<>(); 

}
