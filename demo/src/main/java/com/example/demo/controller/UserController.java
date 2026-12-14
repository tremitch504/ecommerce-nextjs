package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("/api/users")
public class UserController {

    // @Valid: annotation is a standard Java constraint validation marker used to trigger automatic bean validation.
    // When placed before a @RequestBody parameter in a REST controller, @Valid forces Spring to validate the incoming JSON before processing the method
    

}
