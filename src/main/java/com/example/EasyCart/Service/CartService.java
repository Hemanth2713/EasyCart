package com.example.EasyCart.Service;

import com.example.EasyCart.DTO.CartRequestDTO;
import com.example.EasyCart.DTO.CartResponseDTO;

import java.util.List;

public interface CartService {

    CartResponseDTO createCart(CartRequestDTO cartRequestDTO);

    List<CartResponseDTO> getAllCarts();

    CartResponseDTO getCartById(Long cartId);

    CartResponseDTO getCartByUserId(Long userId);

    void deleteCart(Long cartId);
}