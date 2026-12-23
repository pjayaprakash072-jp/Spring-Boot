package com.SBProject.WebApp1.services;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.SBProject.WebApp1.models.Product;

@Service
public class ProductService {
    List<Product> products = Arrays.asList(new Product(101,  "Iphone", 10000),
                                            new Product(102,"Laptop", 100_00_000));
    public List<Product> getProducts(){
        return products;
    }
}
