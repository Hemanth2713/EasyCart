package com.example.EasyCart.Service;

import com.example.EasyCart.DTO.CategoryRequestDTO;
import com.example.EasyCart.DTO.CategoryResponseDTO;

import java.util.List;

public interface CategoryService {
    CategoryResponseDTO saveCategory(CategoryRequestDTO category);

    List<CategoryResponseDTO> getAllCategories();

    CategoryResponseDTO getCategoryById(Long categoryId);

    CategoryResponseDTO searchByCategoryName(String categoryName);
   
    CategoryResponseDTO updateCategory(Long categoryId, CategoryRequestDTO categoryRequestDTO);

    String deleteCategory(Long categoryId);


    CategoryResponseDTO updateCategoryStatus(Long categoryId);
}
