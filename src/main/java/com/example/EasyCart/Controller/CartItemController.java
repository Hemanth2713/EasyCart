
package com.example.EasyCart.Controller;

import com.example.EasyCart.DTO.CartItemRequestDTO;
import com.example.EasyCart.DTO.CartItemResponseDTO;
import com.example.EasyCart.DTO.CartItemUpdateRequestDTO;
import com.example.EasyCart.Service.CartItemService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart-items")
@Slf4j
public class CartItemController {
    private final CartItemService cartItemService;

    public CartItemController(CartItemService cartItemService) {
        this.cartItemService = cartItemService;
    }

    @PostMapping
    public ResponseEntity<CartItemResponseDTO> addCartItem(@Valid @RequestBody CartItemRequestDTO cartItemRequestDTO) {
        log.info("Adding product to cart. Cart ID: {}, Product ID: {}",
                cartItemRequestDTO.getCartId(),
                cartItemRequestDTO.getProductId());
        CartItemResponseDTO response = cartItemService.addCartItem(cartItemRequestDTO);
        log.info("Product added to cart successfully. Cart Item ID: {}",
                response.getCartItemId());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{cartItemId}")
    public ResponseEntity<CartItemResponseDTO> updateCartItem(
            @PathVariable Long cartItemId,
            @Valid @RequestBody CartItemUpdateRequestDTO cartItemUpdateRequestDTO) {
        log.info("Updating Cart Item ID: {}", cartItemId);
        CartItemResponseDTO response =
                cartItemService.updateCartItem(cartItemId, cartItemUpdateRequestDTO);
        log.info("Cart Item ID: {} updated successfully", cartItemId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{cartItemId}")
    public ResponseEntity<CartItemResponseDTO> getCartItemById(
            @PathVariable Long cartItemId) {
        log.info("Fetching Cart Item based on ID: {}", cartItemId);
        CartItemResponseDTO response = cartItemService.getCartItemById(cartItemId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/cart/{cartId}")
    public ResponseEntity<List<CartItemResponseDTO>> getCartItemsByCartId(
            @PathVariable Long cartId) {
        log.info("Fetching all Cart Items for Cart ID: {}", cartId);
        List<CartItemResponseDTO> responses =
                cartItemService.getCartItemsByCartId(cartId);
        log.info("Total Cart Items found: {}", responses.size());
        return ResponseEntity.ok(responses);
    }

    @DeleteMapping("/{cartItemId}")
    public ResponseEntity<Void> deleteCartItem(
            @PathVariable Long cartItemId) {
        log.info("Deleting Cart Item ID: {}", cartItemId);
        cartItemService.deleteCartItem(cartItemId);
        log.info("Cart Item ID: {} deleted successfully", cartItemId);
        return ResponseEntity.noContent().build();
    }
}
