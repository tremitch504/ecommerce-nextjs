package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.ProductVariants;

public interface ProductVariantsRepo extends JpaRepository<ProductVariants, Long> {

}
