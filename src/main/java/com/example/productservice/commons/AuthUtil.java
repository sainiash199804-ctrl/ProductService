package com.example.productservice.commons;

import com.example.productservice.dtos.UserDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class AuthUtil {
    private RestTemplate restTemplate;

    public AuthUtil(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public UserDto validateToken(String token) {
        // Implement your token validation logic here
        // For example, you can check if the token exists in the database or if it has expired
//        return restTemplate.getForObject("http://userservice/validate-token/" + token, UserDto.class);
         return restTemplate.getForObject(
                 "http://localhost:8081/validate-token/" + token, UserDto.class
         );

    }

}
