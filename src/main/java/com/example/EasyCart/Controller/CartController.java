package com.example.EasyCart.Controller;

import com.example.EasyCart.DTO.CartRequestDTO;
import com.example.EasyCart.DTO.CartResponseDTO;
import com.example.EasyCart.Service.CartService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carts")
@Slf4j
public class CartController {

    @Autowired
    private CartService cartService;

    // Create a new Cart
    @PostMapping
    public ResponseEntity<CartResponseDTO> createCart(@Valid @RequestBody CartRequestDTO cartRequestDTO) {
        log.info("Received request to create Cart for User ID: {}", cartRequestDTO.getUserId());
        CartResponseDTO cartResponseDTO = cartService.createCart(cartRequestDTO);
        log.info("Cart created successfully. Cart ID: {}", cartResponseDTO.getCartId());
        return new ResponseEntity<>(cartResponseDTO, HttpStatus.CREATED);
    }

    // Get all Carts (intended for Admin)
    @GetMapping
    public ResponseEntity<List<CartResponseDTO>> getAllCarts() {
        log.info("Fetching all Carts");
        List<CartResponseDTO> cartResponseDTOS = cartService.getAllCarts();
        log.info("Total number of Carts retrieved: {}", cartResponseDTOS.size());
        return new ResponseEntity<>(cartResponseDTOS, HttpStatus.OK);
    }

    // Get Cart by Cart ID
    @GetMapping("/{cartId}")
    public ResponseEntity<CartResponseDTO> getCartById(@PathVariable Long cartId) {
        log.info("Fetching Cart with ID: {}", cartId);
        CartResponseDTO cartResponseDTO = cartService.getCartById(cartId);
        return new ResponseEntity<>(cartResponseDTO, HttpStatus.OK);
    }

    // Get Cart belonging to a particular User
    @GetMapping("/user/{userId}")
    public ResponseEntity<CartResponseDTO> getCartByUserId(@PathVariable Long userId) {
        log.info("Fetching Cart for User ID: {}", userId);
        CartResponseDTO cartResponseDTO = cartService.getCartByUserId(userId);
        return new ResponseEntity<>(cartResponseDTO, HttpStatus.OK);
    }

    // Delete Cart by Cart ID
    @DeleteMapping("/{cartId}")
    public ResponseEntity<String> deleteCart(@PathVariable Long cartId) {
        log.info("Received request to delete Cart ID: {}", cartId);
        cartService.deleteCart(cartId);
        log.info("Cart deleted successfully. Cart ID: {}", cartId);
        return new ResponseEntity<>("Cart deleted successfully", HttpStatus.OK);
    }
}