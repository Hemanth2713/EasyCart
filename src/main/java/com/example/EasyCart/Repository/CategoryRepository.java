package com.example.EasyCart.Repository;

import com.example.EasyCart.Model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {
    Optional<Category> findByCategoryName(String categoryName);

    boolean existsByCategoryName(@NotBlank(message = "Category Name is Required") @Size(min = 3, max = 50, message = "Category Name must be between 3 and 50 characters") String categoryName);

    boolean existsByCategoryNameAndCategoryIdNot(@NotBlank(message = "Category Name is Required") @Size(min = 3, max = 50, message = "Category Name must be between 3 and 50 characters") String categoryName, Long categoryId);
}
