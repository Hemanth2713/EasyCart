
package com.example.EasyCart.DTO;

import com.example.EasyCart.Enum.CategoryStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryResponseDTO {

    private Long categoryId;
    private String categoryName;
    private String description;
    private CategoryStatus categoryStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
