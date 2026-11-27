package com.example.productservice.inheritancetypes.singletable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Instructor extends User {
    private String subject;
}
