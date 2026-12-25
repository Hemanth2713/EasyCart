package com.example.EasyCart.ServiceImplementation;
import com.example.EasyCart.DTO.CategoryRequestDTO;
import com.example.EasyCart.DTO.CategoryResponseDTO;
import com.example.EasyCart.Enum.CategoryStatus;
import com.example.EasyCart.Exception.CategoryFoundException;
import com.example.EasyCart.Exception.CategoryNotFoundException;
import com.example.EasyCart.Model.Category;
import com.example.EasyCart.Repository.CategoryRepository;
import com.example.EasyCart.Service.CategoryService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
@Service
@Slf4j
public class CategoryServiceImplementation implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CategoryResponseDTO saveCategory(CategoryRequestDTO categoryRequestDTO) {
        log.info("Initiating category creation. Category Name: {}",categoryRequestDTO.getCategoryName());
        if(categoryRepository.existsByCategoryName(categoryRequestDTO.getCategoryName())){
            log.warn("Category creation failed. Category already exists with Name: {}",categoryRequestDTO.getCategoryName());
            throw new CategoryFoundException("Category already exists with Category Name: "+categoryRequestDTO.getCategoryName());
        }
        Category category=modelMapper.map(categoryRequestDTO,Category.class);
        category.setCreatedAt(LocalDateTime.now());
        category.setUpdatedAt(LocalDateTime.now());
        category.setCategoryStatus(CategoryStatus.ACTIVE);
        Category savedCategory=categoryRepository.save(category);
        log.info("Category created successfully. Category ID: {}, Category Name: {}",savedCategory.getCategoryId(),savedCategory.getCategoryName());
        return modelMapper.map(savedCategory,CategoryResponseDTO.class);
    }

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        log.info("Fetching all categories from the database");
        List<CategoryResponseDTO> responses=categoryRepository.findAll()
                .stream()
                .map(category->modelMapper.map(category,CategoryResponseDTO.class))
                .toList();
        log.info("Successfully fetched {} categories",responses.size());
        return responses;
    }

    @Override
    public CategoryResponseDTO getCategoryById(Long categoryId) {
        log.info("Fetching category with Category ID: {}",categoryId);
        Category category=categoryRepository.findById(categoryId)
                .orElseThrow(()->{
                    log.warn("Category not found with Category ID: {}",categoryId);
                    return new CategoryNotFoundException("Category not found with Category ID: "+categoryId);
                });
        log.info("Category fetched successfully. Category ID: {}, Category Name: {}",categoryId,category.getCategoryName());
        return modelMapper.map(category,CategoryResponseDTO.class);
    }

    @Override
    public CategoryResponseDTO searchByCategoryName(String categoryName) {
        log.info("Searching category with Category Name: {}",categoryName);
        Category category=categoryRepository.findByCategoryName(categoryName)
                .orElseThrow(()->{
                    log.warn("Category not found with Category Name: {}",categoryName);
                    return new CategoryNotFoundException("Category not found with Category Name: "+categoryName);
                });
        log.info("Category found successfully. Category ID: {}, Category Name: {}",category.getCategoryId(),category.getCategoryName());
        return modelMapper.map(category,CategoryResponseDTO.class);
    }

    @Override
    public CategoryResponseDTO updateCategory(Long categoryId,CategoryRequestDTO categoryRequestDTO) {
        log.info("Initiating category update for Category ID: {}",categoryId);
        Category category=categoryRepository.findById(categoryId)
                .orElseThrow(()->{
                    log.warn("Category update failed. Category not found with Category ID: {}",categoryId);
                    return new CategoryNotFoundException("Category not found with Category ID: "+categoryId);
                });
        if(categoryRepository.existsByCategoryNameAndCategoryIdNot(categoryRequestDTO.getCategoryName(),categoryId)){
            log.warn("Category update failed. Another category already exists with Name: {}",categoryRequestDTO.getCategoryName());
            throw new CategoryFoundException("Another category already exists with Category Name: "+categoryRequestDTO.getCategoryName());
        }
        category.setCategoryName(categoryRequestDTO.getCategoryName());
        category.setDescription(categoryRequestDTO.getDescription());
        category.setUpdatedAt(LocalDateTime.now());
        Category updatedCategory=categoryRepository.save(category);
        log.info("Category updated successfully. Category ID: {}, Category Name: {}",updatedCategory.getCategoryId(),updatedCategory.getCategoryName());
        return modelMapper.map(updatedCategory,CategoryResponseDTO.class);
    }

    @Override
    public String deleteCategory(Long categoryId) {
        log.info("Initiating deletion of category with Category ID: {}",categoryId);
        Category category=categoryRepository.findById(categoryId)
                .orElseThrow(()->{
                    log.warn("Category deletion failed. Category not found with Category ID: {}",categoryId);
                    return new CategoryNotFoundException("Category not found with Category ID: "+categoryId);
                });
        categoryRepository.delete(category);
        log.info("Category deleted successfully. Category ID: {}, Category Name: {}",categoryId,category.getCategoryName());
        return "Category deleted successfully with Category ID: "+categoryId;
    }

    @Override
    public CategoryResponseDTO updateCategoryStatus(Long categoryId) {
        log.info("Initiating category status update for Category ID: {}",categoryId);
        Category category=categoryRepository.findById(categoryId)
                .orElseThrow(()->{
                    log.warn("Category status update failed. Category not found with Category ID: {}",categoryId);
                    return new CategoryNotFoundException("Category not found with Category ID: "+categoryId);
                });
        if(category.getCategoryStatus()==CategoryStatus.ACTIVE){
            category.setCategoryStatus(CategoryStatus.INACTIVE);
        }
        else if(category.getCategoryStatus()==CategoryStatus.INACTIVE){
            category.setCategoryStatus(CategoryStatus.ACTIVE);
        }
        category.setUpdatedAt(LocalDateTime.now());
        Category updatedCategory=categoryRepository.save(category);
        log.info("Category status updated successfully. Category ID: {}, New Status: {}",categoryId,updatedCategory.getCategoryStatus());
        return modelMapper.map(updatedCategory,CategoryResponseDTO.class);
    }
}