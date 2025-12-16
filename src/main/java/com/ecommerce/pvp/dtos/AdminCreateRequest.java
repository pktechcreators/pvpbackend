package com.ecommerce.pvp.dtos;

import lombok.Data;

@Data
public class AdminCreateRequest {
    private String name;
    private String email;
    private String mobile;
    private String password;

}
