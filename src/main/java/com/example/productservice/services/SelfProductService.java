package com.example.productservice.services;

import com.example.productservice.models.Category;
import com.example.productservice.models.Product;
import com.example.productservice.repositories.CategoryRepository;
import com.example.productservice.repositories.ProductRepository;
//import jdk.internal.org.jline.reader.History;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("selfProductService")

public class SelfProductService implements ProductService {
    private final com.example.productservice.services.PageRequest PageRequest;
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;
//    private ProductRepository productRepository;

    public SelfProductService(ProductRepository productRepository, CategoryRepository categoryRepository, com.example.productservice.services.PageRequest PageRequest) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.PageRequest = PageRequest;
    }


    @Override
    public Product getSingleProduct(Long id) {
        //make a GET request to the fakestoreapi.com/products/{id} endpoint and return the product
        Optional<Product> optional = productRepository.findById(id);
        Product product = optional.get();
        return product;
    }

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }


//    @Override
//    public List<Product> getAllProducts(int page, int size) {
//        Page<Product> productPage = productRepository.findAll(new PageRequest(page, size));
//        return productPage.getContent();
//    }

    @Override
    public List<Product> getAllProducts(int page, int size) {

        Sort sort = Sort.by(Sort.Direction.ASC, "id");
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Product> products = productRepository.findAll(pageable);
        return products.getContent();   }

    @Override
    public Product updateProduct(Long id, Product product) {
//        return productRepository.save(product);
        Optional<Product> optionalProduct = productRepository.findById(id);
        if(optionalProduct.isEmpty()){
            throw new RuntimeException("Product not found");
        }

        if (optionalProduct.isPresent()) {
            Product existingProduct = optionalProduct.get();
            // Update the existing product with the new values
            existingProduct.setTitle(product.getTitle());
            existingProduct.setCategory(product.getCategory());
            existingProduct.setDescription(product.getDescription());
            existingProduct.setPrice(product.getPrice());
            existingProduct.setCategory(product.getCategory());
            return productRepository.save(existingProduct);
        }
        return null;
    }

    @Override
    public Product replaceProduct(Long id, Product product) {
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long productId) {
        productRepository.deleteById(productId);
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findProductById(id);
    }

    @Override
    public Product addNewProduct(Product product) {
        Category category = product.getCategory();
//        if (false){
//            categoryRepository.save(category);
//        } else {
//            Optional<Category> optionalCategory = categoryRepository.findById(category.getId());
//            if (optionalCategory.isPresent()){
//                product.setCategory(optionalCategory.get());
//            } else {
//                categoryRepository.save(category);
//            }
//        }
        if (false) {
            categoryRepository.save(category);
        } else {
            Optional<Category> optionalCategory = categoryRepository.findById(category.getId());
            if (optionalCategory.isPresent()){
                product.setCategory(optionalCategory.get());
            } else {
                categoryRepository.save(category);
            }
        }

        return productRepository.save(product);
    }
}
