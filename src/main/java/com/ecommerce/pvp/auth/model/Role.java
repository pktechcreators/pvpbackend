package com.ecommerce.pvp.auth.model;

import java.util.ArrayList;
import java.util.List;

public enum Role {
    SUPER_ADMIN(1),
    ADMIN(2),
    STORE_STAFF(4),
    CUSTOMER(8);

    private final int value;

    Role(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static List<String> getRoles(int userRoles){
		List<String> roles=new ArrayList<>();
		if(userRoles == 0)
			return new ArrayList<>();
		if((userRoles & SUPER_ADMIN.getValue())== SUPER_ADMIN.getValue())
	    	roles.add("SuperAdmin");
	    if((userRoles & ADMIN.getValue())== ADMIN.getValue())
	    	roles.add("Admin");
	    if((userRoles & STORE_STAFF.getValue())== STORE_STAFF.getValue())
	    	roles.add("StoreStaff");
	    if((userRoles &CUSTOMER.getValue())== CUSTOMER.getValue())
	    	roles.add("Customer");
	    return roles;
	}
	
    
}
