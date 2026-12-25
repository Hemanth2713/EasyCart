package com.example.EasyCart.Service;

import com.example.EasyCart.DTO.OrderItemResponseDTO;

import java.util.List;

public interface OrderItemService {
    OrderItemResponseDTO getOrderItemById(Long orderItemId);

    List<OrderItemResponseDTO> getOrderItemsByOrderId(Long orderId);
}
