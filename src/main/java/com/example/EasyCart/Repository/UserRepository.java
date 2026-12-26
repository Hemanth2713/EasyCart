package com.example.EasyCart.Repository;

import com.example.EasyCart.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    boolean existsByEmail(String email);

    Collection<User> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String name, String name1);

    Optional<User> findByEmail(String email);
}
