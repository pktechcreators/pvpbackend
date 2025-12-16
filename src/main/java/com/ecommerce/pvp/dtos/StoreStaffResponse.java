package com.ecommerce.pvp.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StoreStaffResponse {
    private Long id;                 // staff table ID
    private String username;         // stable username
    private String name;
    private String email;
    private String mobile;

    private Long storeId;

}
