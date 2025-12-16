package com.ecommerce.pvp.dtos;

import lombok.Data;

@Data
public class StockMovementRequest {
    private Long productId;
    private Integer quantity;
}


