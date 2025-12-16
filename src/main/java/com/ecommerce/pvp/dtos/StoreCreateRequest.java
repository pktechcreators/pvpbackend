package com.ecommerce.pvp.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StoreCreateRequest {

    private String name;
    private String code;
    private String address;
    private String city;
    private String pincode;

}
