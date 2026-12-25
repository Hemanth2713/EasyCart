package com.example.EasyCart.ServiceImplementation;

import com.example.EasyCart.DTO.CartItemResponseDTO;
import com.example.EasyCart.DTO.CartRequestDTO;
import com.example.EasyCart.DTO.CartResponseDTO;
import com.example.EasyCart.Exception.CartFoundException;
import com.example.EasyCart.Exception.CartNotFoundException;
import com.example.EasyCart.Exception.UserNotFoundException;
import com.example.EasyCart.Model.Cart;
import com.example.EasyCart.Model.CartItem;
import com.example.EasyCart.Model.User;
import com.example.EasyCart.Repository.CartRepository;
import com.example.EasyCart.Repository.UserRepository;
import com.example.EasyCart.Service.CartService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class CartServiceImplementation implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    @Transactional
    public CartResponseDTO createCart(CartRequestDTO cartRequestDTO) {
        log.info("Initiating Cart creation for User ID: {}", cartRequestDTO.getUserId());
        if (cartRepository.existsByUser_UserId(cartRequestDTO.getUserId())) {
            log.warn("Cart creation failed. Cart already exists for User ID: {}", cartRequestDTO.getUserId());
            throw new CartFoundException("Cart already exists for User ID: " + cartRequestDTO.getUserId());
        }
        User user = userRepository.findById(cartRequestDTO.getUserId())
                .orElseThrow(() -> {
                    log.warn("Cart creation failed. User not found with ID: {}", cartRequestDTO.getUserId());
                    return new UserNotFoundException("User not found with User ID: " + cartRequestDTO.getUserId());
                });

        Cart cart = new Cart();
        cart.setUser(user);
//        cart.setCreatedAt(LocalDateTime.now());
//        cart.setUpdatedAt(LocalDateTime.now());

        Cart savedCart = cartRepository.save(cart);
        log.info("Cart created successfully. Cart ID: {}, User ID: {}",
                savedCart.getCartId(), user.getUserId());

        return convertToResponseDTO(savedCart);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CartResponseDTO> getAllCarts() {
        log.info("Fetching all Carts from the Database");
        List<Cart> carts = cartRepository.findAll();
        log.info("Total number of Carts retrieved: {}", carts.size());
        return carts.stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CartResponseDTO getCartById(Long cartId) {
        log.info("Fetching Cart based on Cart ID: {}", cartId);
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> {
                    log.warn("Cart not found with Cart ID: {}", cartId);
                    return new CartNotFoundException("Cart not found with Cart ID: " + cartId);
                });
        log.info("Cart retrieved successfully. Cart ID: {}", cartId);
        return convertToResponseDTO(cart);
    }

    @Override
    @Transactional(readOnly = true)
    public CartResponseDTO getCartByUserId(Long userId) {
        log.info("Fetching Cart for User ID: {}", userId);
        if (!userRepository.existsById(userId)) {
            log.warn("Cart retrieval failed. User not found with ID: {}", userId);
            throw new UserNotFoundException("User not found with User ID: " + userId);
        }
        Cart cart = cartRepository.findByUser_UserId(userId)
                .orElseThrow(() -> {
                    log.warn("No Cart found for User ID: {}", userId);
                    return new CartNotFoundException("Cart not found for User ID: " + userId);
                });
        log.info("Cart retrieved successfully for User ID: {}", userId);
        return convertToResponseDTO(cart);
    }

    @Override
    @Transactional
    public void deleteCart(Long cartId) {
        log.info("Initiating Cart deletion for Cart ID: {}", cartId);
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> {
                    log.warn("Cart deletion failed. Cart not found with ID: {}", cartId);
                    return new CartNotFoundException("Cart not found with Cart ID: " + cartId);
                });
        cartRepository.delete(cart);
        log.info("Cart deleted successfully. Cart ID: {}", cartId);
    }

    private CartResponseDTO convertToResponseDTO(Cart cart) {
        CartResponseDTO cartResponseDTO = modelMapper.map(cart, CartResponseDTO.class);
        cartResponseDTO.setUserId(cart.getUser().getUserId());
        cartResponseDTO.setUserName(
                cart.getUser().getFirstName() + " " + cart.getUser().getLastName()
        );
        List<CartItemResponseDTO> cartItemResponseDTOS = cart.getCartItems()
                .stream()
                .map(this::convertCartItemToResponseDTO)
                .toList();
        cartResponseDTO.setCartItems(cartItemResponseDTOS);
        return cartResponseDTO;
    }

    private CartItemResponseDTO convertCartItemToResponseDTO(CartItem cartItem) {
        CartItemResponseDTO cartItemResponseDTO = modelMapper.map(cartItem, CartItemResponseDTO.class);
        cartItemResponseDTO.setCartId(cartItem.getCart().getCartId());
        cartItemResponseDTO.setProductId(cartItem.getProduct().getProductId());
        cartItemResponseDTO.setProductName(cartItem.getProduct().getProductName());
        BigDecimal totalPrice = cartItem.getPrice()
                .multiply(BigDecimal.valueOf(cartItem.getQuantity()));
        cartItemResponseDTO.setTotalPrice(totalPrice);
        return cartItemResponseDTO;
    }
}