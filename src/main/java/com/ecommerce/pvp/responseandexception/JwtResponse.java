package com.ecommerce.pvp.responseandexception;

import java.io.Serializable;
import java.util.List;

import com.ecommerce.pvp.dtos.RoleResponseDTO;

//import com.ecommerce.pvp.dtos.LogInResponseDTO;

public class JwtResponse  implements Serializable {

    private static final long serialVersionUID = -8091879091924046844L;
    private final String jwttoken;
    
    private Long userId;
    
    private String userName;
    
   // private String imageUrl;
    
    private List<RoleResponseDTO> roles;

    public JwtResponse(String jwttoken) {
    this.jwttoken = jwttoken;
    }
    
 
	// public JwtResponse(String jwttoken, List<RoleResponseDTO> roles) {
	// 	this.jwttoken = jwttoken;
	// 	this.roles = roles;
	// }
	
	
//	public JwtResponse(String jwttoken, List<RoleResponseDTO> roles,Long userId, String userName, String imageUrl) {
//		this.jwttoken = jwttoken;
//		this.roles = roles;
//		this.userId = userId;
//		this.userName = userName;
//		this.imageUrl = imageUrl;
//	}


	public String getToken() {
    return this.jwttoken;
    }


	public List<RoleResponseDTO> getRoles() {
		return roles;
	}
	
	public Long getUserId() {
		return userId;
	}


	public String getUserName() {
		return userName;
	}


	// public String getImageUrl() {
	// 	return imageUrl;
	// }
  public JwtResponse(String jwttoken,LogInResponseDTO logInResponseDTO) {
		this.jwttoken = jwttoken;
		this.roles=logInResponseDTO.getRoles();
		this.userId=logInResponseDTO.getUserId();
		this.userName=logInResponseDTO.getUserName();
		//this.imageUrl=logInResponseDTO.getImageUrl();
	}
	

	
	
	
}


