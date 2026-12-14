package com.example.demo.model;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.CascadeType;


@Entity 
@Table(name= "categories")
@Getter // Ensures Jackson can read private fields
@Setter
public class Categories {

     @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name ="parent_id")
      private Long parent_id;

      @Column(name = "category_name")
      private String category_name;
      
      @Column(name = "slug")
      private String slug;

      // Many to Many relationship between Users,Products and FavoriteProducts
//Many Users can fav/like a Product, and a Product can be fav/like by many Users
@ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
@JoinTable(name="product_categories", joinColumns = @JoinColumn(name="category_id"), inverseJoinColumns = @JoinColumn(name="product_id"))
//a Set of Products that are favorited
private Set<Products> product_categories = new HashSet<>();


//list of Products that belong to a Category
// @OneToMany(mappedBy = "category_id", cascade = CascadeType.REMOVE, orphanRemoval = true)
// private List<Products> products = new ArrayList<>();

//initiate a constructor for the class, so when creating a new category the data being passed into goes into the correct columns
//this makes it well organized for us to tell which data goes where
public Categories(Long parent_id, String category_name, String slug) {

  this.parent_id = parent_id;
  this.category_name = category_name;
  this.slug = slug;

}


//Helper Functions
public void  addProduct(Products products) {
  this.product_categories.add(products);
}

public void addAllProducts(Products... products){
     for (Products product : products) {
       this.product_categories.addAll(List.of(product));
    }
  
}

}
