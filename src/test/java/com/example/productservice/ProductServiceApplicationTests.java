package com.example.productservice;

import com.example.productservice.projections.ProductWithIdandTitle;
import com.example.productservice.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class ProductServiceApplicationTests {
    @Autowired
    private ProductRepository productRepository;
//
//    public ProductServiceApplicationTests(ProductRepository productRepository) {
//        this.productRepository = productRepository;
//    }
    @Test
    void contextLoads() {
    }

    @Test
    void testDBQueries(){
//        ProductRepository productRepository = null;
        List<ProductWithIdandTitle> products = productRepository.randomSearchMethod();
        productRepository.randomSearchMethod();
        System.out.println("Products with ID and Title:");
        products.forEach(p -> System.out.println("- ID: " + p.getId() + ", Title: " + p.getTitle()));
    }
}
