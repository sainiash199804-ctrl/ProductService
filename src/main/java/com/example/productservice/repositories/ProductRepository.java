package com.example.productservice.repositories;

import com.example.productservice.models.Product;
import com.example.productservice.projections.ProductWithIdandTitle;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    List<Product> getProductsByName(String name);
    List<Product> getAllProducts();
    List<Product> findProductsByName(String name);
    List<Product> findTopByOrderByPriceDesc();

    Product findProductById(Long id);

    Optional<Product> findById(long id);

    @Override
    Page<Product> findAll(Pageable pageable);

    @Query( " select p.id as id, p.title as title from Product p where p.id = 1 and p.title = 'Product 1' ")
    List<ProductWithIdandTitle> randomSearchMethod();
}
