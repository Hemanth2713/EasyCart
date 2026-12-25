package com.example.EasyCart.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CartRequestDTO {
    @NotNull(message = "User ID is Required")
    private Long userId;
}