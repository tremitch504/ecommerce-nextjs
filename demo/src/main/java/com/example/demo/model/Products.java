package com.example.demo.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.HashSet;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.CascadeType;
import lombok.Getter;
import lombok.Setter;

@Entity 

@Table(name= "products")
@Getter // Ensures Jackson can read private fields
@Setter
public class Products {


    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_name", nullable = false)
      private String product_name;

    @Column(name = "description", columnDefinition = "TEXT")
      private String description;

    @Column(name = "price")
      private double price;


    @Column(name = "brand")
      private String brand;

    //If you want the child's foreign key to point to a non-primary key column in the parent (like a unique uuid or code), you must define referencedColumnName.
    // Foreign Key
//       @ManyToOne(optional = false)
// @JoinColumn(name = "category_id", referencedColumnName = "category_name", nullable = false) 
//     private Categories category_id;

//List of Images that belong to a product
@OneToMany(mappedBy = "product_id", cascade = CascadeType.ALL, orphanRemoval = true)
private Set<ProductImgs> productImgs = new HashSet<>();

//List of cart items that belong to a product
@OneToMany(mappedBy = "product_id", cascade = CascadeType.REMOVE, orphanRemoval = true)
private List<CartItems> cartItems = new ArrayList<>();

//Set of Users that favorited a Product
@ManyToMany(mappedBy = "favoriteProducts", fetch = FetchType.LAZY)
@JsonIgnore 
private Set<User> favoritedByUsers = new HashSet<>();

//Set of Users that favorited a Product
@ManyToMany(mappedBy = "product_categories", fetch = FetchType.LAZY)
@JsonIgnore 
private Set<Categories> product_categories = new HashSet<>();

//List of Order items that belong to a product
 @OneToMany(mappedBy = "product_id", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private  List<OrderItems> order_items = new ArrayList<>();

  //list of all variants that belong to a product
 @OneToMany(mappedBy = "product_id", cascade = CascadeType.REMOVE, orphanRemoval = true)
 private List<ProductVariants> product_variants = new ArrayList<>();

  //  PostgreSQL supports native JSON or array types. Native Array or JSON Column 
  // can store collections directly in a column
     @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "collections", columnDefinition = "jsonb") // Use "jsonb" for PostgreSQL
    private List<String> collections = new ArrayList<>();

    @Column(name = "slug")
      private String slug;

        @CreationTimestamp
      @Column(name = "created_at", updatable = false)
      @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
      private LocalDateTime createdAt;



public Products(String name, String desciption, double price, String brand, String slug) {
  this.product_name = name;
  this.description = desciption;
  this.price = price;
  this.brand = brand;
  this.slug = slug;

}

public void addVariant(ProductVariants product_variants){

  this.product_variants.add(product_variants);
}

//Add Images to the Product's list of images
public void addImages(ProductImgs... productImgs){

  for(ProductImgs image : productImgs) {

 this.productImgs.addAll(List.of(image));
 
  image.setProduct_id(this);
  }
}
}
