package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


@Entity 
@Table(name= "product_images")
@Getter // Ensures Jackson can read private fields
@Setter
public class ProductImgs {
  
      @Id 
      @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //This is where the parent's entity foreign key is placed
  @ManyToOne(optional = false)
@JoinColumn(name = "product_id")
    private Products product_id;   //use Products model to tell hibernate that this foreign key belongs to a Product model

      @Column(name = "image_url")
      private String image_url;
      
      @Column(name = "sort_order")
      private int sort_order;

    public ProductImgs(String image_url, int sort_order){
this.image_url = image_url;
this.sort_order = sort_order;
    }

}
