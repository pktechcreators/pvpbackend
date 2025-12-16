package com.ecommerce.pvp.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ecommerce.pvp.auth.model.Role;
import com.ecommerce.pvp.entity.User;
import com.ecommerce.pvp.repository.UserRepository;
import com.ecommerce.pvp.responseandexception.PVPException;

import com.ecommerce.pvp.responseandexception.PvpError;

@Service
public class JwtUserDetailsService implements UserDetailsService {

   private static final Logger LOGGER= LogManager.getLogger(JwtUserDetailsService.class);
	@Autowired
	private UserRepository userRepository;

//	@Override
//	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//
//		UserCred userCred = userRepository.findUserByUsername(username);
//		if (userCred != null) {
//			return new User(userCred.getUsername(), userCred.getPassword(), mapRolesToAuthorities(userCred.getUserRoles()));
//		} else {
//			throw new UsernameNotFoundException("User not found with username: " + username);
//		}
//	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		User userCred = userRepository.findByUsername(username).orElseThrow(()->new PVPException(PvpError.USER_NOT_FOUND, HttpStatus.NOT_FOUND));

			if(userCred.getIsActive()) {
			//Role userRole=userCred.getUserRole();
				 return new org.springframework.security.core.userdetails.User(userCred.getUsername(), userCred.getPassword(),mapRolesToAuthorities(userCred.getRoles()));
			//return new User(userCred.getUsername(), userCred.getPassword(), Collections.singletonList(new SimpleGrantedAuthority(userCred.getUserRole().name())));
		}else {
			throw new DisabledException("User account is not active");
		}

	}
	
	public Set<GrantedAuthority> mapRolesToAuthorities(int roles){
		Set<GrantedAuthority> authorities=new HashSet<>();
		if(roles == 0) { LOGGER.info("inside roles equals zero");
			return authorities;}
		if((roles & Role.SUPER_ADMIN.getValue())== Role.SUPER_ADMIN.getValue())
	    	authorities.add(new SimpleGrantedAuthority("SuperAdmin"));
	    if((roles & Role.ADMIN.getValue())== Role.ADMIN.getValue())
	    	authorities.add(new SimpleGrantedAuthority("Admin"));
	    if((roles & Role.STORE_STAFF.getValue())== Role.STORE_STAFF.getValue())
	    	authorities.add(new SimpleGrantedAuthority("StoreStaff"));
	    if((roles & Role.CUSTOMER.getValue())== Role.CUSTOMER.getValue())
	    	authorities.add(new SimpleGrantedAuthority("Customer"));
        return authorities;
	}
}