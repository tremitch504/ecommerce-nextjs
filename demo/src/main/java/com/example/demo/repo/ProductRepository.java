package com.example.demo.repo;

import javax.xml.crypto.Data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
//Import the Products Model here
import com.example.demo.model.Products;
import java.util.List;


public interface ProductRepository extends JpaRepository<Products, Long> {
    // Persistence / Data Access (DAO) layer
    // Executes CRUD operations (Create, Read, Update, Delete) against a database
    // Interfaces extending JpaRepository or CrudRepository
    
    //use a inherit method findBy from JpaRepository and find it by the name column
    //only return an object and not a list
    //now this repo class have a findByName method
    // Products findByProductName(String product_name);

     //This will return a list 
    // List<Products> findByName(String name);
}
