package com.example.EasyCart.DTO;

import com.example.EasyCart.Enum.ProductStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequestDTO {

    @NotBlank(message = "Product Name is Required")
    private String productName;

    private String description;

    @NotNull(message = "Product Price is Required")
    @PositiveOrZero(message = "Product Price cannot be negative")
    private BigDecimal price;

    @NotNull(message = "Stock Quantity is Required")
    @PositiveOrZero(message = "Stock Quantity cannot be negative")
    private Integer stockQuantity;

    private String imageUrl;

    @NotNull(message = "Category ID is Required")
    private Long categoryId;
}