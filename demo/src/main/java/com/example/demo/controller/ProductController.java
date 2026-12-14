package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.model.Products;
import java.util.List;


//Need an annotation that will tell spring boot that this class is a Controller
// @RestController
// @RequestMapping("/api/v1/products")
// public class ProductController {

//       //define the Service Layer we want to use for this controller
//     // private final ProductService productService;

// //use an annotation to tell the controller what kind of http request we are listening to or receving
// @GetMapping
// public List<Products> getAllProducts(@RequestParam String param) {
//   //We use a Service Layer method to run the business logic from the Service we defined
//   //and we return the data that was returned from the Service Method

// }

// }
