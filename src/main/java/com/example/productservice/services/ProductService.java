package com.example.productservice.services;

import com.example.productservice.models.Product;

import java.util.List;

public interface ProductService {
//    Product getSingleProduct(Long ProductId);
//
//    List<Product> getProductList();

     Product getSingleProduct(Long id);

         List<Product> getAllProducts();

    List<Product> getAllProducts(String tokenValue);

    Product replaceProduct(Long id, Product product);

    void deleteProduct(Long productId);

    Product updateProduct(Long  id, Product product);
           Product replaceProduct(Long id, Product product);
              void deleteProduct(Long productId);

    Product getProductById(Long id);

    Product addNewProduct(Product product);
//    public Product getProductById(Long id) {
//        return null;
//    }
}
