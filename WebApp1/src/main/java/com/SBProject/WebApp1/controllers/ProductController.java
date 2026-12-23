package com.SBProject.WebApp1.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SBProject.WebApp1.models.Product;
import com.SBProject.WebApp1.services.ProductService;

@RestController
public class ProductController {

    final ProductService service;

    ProductController(ProductService service) {
        this.service = service;
    }

    @RequestMapping
    ("/products")
    public List<Product> getProducts(){
        return service.getProducts();
    }

    @RequestMapping("/")
    public String home(){
        return "Welcome to WebApp!";
    }
  
}
