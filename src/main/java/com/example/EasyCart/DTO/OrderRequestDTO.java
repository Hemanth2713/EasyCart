package com.example.EasyCart.DTO;

import com.example.EasyCart.Enum.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderRequestDTO {
    @NotNull(message = "User ID is Required")
    private Long userId;

    @NotNull(message = "Address ID is Required")
    private Long addressId;

    @NotNull(message = "Payment Method is Required")
    private PaymentMethod paymentMethod;
}