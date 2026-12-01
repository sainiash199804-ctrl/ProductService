package com.example.productservice.controllers;


import com.example.productservice.commons.AuthUtil;
import com.example.productservice.dtos.UserDto;
import com.example.productservice.models.Product;
import com.example.productservice.services.ProductService;
import org.hibernate.query.Page;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static jdk.nio.zipfs.ZipFileAttributeView.AttrID.size;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;
    private AuthUtil authUtil;

    public ProductController(@Qualifier("selfProductService") ProductService productService, AuthUtil authUtil){
        this.productService = productService;
        this.authUtil = authUtil;
    }

//    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable("id") Long id){
//        ResponseEntity<Product> responseEntity = null;
//        try{
//            Product product = productService.getProductById(id);
//            if(product != null){
//                responseEntity = new ResponseEntity<>(product, HttpStatus.OK);
//            } else {
//                responseEntity = new ResponseEntity<>(HttpStatus.NOT_FOUND);
//            }
//        } catch (Exception e){
//            responseEntity = new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//        throw new ArithmeticException("This is a test exception");
        ResponseEntity<Product> responseEntity = new ResponseEntity<>(productService.getProductById(id), HttpStatus.OK);
        return responseEntity;
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable("id") Long productId){
        productService.deleteProduct(productId);
    }

    @PatchMapping("/{id}")
    public Product productUpdate(@PathVariable("id") Long id, @RequestBody Product product){
        return productService.updateProduct(id, product);
    }

    @PutMapping("/{id}")
    public Product replaceProduct(@PathVariable("id") Long id, @RequestBody Product product){
        return productService.replaceProduct(id, product);
    }

//    @GetMapping()
//    public Page<Product> getAllProducts(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
//        return (Page<Product>) productService.getAllProducts(page, size);
//    }
        @GetMapping("/validateToken/{tokenValue}")
        public ResponseEntity<List<Product>> getAllProducts(@PathVariable String tokenValue) {
        //make a call to userservice to validate the token
        //if the token is valid, return the products
        //if the token is invalid, return an error response
            UserDto userDto = authUtil.validateToken(tokenValue);
            if (userDto == null) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }
            return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
        }

    @PostMapping
    public Product addNewProduct(@RequestBody Product product){
        return productService.addNewProduct(product);
    }


    public Product getSingleProduct(long l) {
        return productService.getSingleProduct(l);
    }
}
