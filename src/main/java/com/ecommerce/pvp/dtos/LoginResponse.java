package com.ecommerce.pvp.dtos;

import com.ecommerce.pvp.entity.User;

import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private String tokenType = "Bearer";
    private long expiresIn;
    private User user; 

}
