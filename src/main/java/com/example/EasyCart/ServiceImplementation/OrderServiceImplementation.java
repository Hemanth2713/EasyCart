package com.example.EasyCart.ServiceImplementation;

import com.example.EasyCart.DTO.OrderItemResponseDTO;
import com.example.EasyCart.DTO.OrderRequestDTO;
import com.example.EasyCart.DTO.OrderResponseDTO;
import com.example.EasyCart.Enum.OrderStatus;
import com.example.EasyCart.Exception.AddressNotFoundException;
import com.example.EasyCart.Exception.CartNotFoundException;
import com.example.EasyCart.Exception.OrderNotFoundException;
import com.example.EasyCart.Exception.UserNotFoundException;
import com.example.EasyCart.Model.*;
import com.example.EasyCart.Repository.*;
import com.example.EasyCart.Service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class OrderServiceImplementation implements OrderService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    @Transactional
    public OrderResponseDTO placeOrder(OrderRequestDTO orderRequestDTO) {
        User user = userRepository.findById(orderRequestDTO.getUserId())
                .orElseThrow(() -> {
                    log.warn("Order creation failed. User not found with ID: {}", orderRequestDTO.getUserId());
                    return new UserNotFoundException("User not found with ID: " + orderRequestDTO.getUserId());
                });

        Address address = addressRepository.findById(orderRequestDTO.getAddressId())
                .orElseThrow(() -> {
                    log.warn("Order creation failed. Address not found with ID: {}", orderRequestDTO.getAddressId());
                    return new AddressNotFoundException("Address not found with ID: " + orderRequestDTO.getAddressId());
                });

        if (!address.getUser().getUserId().equals(user.getUserId())) {
            throw new IllegalArgumentException("The selected address does not belong to this user");
        }

        Cart cart = cartRepository.findByUser_UserId(user.getUserId())
                .orElseThrow(() -> {
                    log.warn("Order creation failed. Cart not found for User ID: {}", user.getUserId());
                    return new CartNotFoundException("Cart not found for User ID: " + user.getUserId());
                });

        if (cart.getCartItems() == null || cart.getCartItems().isEmpty()) {
            throw new IllegalArgumentException("Cannot place an order with an empty cart");
        }

        Order order = new Order();
        order.setUser(user);
        order.setAddress(address);
        order.setPaymentMethod(orderRequestDTO.getPaymentMethod());
        order.setOrderStatus(OrderStatus.PLACED);
        order.setOrderItems(new ArrayList<>());

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CartItem cartItem : cart.getCartItems()) {
            Product product = cartItem.getProduct();

            if (product.getStockQuantity() < cartItem.getQuantity()) {
                throw new IllegalArgumentException("Insufficient stock for product: " + product.getProductName());
            }

            BigDecimal itemTotal = cartItem.getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getPrice());
            orderItem.setTotalPrice(itemTotal);

            order.getOrderItems().add(orderItem);
            totalAmount = totalAmount.add(itemTotal);

            product.setStockQuantity(product.getStockQuantity() - cartItem.getQuantity());
            productRepository.save(product);
        }

        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.save(order);

        cart.getCartItems().clear();
        cartRepository.save(cart);

        log.info("Order placed successfully. Order ID: {}, User ID: {}, Total Amount: {}",
                savedOrder.getOrderId(), user.getUserId(), savedOrder.getTotalAmount());

        return convertToOrderResponseDTO(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getAllOrders() {
        log.info("Fetching all orders");
        List<Order> orders = orderRepository.findAll();
        log.info("Total orders found: {}", orders.size());
        return orders.stream().map(this::convertToOrderResponseDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponseDTO getOrderById(Long orderId) {
        log.info("Fetching order with ID: {}", orderId);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> {
                    log.warn("Order not found with ID: {}", orderId);
                    return new OrderNotFoundException("Order not found with ID: " + orderId);
                });

        return convertToOrderResponseDTO(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getOrdersByUserId(Long userId) {
        log.info("Fetching orders for User ID: {}", userId);

        if (!userRepository.existsById(userId)) {
            log.warn("Order retrieval failed. User not found with ID: {}", userId);
            throw new UserNotFoundException("User not found with ID: " + userId);
        }

        List<Order> orders = orderRepository.findAllByUser_UserId(userId);
        log.info("Total orders found for User ID {}: {}", userId, orders.size());

        return orders.stream().map(this::convertToOrderResponseDTO).toList();
    }

    @Override
    @Transactional
    public OrderResponseDTO cancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> {
                    log.warn("Order cancellation failed. Order not found with ID: {}", orderId);
                    return new OrderNotFoundException("Order not found with ID: " + orderId);
                });

        if (order.getOrderStatus() == OrderStatus.CANCELLED) {
            throw new IllegalArgumentException("Order is already cancelled");
        }

        if (order.getOrderStatus() == OrderStatus.SHIPPED
                || order.getOrderStatus() == OrderStatus.OUT_FOR_DELIVERY
                || order.getOrderStatus() == OrderStatus.DELIVERED
                || order.getOrderStatus() == OrderStatus.RETURNED) {
            throw new IllegalArgumentException("This order cannot be cancelled at its current status");
        }

        for (OrderItem orderItem : order.getOrderItems()) {
            Product product = orderItem.getProduct();
            product.setStockQuantity(product.getStockQuantity() + orderItem.getQuantity());
            productRepository.save(product);
        }

        order.setOrderStatus(OrderStatus.CANCELLED);
        Order cancelledOrder = orderRepository.save(order);

        log.info("Order cancelled successfully. Order ID: {}", orderId);

        return convertToOrderResponseDTO(cancelledOrder);
    }

    private OrderResponseDTO convertToOrderResponseDTO(Order order) {
        OrderResponseDTO responseDTO = modelMapper.map(order, OrderResponseDTO.class);

        responseDTO.setUserId(order.getUser().getUserId());
        responseDTO.setUserName(order.getUser().getFirstName() + " " + order.getUser().getLastName());
        responseDTO.setAddressId(order.getAddress().getAddressId());

        Address address = order.getAddress();
        responseDTO.setDeliveryAddress(
                address.getHouseNumber() + ", " +
                        address.getStreet() + ", " +
                        address.getArea() + ", " +
                        address.getCity() + ", " +
                        address.getState() + " - " +
                        address.getPincode() + ", " +
                        address.getCountry()
        );

        List<OrderItemResponseDTO> orderItemResponses = order.getOrderItems().stream()
                .map(orderItem -> {
                    OrderItemResponseDTO itemDTO = modelMapper.map(orderItem, OrderItemResponseDTO.class);
                    itemDTO.setOrderId(order.getOrderId());
                    itemDTO.setProductId(orderItem.getProduct().getProductId());
                    itemDTO.setProductName(orderItem.getProduct().getProductName());
                    return itemDTO;
                }).toList();

        responseDTO.setOrderItems(orderItemResponses);

        return responseDTO;
    }
}