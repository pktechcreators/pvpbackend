package com.ecommerce.pvp.dtos;

import lombok.Data;

@Data
public class LoginRequest {

     private String identifier;   // email or mobile
    private String password;

  
}


