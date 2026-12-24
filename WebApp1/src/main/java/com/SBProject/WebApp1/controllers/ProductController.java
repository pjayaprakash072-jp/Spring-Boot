package com.SBProject.WebApp1.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SBProject.WebApp1.models.Product;
import com.SBProject.WebApp1.services.ProductService;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
public class ProductController {

    final ProductService service;

    ProductController(ProductService service) {
        this.service = service;
    }
    
    @RequestMapping("/")
    public String home(){
        return "Welcome to WebApp!";
    }
    // Getting all products.
    @GetMapping("/products")
    public List<Product> getProducts(){
        return service.getProducts();
    }
    // Get product by id 
    @GetMapping("/products/{productId}")
    public Product getMethodName(@PathVariable int productId) {
        return service.getProductById(productId);
    }

    // posting product
    @PostMapping("/products")
    public void addproduct( @RequestBody Product product){
        service.addProduct(product);
    }
    

    // Updating the product
    @PutMapping("products")
    public void putMethodName(@RequestBody Product prod) {
        service.updateProd(prod);
    }

    //Deleting product
    @DeleteMapping("/products/{productId}")
    public void deleteProduct(@PathVariable int productId){
        service.deleteProduct(productId);
    }
}
