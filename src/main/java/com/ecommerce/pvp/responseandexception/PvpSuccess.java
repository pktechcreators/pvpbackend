package com.ecommerce.pvp.responseandexception;

public enum PvpSuccess {

    SUPER_ADMIN_CREATED(2001,"Super Admin Created Successfully"),
    USER_REGISTERED_SUCCESSFULLY(2002, "User registered successfully"),
    PRODUCT_ADDED_SUCCESSFULLY(2000, "Product added successfully"),
    LOGIN(2003,"Login successful"),
    STOCK_ADDED(2004, "Stock added successfully"),
    STOCK_REMOVED(2005, "Stock removed successfully"),
    ORDER_PLACED_SUCCESSFULLY(2006, "Order placed successfully");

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
