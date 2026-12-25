package com.example.EasyCart.Controller;

import com.example.EasyCart.DTO.OrderRequestDTO;
import com.example.EasyCart.DTO.OrderResponseDTO;
import com.example.EasyCart.Service.OrderService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponseDTO> placeOrder(@Valid @RequestBody OrderRequestDTO orderRequestDTO) {
        log.info("Placing order for User ID: {}", orderRequestDTO.getUserId());
        OrderResponseDTO response = orderService.placeOrder(orderRequestDTO);
        log.info("Order placed successfully. Order ID: {}", response.getOrderId());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders() {
        log.info("Fetching all orders");
        List<OrderResponseDTO> responses = orderService.getAllOrders();
        log.info("Total orders found: {}", responses.size());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable Long orderId) {
        log.info("Fetching order with ID: {}", orderId);
        OrderResponseDTO response = orderService.getOrderById(orderId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponseDTO>> getOrdersByUserId(@PathVariable Long userId) {
        log.info("Fetching orders for User ID: {}", userId);
        List<OrderResponseDTO> responses = orderService.getOrdersByUserId(userId);
        log.info("Total orders found for User ID {}: {}", userId, responses.size());
        return ResponseEntity.ok(responses);
    }

    @PatchMapping("/{orderId}/cancel")
    public ResponseEntity<OrderResponseDTO> cancelOrder(@PathVariable Long orderId) {
        log.info("Cancelling order with ID: {}", orderId);
        OrderResponseDTO response = orderService.cancelOrder(orderId);
        return ResponseEntity.ok(response);
    }
}