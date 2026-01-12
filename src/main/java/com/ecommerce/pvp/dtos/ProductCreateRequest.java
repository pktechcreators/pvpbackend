package com.ecommerce.pvp.dtos;

import java.math.BigDecimal;
import java.util.List;

import lombok.Data;

@Data
public class ProductCreateRequest {

     private String productName;
    private String description;
    private Integer categoryId;
    private Integer subCategoryId;
    private BigDecimal price;
    private Integer discount;
    private BigDecimal finalPrice;
    private Integer stock;
    private String productImage;

    // Specs
    private List<SpecRequest> specifications;
}
