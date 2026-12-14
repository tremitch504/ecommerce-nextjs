package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Categories;

public interface ProductCatRepository extends JpaRepository<Categories, Long>{

    // List<Categories> findByProducts()
}
