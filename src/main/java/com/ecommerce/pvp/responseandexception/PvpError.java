package com.ecommerce.pvp.responseandexception;

import java.util.HashMap;
import java.util.Map;

public enum PvpError {
    INVALID_REQUEST(1001, "Invalid request"),
    USER_NOT_FOUND(1002, "User not found"),
    PRODUCT_NOT_AVAILABLE(1003, "Product not available"),
	USER_NOT_ADMIN(1004, "User is not an admin"),
	UNAUTHORIZED(1005, "Unauthorized access"),
	STORE_NOT_FOUND(1006, "Store not found"),
	INSUFFICIENT_STOCK(1007, "Insufficient stock"),
	PRODUCT_NOT_FOUND(1008, "Product not found"),
	USER_NOT_STORE_STAFF(1009, "User is not a store staff"),
    VALIDATION_FAILED(1010,"Either email or mobile must be provided"),
    INVALID_CREDENTIALS(1011,"Invalid email/mobile or password"),
    ACCOUNT_NOT_ACTIVE(1012,"User Account not active"),
    INTERNAL_SERVER(500, "OOPS ! something went wrong"),
    EMAIL_NOT_FOUND(1013,"Email not found"),
	SUPER_ADMIN_ALREADY_EXISTS(10900, "Super admin already exists");


private static final Map<Integer, PvpError> lookup = new HashMap<>();

private final int code;
private final String message;

    
	static {
        for (PvpError e : PvpError.values()) {
            lookup.put(e.getCode(), e);
        }
    }

    PvpError(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public static PvpError fromErrorCode(int errorCode) {
        return lookup.get(errorCode);
    }

    // type string like "PRODUCT_NOT_AVAILABLE" - use enum.name()
    public String getType() {
        return this.name();
    }

}


