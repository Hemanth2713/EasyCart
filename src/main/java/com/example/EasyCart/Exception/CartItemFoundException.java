package com.example.EasyCart.Exception;

public class CartItemFoundException extends RuntimeException {

    public CartItemFoundException(String message) {
        super(message);
    }
}