package com.example.EasyCart.Model;

import com.example.EasyCart.Enum.ProductStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "prod_id_seq")
    @SequenceGenerator(
            name = "prod_id_seq",
            sequenceName = "prod_id_seq",
            initialValue = 30001,
            allocationSize = 1
    )
    private Long productId;

    @NotBlank(message = "Product Name is Required")
    @Column(nullable = false)
    private String productName;

    private String description;

    @NotNull(message = "Product Price is Required")
    @PositiveOrZero(message = "Product Price cannot be negative")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @NotNull(message = "Stock Quantity is Required")
    @PositiveOrZero(message = "Stock Quantity cannot be negative")
    private Integer stockQuantity;

    private String imageUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus productStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}