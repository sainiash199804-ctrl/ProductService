package com.example.productservice.models;


import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Product extends BaseModel {
    private String title;
//    private long id;
    private double price;
    @ManyToOne
    private Category category;

    public Object getDescription() {
        return null;
    }

    public Category getName() {
        return null;
    }

    public void setDescription(Object description) {
        
    }
}
