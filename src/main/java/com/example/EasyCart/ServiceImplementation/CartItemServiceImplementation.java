
package com.example.EasyCart.ServiceImplementation;
import com.example.EasyCart.DTO.CartItemRequestDTO;
import com.example.EasyCart.DTO.CartItemResponseDTO;
import com.example.EasyCart.DTO.CartItemUpdateRequestDTO;
import com.example.EasyCart.Exception.*;
import com.example.EasyCart.Model.Cart;
import com.example.EasyCart.Model.CartItem;
import com.example.EasyCart.Model.Product;
import com.example.EasyCart.Repository.CartItemRepository;
import com.example.EasyCart.Repository.CartRepository;
import com.example.EasyCart.Repository.ProductRepository;
import com.example.EasyCart.Service.CartItemService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
@Slf4j
@Service
public class CartItemServiceImplementation implements CartItemService {
    @Autowired
    private CartItemRepository cartItemRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Override
    @Transactional
    public CartItemResponseDTO addCartItem(CartItemRequestDTO cartItemRequestDTO) {
        Cart cart = cartRepository.findById(cartItemRequestDTO.getCartId())
                .orElseThrow(() -> {
                    log.warn("Cart Item creation failed. Cart not found with ID: {}", cartItemRequestDTO.getCartId());
                    return new CartNotFoundException("Cart not found with ID: " + cartItemRequestDTO.getCartId());
                });
        Product product = productRepository.findById(cartItemRequestDTO.getProductId())
                .orElseThrow(() -> {
                    log.warn("Cart Item creation failed. Product not found with ID: {}", cartItemRequestDTO.getProductId());
                    return new ProductNotFoundException("Product not found with ID: " + cartItemRequestDTO.getProductId());
                });
        Integer requestedQuantity = cartItemRequestDTO.getQuantity();
        if (requestedQuantity > product.getStockQuantity()) {
            log.warn("Insufficient stock for Product ID: {}. Available: {}, Requested: {}", product.getProductId(), product.getStockQuantity(), requestedQuantity);
            throw new IllegalArgumentException("Requested quantity exceeds available stock");
        }
        CartItem cartItem = cartItemRepository.findByCart_CartIdAndProduct_ProductId(cart.getCartId(), product.getProductId()).orElse(null);
        if (cartItem != null) {
            int updatedQuantity = cartItem.getQuantity() + requestedQuantity;
            if (updatedQuantity > product.getStockQuantity()) {
                log.warn("Insufficient stock for updating Cart Item. Product ID: {}", product.getProductId());
                throw new IllegalArgumentException("Requested quantity exceeds available stock");
            }
            cartItem.setQuantity(updatedQuantity);
            log.info("Existing Cart Item updated. Cart ID: {}, Product ID: {}, Quantity: {}", cart.getCartId(), product.getProductId(), updatedQuantity);
        } else {
            cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(requestedQuantity);
            cartItem.setPrice(product.getPrice());
            log.info("New Cart Item created for Cart ID: {}, Product ID: {}", cart.getCartId(), product.getProductId());
        }
        CartItem savedCartItem = cartItemRepository.save(cartItem);
        log.info("Cart Item saved successfully. Cart Item ID: {}", savedCartItem.getCartItemId());
        return convertCartItemToResponseDTO(savedCartItem);
    }
    @Override
    @Transactional
    public CartItemResponseDTO updateCartItem(Long cartItemId, CartItemUpdateRequestDTO cartItemUpdateRequestDTO) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> {
                    log.warn("Cart Item update failed. Cart Item not found with ID: {}", cartItemId);
                    return new CartItemNotFoundException("Cart Item not found with ID: " + cartItemId);
                });
        Product product = cartItem.getProduct();
        Integer requestedQuantity = cartItemUpdateRequestDTO.getQuantity();
        if (requestedQuantity > product.getStockQuantity()) {
            log.warn("Insufficient stock for Product ID: {}. Available: {}, Requested: {}", product.getProductId(), product.getStockQuantity(), requestedQuantity);
            throw new IllegalArgumentException("Requested quantity exceeds available stock");
        }
        cartItem.setQuantity(requestedQuantity);
        CartItem updatedCartItem = cartItemRepository.save(cartItem);
        log.info("Cart Item updated successfully. Cart Item ID: {}, Updated Quantity: {}", updatedCartItem.getCartItemId(), updatedCartItem.getQuantity());
        return convertCartItemToResponseDTO(updatedCartItem);
    }
    @Override
    @Transactional(readOnly = true)
    public CartItemResponseDTO getCartItemById(Long cartItemId) {
        log.info("Fetching Cart Item based on ID: {}", cartItemId);
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> {
                    log.warn("Cart Item not found with ID: {}", cartItemId);
                    return new CartItemNotFoundException("Cart Item not found with ID: " + cartItemId);
                });
        log.info("Cart Item retrieved successfully. Cart Item ID: {}", cartItemId);
        return convertCartItemToResponseDTO(cartItem);
    }
    @Override
    @Transactional(readOnly = true)
    public List<CartItemResponseDTO> getCartItemsByCartId(Long cartId) {
        log.info("Fetching Cart Items for Cart ID: {}", cartId);
        if (!cartRepository.existsById(cartId)) {
            log.warn("Fetching Cart Items failed. Cart not found with ID: {}", cartId);
            throw new CartNotFoundException("Cart not found with ID: " + cartId);
        }
        List<CartItem> cartItems = cartItemRepository.findAllByCart_CartId(cartId);
        log.info("Total Cart Items found for Cart ID {}: {}", cartId, cartItems.size());
        return cartItems.stream().map(this::convertCartItemToResponseDTO).toList();
    }
    @Override
    @Transactional
    public void deleteCartItem(Long cartItemId) {
        log.info("Deleting Cart Item with ID: {}", cartItemId);
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> {
                    log.warn("Cart Item deletion failed. Cart Item not found with ID: {}", cartItemId);
                    return new CartItemNotFoundException("Cart Item not found with ID: " + cartItemId);
                });
        cartItemRepository.delete(cartItem);
        log.info("Cart Item deleted successfully. Cart Item ID: {}", cartItemId);
    }
    private CartItemResponseDTO convertCartItemToResponseDTO(CartItem cartItem) {
        CartItemResponseDTO cartItemResponseDTO = modelMapper.map(cartItem, CartItemResponseDTO.class);
        cartItemResponseDTO.setCartId(cartItem.getCart().getCartId());
        cartItemResponseDTO.setProductId(cartItem.getProduct().getProductId());
        cartItemResponseDTO.setProductName(cartItem.getProduct().getProductName());
        BigDecimal totalPrice = cartItem.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity()));
        cartItemResponseDTO.setTotalPrice(totalPrice);
        return cartItemResponseDTO;
    }
}
