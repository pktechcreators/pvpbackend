package com.ecommerce.pvp.responseandexception;

import java.util.List;

import com.ecommerce.pvp.dtos.RoleResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LogInResponseDTO {
       private Long userId;
	    
	    private String userName;
	    
	   // private String imageUrl;
	    
	   private List<RoleResponseDTO> roles;

}
