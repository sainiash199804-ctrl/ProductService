package com.example.productservice.services;

import com.example.productservice.models.Product;

import java.util.List;

public abstract class ProductService {
//    Product getSingleProduct(Long ProductId);
//
//    List<Product> getProductList();

    public abstract Product getSingleProduct(Long id);

    public abstract List<Product> getAllProducts();

//    public Product getProductById(Long id) {
//        return null;
//    }
}
