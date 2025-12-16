package com.ecommerce.pvp.auth.dtos;

import lombok.Data;

@Data
public class AdminRequest {
    private String name;
    private String email;
    private String mobile;
    private String password;

}
