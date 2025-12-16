package com.ecommerce.pvp.dtos;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StockTransactionResponse {
     private Long id;
    private Long storeId;
    private Long productId;
    private String productName;

    private String type;        // "IN" or "OUT"
    private Integer quantity;

    private Long staffId;       // store_staff.id
    private String staffName;

    private Instant timestamp;

}
