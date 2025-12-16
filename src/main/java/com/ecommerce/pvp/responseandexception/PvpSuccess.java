package com.ecommerce.pvp.responseandexception;

public enum PvpSuccess {

    SUPER_ADMIN_CREATED(2001,"Super Admin Created Successfully"),
    USER_REGISTERED_SUCCESSFULLY(1000, "User registered successfully"),
    PRODUCT_ADDED_SUCCESSFULLY(2000, "Product added successfully"),
    LOGIN(2002,"Login successful"),
    ORDER_PLACED_SUCCESSFULLY(1002, "Order placed successfully");

    private final int code;
    private final String message;

   PvpSuccess(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

}
