package com.example.EasyCart.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class OrderItemRequestDTO {
    @NotNull(message = "Product ID is Required")
    private Long productId;

    @NotNull(message = "Product Quantity is Required")
    @Positive(message = "Product Quantity must be greater than zero")
    private Integer quantity;
}