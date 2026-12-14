package com.example.demo.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


import javax.swing.Spring;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;

// built-in constraint annotations
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import jakarta.persistence.CascadeType;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;


@Entity 
@Table(name= "users")
public class User {

    // @Id: annotation tells Spring Data JPA which field represents the primary key of the database table.
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
//@NotBlank: Field cannot be empty
//@Email: validate that a string field contains a well-formed email address.
//can set a column to be required/Mandatory, unique, or set its length
@NotBlank(message = "Email cannot be empty")
@Email
@Column(name = "email", nullable = false, unique = true, length = 320)
private String email;

// Stores the hashed password, never plain text
@NotBlank(message = "Enter Password")
@Column(name = "password", nullable = false, length = 1000)
private String password;

@Column(name = "first_name")
private String first_name;

@Column(name = "last_name")
private String last_name;

@Column(name = "phone_number")
private String phone_number;

@Column(name = "birthday")
private String birthday; 

@CreationTimestamp
@Column(name = "created_at", updatable = false)
private LocalDateTime createdAt;

//Since each user can have many addresses, we can set a One-to-Many relationship towards our Addresses table
//mappedBy tells JPA that the relationship is already controlled by the other side.
//meaning it doesn't hold the foreign key column in the database.
// value you pass into mappedBy must exactly match the variable name of the parent entity defined on the @ManyToOne side
//Use cascade so when a user is deleted/remove the addresses are also deleted
//orphanRemoval: means if you remove a child from the parent's collection, or if you delete the entire parent entity, the child is automatically deleted from the database.
@OneToMany(mappedBy = "user_id", cascade = CascadeType.REMOVE, orphanRemoval = true)
private List<Addresses> addresses = new ArrayList<>();

//List of orders belonging to a User
@OneToMany(mappedBy = "user_id", cascade = CascadeType.REMOVE, orphanRemoval = true)
private  List<Orders> orders = new ArrayList<>();

//List of Carts belong to a user
@OneToMany(mappedBy = "user_id", cascade = CascadeType.REMOVE, orphanRemoval = true)
private List<Cart> cart = new ArrayList<>();


// Many to Many relationship between Users,Products and FavoriteProducts
//Many Users can fav/like a Product, and a Product can be fav/like by many Users
@ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
@JoinTable(name="favorites", joinColumns = @JoinColumn(name="user_id"), inverseJoinColumns = @JoinColumn(name="product_id"))
//a Set of Products that are favorited
private Set<Products> favoriteProducts = new HashSet<>();




}
