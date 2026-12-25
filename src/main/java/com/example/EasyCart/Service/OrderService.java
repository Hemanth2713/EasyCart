package com.example.EasyCart.Service;

import com.example.EasyCart.DTO.OrderRequestDTO;
import com.example.EasyCart.DTO.OrderResponseDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface OrderService {
    OrderResponseDTO placeOrder(@Valid OrderRequestDTO orderRequestDTO);

    List<OrderResponseDTO> getAllOrders();

    OrderResponseDTO getOrderById(Long orderId);

    List<OrderResponseDTO> getOrdersByUserId(Long userId);

    OrderResponseDTO cancelOrder(Long orderId);
}
