package com.ecommerce.pvp.dtos;

import lombok.Data;

@Data
public class SubCategoryCreateRequest {
    private String subCategoryName;
    private String subCategoryImage;
    private Integer categoryId;
    private Boolean isActive = true;

}
