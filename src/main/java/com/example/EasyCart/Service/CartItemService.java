
package com.example.EasyCart.Service;

import com.example.EasyCart.DTO.CartItemRequestDTO;
import com.example.EasyCart.DTO.CartItemResponseDTO;
import com.example.EasyCart.DTO.CartItemUpdateRequestDTO;

import java.util.List;

public interface CartItemService {
    CartItemResponseDTO addCartItem(CartItemRequestDTO cartItemRequestDTO);
    CartItemResponseDTO updateCartItem(Long cartItemId, CartItemUpdateRequestDTO cartItemUpdateRequestDTO);
    CartItemResponseDTO getCartItemById(Long cartItemId);
    List<CartItemResponseDTO> getCartItemsByCartId(Long cartId);
    void deleteCartItem(Long cartItemId);
}
