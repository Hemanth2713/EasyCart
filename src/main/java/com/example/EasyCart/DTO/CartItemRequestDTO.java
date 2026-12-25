package com.example.EasyCart.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CartItemRequestDTO {
    @NotNull(message = "Cart ID is Required")
    private Long cartId;

    @NotNull(message = "Product ID is Required")
    private Long productId;

    @NotNull(message = "Product Quantity is Required")
    @Positive(message = "Product Quantity must be greater than zero")
    private Integer quantity;
}