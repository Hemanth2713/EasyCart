package com.example.EasyCart.ServiceImplementation;

import com.example.EasyCart.DTO.OrderItemResponseDTO;
import com.example.EasyCart.Exception.OrderItemNotFoundException;
import com.example.EasyCart.Exception.OrderNotFoundException;
import com.example.EasyCart.Model.Order;
import com.example.EasyCart.Model.OrderItem;
import com.example.EasyCart.Repository.OrderItemRepository;
import com.example.EasyCart.Repository.OrderRepository;
import com.example.EasyCart.Service.OrderItemService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Slf4j
@Service
public class OrderItemServiceImplementation implements OrderItemService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderItemRepository orderItemRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    @Transactional(readOnly = true)
    public OrderItemResponseDTO getOrderItemById(Long orderItemId) {
        log.info("Fetching Order Item with ID: {}", orderItemId);

        OrderItem orderItem = orderItemRepository.findById(orderItemId)
                .orElseThrow(() -> {
                    log.warn("Order Item not found with ID: {}", orderItemId);
                    return new OrderItemNotFoundException("Order Item not found with ID: " + orderItemId);
                });

        return convertToOrderItemResponse(orderItem);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderItemResponseDTO> getOrderItemsByOrderId(Long orderId) {
        log.info("Fetching Order Items for Order ID: {}", orderId);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> {
                    log.warn("Order not found with ID: {}", orderId);
                    return new OrderNotFoundException("Order not found with ID: " + orderId);
                });

        List<OrderItem> orderItems = orderItemRepository.findAllByOrder_OrderId(orderId);

        log.info("Total Order Items found for Order ID {}: {}", orderId, orderItems.size());

        return orderItems.stream()
                .map(this::convertToOrderItemResponse)
                .toList();
    }

    private OrderItemResponseDTO convertToOrderItemResponse(OrderItem orderItem) {
        OrderItemResponseDTO orderItemResponseDTO = modelMapper.map(orderItem, OrderItemResponseDTO.class);
        orderItemResponseDTO.setOrderId(orderItem.getOrder().getOrderId());
        orderItemResponseDTO.setProductId(orderItem.getProduct().getProductId());
        orderItemResponseDTO.setProductName(orderItem.getProduct().getProductName());
        return orderItemResponseDTO;
    }
}