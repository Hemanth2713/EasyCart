package com.example.EasyCart.DTO;

import com.example.EasyCart.Enum.OrderStatus;
import com.example.EasyCart.Enum.PaymentMethod;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponseDTO {
    private Long orderId;
    private Long userId;
    private String userName;
    private Long addressId;
    private String deliveryAddress;
    private LocalDateTime orderDate;
    private BigDecimal totalAmount;
    private PaymentMethod paymentMethod;
    private OrderStatus orderStatus;
    private List<OrderItemResponseDTO> orderItems;
}