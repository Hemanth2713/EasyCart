package com.example.EasyCart.Repository;

import com.example.EasyCart.Model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {

    boolean existsByUser_UserId(Long userId);

    Optional<Cart> findByUser_UserId(Long userId);
}