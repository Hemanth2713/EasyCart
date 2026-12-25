package com.example.EasyCart.Controller;

import com.example.EasyCart.DTO.OrderItemResponseDTO;
import com.example.EasyCart.Service.OrderItemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/order-items")
public class OrderItemController {
    @Autowired
    private OrderItemService orderItemService;

    @GetMapping("/{orderItemId}")
    public ResponseEntity<OrderItemResponseDTO> getOrderItemById(@PathVariable Long orderItemId) {
        log.info("Fetching Order Item with ID: {}", orderItemId);
        OrderItemResponseDTO response = orderItemService.getOrderItemById(orderItemId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<OrderItemResponseDTO>> getOrderItemsByOrderId(@PathVariable Long orderId) {
        log.info("Fetching Order Items for Order ID: {}", orderId);
        List<OrderItemResponseDTO> responses = orderItemService.getOrderItemsByOrderId(orderId);
        log.info("Total Order Items found: {}", responses.size());
        return ResponseEntity.ok(responses);
    }
}