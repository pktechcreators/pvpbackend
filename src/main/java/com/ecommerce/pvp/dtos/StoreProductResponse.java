package com.ecommerce.pvp.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
@Data
@AllArgsConstructor
public class StoreProductResponse {

    private Long id;
    private Long storeId;
    private Long productId;
    private String productName;

    private Integer currentStock;   // available qty inside store
}


