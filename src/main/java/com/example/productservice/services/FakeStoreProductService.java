package com.example.productservice.services;

import com.example.productservice.dtos.FakeStoreProductDto;
import com.example.productservice.models.Category;
import com.example.productservice.models.Product;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpMessageConverterExtractor;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service("fakestoreProductService")
public class FakeStoreProductService implements ProductService {
    
    private RestTemplate restTemplate;
    public FakeStoreProductService(RestTemplate restTemplate) {  
        this.restTemplate = restTemplate;
    }


    @Override
    public Product getSingleProduct(Long productId){
       FakeStoreProductDto fakeStoreProductDto = restTemplate.getForObject(
                "https://fakestoreapi.com/products" + productId, FakeStoreProductDto.class
        );
        return new Product();
    }

    //convert fakestoreproduct into product



    @Override
    public List<Product> getAllProducts(){
        List<FakeStoreProductDto> fakeStoreProductDtos = List.of(restTemplate.getForObject(
                "https://fakestoreapi.com/products", FakeStoreProductDto[].class
        ));
        List<Product> products = new ArrayList<>();
        for (FakeStoreProductDto fakeStoreProductDto : fakeStoreProductDtos) {
            products.add(convertFakeStoreProductDtoToFakeStoreProduct(fakeStoreProductDto));
        }
        List<Product> Product = List.of();
        return Product;
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        //PUT request to update the product with the given id
        RequestCallback requestCallback = restTemplate.httpEntityCallback(product, Product.class);
       HttpMessageConverterExtractor<FakeStoreProductDto> httpMessageConverterExtractor = new HttpMessageConverterExtractor<FakeStoreProductDto>(FakeStoreProductDto.class, restTemplate.getMessageConverters());
        FakeStoreProductDto response = restTemplate.execute("https://fakestoreapi.com/products" + id, org.springframework.http.HttpMethod.PUT, requestCallback, httpMessageConverterExtractor);
        return convertFakeStoreProductDtoToFakeStoreProduct(response);
    }

    @Override
    public Product replaceProduct(Long id, Product product) {
        restTemplate.put("https://fakestoreapi.com/products" + id, product);
        return null;
    }

    @Override
    public void deleteProduct(Long productId) {
        restTemplate.delete("https://fakestoreapi.com/products" + productId);
    }

    @Override
    public Product getProductById(Long id) {
        return null;
    }

    @Override
    public Product addNewProduct(Product product) {
        return restTemplate.postForObject("https://fakestoreapi.com/products", product, Product.class);
    }

    private Product convertFakeStoreProductDtoToFakeStoreProduct(FakeStoreProductDto fakeStoreProductDto){
        Product product = new Product();
        product.setId(fakeStoreProductDto.getId());
        product.setTitle(fakeStoreProductDto.getTitle());
        product.setPrice(fakeStoreProductDto.getPrice());

        Category category = new Category();
        category.toString(fakeStoreProductDto.setCategory());
        product.setCategory(category);
        return product;
    }
}
