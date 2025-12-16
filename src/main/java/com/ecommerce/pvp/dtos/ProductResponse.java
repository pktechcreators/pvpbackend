package com.ecommerce.pvp.dtos;

import lombok.AllArgsConstructor;
import lombok.Data; 
@Data
@AllArgsConstructor
public class ProductResponse {
    private Long id;
    private String name;
    private String skuCode;
    private String description;

}
