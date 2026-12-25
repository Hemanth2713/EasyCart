package com.example.EasyCart.Model;

import com.example.EasyCart.Enum.CategoryStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "categories")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cat_id_seq")
    @SequenceGenerator(name = "cat_id_seq",sequenceName = "cat_id_seq",initialValue = 20001,allocationSize = 1)
    private Long categoryId;
    @NotBlank(message = "Category Name is Required")
    private String categoryName;
    private String description;

    @Enumerated(EnumType.STRING)
    private CategoryStatus categoryStatus;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

}
