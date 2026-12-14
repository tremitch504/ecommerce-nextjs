package com.example.demo.model;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity 
//Multi-Column Unique Constraint
//want to prevent duplicate combinations of other columns
//make sure there is no duplicate variants.
//set the unique constraint to the following columns
@Table(name= "product_variants", uniqueConstraints = {
        @UniqueConstraint(
            name = "unique_variant", 
            columnNames = {"product_id", "color", "size"}
        )
    })
public class ProductVariants {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Products product_id;

    @Column(name = "color")
    private String color;

    @Column(name = "size")
    private String size;

    @Column(name = "sku")
    private String sku;

    @Column(name = "stock_quantity")
    private int stock_quantity = 0;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    public ProductVariants(Products product_id, String color, String size, String sku, int stock_quantity){
     this.product_id = product_id;
     this.color = color;
     this.size = size;
     this.sku = sku;
     this.stock_quantity = stock_quantity;
    }

}
