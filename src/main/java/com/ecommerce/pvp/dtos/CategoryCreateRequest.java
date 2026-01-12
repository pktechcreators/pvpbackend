package com.ecommerce.pvp.dtos;

import lombok.Data;

@Data
public class CategoryCreateRequest {
    private String categoryName;
    private String categoryImage;
    private Boolean isActive = true;

}
