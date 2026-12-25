package com.example.EasyCart.Controller;
import com.example.EasyCart.DTO.CategoryRequestDTO;
import com.example.EasyCart.DTO.CategoryResponseDTO;
import com.example.EasyCart.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Slf4j
@RestController
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public ResponseEntity<CategoryResponseDTO> createCategory(@Valid @RequestBody CategoryRequestDTO categoryRequestDTO) {
        log.info("Received request to create a new category. Category Name: {}",categoryRequestDTO.getCategoryName());
        CategoryResponseDTO response=categoryService.saveCategory(categoryRequestDTO);
        log.info("Category created successfully. Category ID: {}, Category Name: {}",response.getCategoryId(),response.getCategoryName());
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategories() {
        log.info("Received request to fetch all categories");
        List<CategoryResponseDTO> responses=categoryService.getAllCategories();
        log.info("Successfully fetched {} categories",responses.size());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> getCategoryById(@PathVariable("id") Long categoryId) {
        log.info("Received request to fetch category with Category ID: {}",categoryId);
        CategoryResponseDTO response=categoryService.getCategoryById(categoryId);
        log.info("Category fetched successfully. Category ID: {}, Category Name: {}",categoryId,response.getCategoryName());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<CategoryResponseDTO> getCategoryByName(@RequestParam String categoryName) {
        log.info("Received request to search category by Category Name: {}",categoryName);
        CategoryResponseDTO response=categoryService.searchByCategoryName(categoryName);
        log.info("Category found successfully. Category ID: {}, Category Name: {}",response.getCategoryId(),response.getCategoryName());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> updateCategory(@PathVariable("id") Long categoryId,@Valid @RequestBody CategoryRequestDTO categoryRequestDTO) {
        log.info("Received request to update category with Category ID: {}",categoryId);
        CategoryResponseDTO response=categoryService.updateCategory(categoryId,categoryRequestDTO);
        log.info("Category updated successfully. Category ID: {}, Category Name: {}",response.getCategoryId(),response.getCategoryName());
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategoryById(@PathVariable("id") Long categoryId) {
        log.info("Received request to delete category with Category ID: {}",categoryId);
        String message=categoryService.deleteCategory(categoryId);
        log.info("Category deleted successfully. Category ID: {}",categoryId);
        return ResponseEntity.ok(message);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<CategoryResponseDTO> toggleCategoryStatus(@PathVariable("id") Long categoryId) {
        log.info("Received request to toggle category status. Category ID: {}",categoryId);
        CategoryResponseDTO response=categoryService.updateCategoryStatus(categoryId);
        log.info("Category status updated successfully. Category ID: {}, New Status: {}",categoryId,response.getCategoryStatus());
        return ResponseEntity.ok(response);
    }
}