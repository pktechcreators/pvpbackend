package com.ecommerce.pvp.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Returned whenever an Admin (SUPER_ADMIN or ADMIN) is created or fetched.
 * This object goes into PvpResponse.data.
 */
@Data
@AllArgsConstructor
public class AdminResponse {

    private Long id;               
    private String username;       
    private String name;           
    private String email;         
    private String mobile;         
    private String type;           

}
