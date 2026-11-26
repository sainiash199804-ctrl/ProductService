package com.example.productservice.models;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Product {
    private String title;
    private long id;
    private double price;
    private Category category;

}
