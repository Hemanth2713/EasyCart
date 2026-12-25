package com.example.EasyCart.Repository;

import com.example.EasyCart.Model.Product;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    boolean existsByProductName(@NotBlank(message = "Product Name is Required") String productName);

    boolean existsByProductNameAndProductIdNot(@NotBlank(message = "Product Name is Required") String productName, Long productID);
}
