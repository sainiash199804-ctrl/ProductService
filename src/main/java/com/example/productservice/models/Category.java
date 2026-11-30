package com.example.productservice.models;


import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Category extends BaseModel{
//    private long id;
    private String name;
    private String description;

    public void toString(Object o) {
        
    }
//    @OneToMany(mappedBy = "category")
//    private List<Product> products;

//    public void toString(Object o) {
//
//    }
}
