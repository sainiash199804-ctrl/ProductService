package com.example.productservice.services;

import com.example.productservice.dtos.FakeStoreProductDto;
import com.example.productservice.models.Category;
import com.example.productservice.models.Product;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpMessageConverterExtractor;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service("fakestoreProductService")
public class FakeStoreProductService implements ProductService {
    
    private RestTemplate restTemplate;
    private RedisTemplate<String, Object> redisTemplate;
    public FakeStoreProductService(RestTemplate restTemplate, RedisTemplate<String, Object> redisTemplate) {
        this.restTemplate = restTemplate;
        this.redisTemplate = redisTemplate;
    }

    Product p = (Product) redisTemplate.opsForHash().get("products", "1");

    @Override
    public Product getSingleProduct(Long productId){

        Product p = (Product) redisTemplate.opsForHash().get("products", productId.toString());
        if (p != null) {
            return p;
        }
       FakeStoreProductDto fakeStoreProductDto = restTemplate.getForObject(
                "https://fakestoreapi.com/products" + productId, FakeStoreProductDto.class
        );
        if(fakeStoreProductDto == null){
            return new Product();
        }
        if(fakeStoreProductDto != null){
            Product product = convertFakeStoreProductDtoToFakeStoreProduct(fakeStoreProductDto);
            redisTemplate.opsForHash().put("products", productId.toString(), product);
            return product;
        }
        redisTemplate.opsForHash().put("products", productId.toString(), null);
        return new Product();
    }

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }

    //convert fakestoreproduct into product



    @Override
    public List<Product> getAllProducts(int page, int size) {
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
