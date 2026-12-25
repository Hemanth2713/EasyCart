package com.example.EasyCart.ServiceImplementation;
import com.example.EasyCart.DTO.ProductRequestDTO;
import com.example.EasyCart.DTO.ProductResponseDTO;
import com.example.EasyCart.Enum.ProductStatus;
import com.example.EasyCart.Exception.CategoryNotFoundException;
import com.example.EasyCart.Exception.ProductFoundException;
import com.example.EasyCart.Exception.ProductNotFoundException;
import com.example.EasyCart.Model.Category;
import com.example.EasyCart.Model.Product;
import com.example.EasyCart.Repository.CategoryRepository;
import com.example.EasyCart.Repository.ProductRepository;
import com.example.EasyCart.Service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
@Slf4j
@Service
public class ProductServiceImplementation implements ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public ProductResponseDTO saveProduct(ProductRequestDTO productRequestDTO) {
        log.info("Initiating product creation for Product Name: {}",productRequestDTO.getProductName());
        if(productRepository.existsByProductName(productRequestDTO.getProductName())){
            log.warn("Product creation failed. Product already exists with Name: {}",productRequestDTO.getProductName());
            throw new ProductFoundException("Product already exists with Product Name: "+productRequestDTO.getProductName());
        }
        Category category=categoryRepository.findById(productRequestDTO.getCategoryId())
                .orElseThrow(()->{
                    log.warn("Product creation failed. Category not found with ID: {}",productRequestDTO.getCategoryId());
                    return new CategoryNotFoundException("Category not found with Category ID: "+productRequestDTO.getCategoryId());
                });
        Product product=modelMapper.map(productRequestDTO,Product.class);
        product.setProductId(null);
        product.setCategory(category);
        product.setProductStatus(ProductStatus.ACTIVE);
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        Product savedProduct=productRepository.save(product);
        log.info("Product created successfully. Product ID: {}, Product Name: {}",savedProduct.getProductId(),savedProduct.getProductName());
        return convertToResponseDTO(savedProduct);
    }


    @Override
    public List<ProductResponseDTO> getAllProducts() {
        log.info("Fetching all products from the database");
        List<ProductResponseDTO> responses=productRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .toList();
        log.info("Successfully fetched {} products",responses.size());
        return responses;
    }

    @Override
    public ProductResponseDTO getProduct(Long productID) {
        log.info("Fetching product with Product ID: {}",productID);
        Product product=productRepository.findById(productID)
                .orElseThrow(()->{
                    log.warn("Product not found with Product ID: {}",productID);
                    return new ProductNotFoundException("Product not found with Product ID: "+productID);
                });
        log.info("Product fetched successfully. Product Name: {}",product.getProductName());
        return convertToResponseDTO(product);
    }

    @Override
    public ProductResponseDTO updateProduct(Long productID,ProductRequestDTO productRequestDTO) {
        log.info("Initiating product update for Product ID: {}",productID);
        Product existingProduct=productRepository.findById(productID)
                .orElseThrow(()->{
                    log.warn("Product update failed. Product not found with Product ID: {}",productID);
                    return new ProductNotFoundException("Product not found with Product ID: "+productID);
                });
        if(productRepository.existsByProductNameAndProductIdNot(productRequestDTO.getProductName(),productID)){
            log.warn("Product update failed. Another product already exists with Name: {}",productRequestDTO.getProductName());
            throw new ProductFoundException("Another product already exists with Product Name: "+productRequestDTO.getProductName());
        }
        Category category=categoryRepository.findById(productRequestDTO.getCategoryId())
                .orElseThrow(()->{
                    log.warn("Product update failed. Category not found with ID: {}",productRequestDTO.getCategoryId());
                    return new CategoryNotFoundException("Category not found with Category ID: "+productRequestDTO.getCategoryId());
                });
        modelMapper.map(productRequestDTO,existingProduct);
        existingProduct.setCategory(category);
        existingProduct.setUpdatedAt(LocalDateTime.now());
        Product updatedProduct=productRepository.save(existingProduct);
        log.info("Product updated successfully. Product ID: {}, Product Name: {}",updatedProduct.getProductId(),updatedProduct.getProductName());
        return convertToResponseDTO(updatedProduct);
    }

    @Override
    public String deleteProduct(Long productID) {
        log.info("Initiating deletion of product with Product ID: {}",productID);
        Product product=productRepository.findById(productID)
                .orElseThrow(()->{
                    log.warn("Product deletion failed. Product not found with Product ID: {}",productID);
                    return new ProductNotFoundException("Product not found with Product ID: "+productID);
                });
        productRepository.delete(product);
        log.info("Product deleted successfully. Product ID: {}, Product Name: {}",productID,product.getProductName());
        return "Product deleted successfully with Product ID: "+productID;
    }

    @Override
    public ProductResponseDTO updateProductStatus(Long productID) {
        log.info("Updating Product Status for Product ID: {}",productID);
        Product product=productRepository.findById(productID).orElseThrow(
                ()->new ProductNotFoundException("Product Not Found with the given ID: "+productID)
        );
        if(product.getProductStatus().equals(ProductStatus.ACTIVE)){
            product.setProductStatus(ProductStatus.INACTIVE);
        }
        else if(product.getProductStatus().equals(ProductStatus.INACTIVE)){
            product.setProductStatus(ProductStatus.ACTIVE);
        }
        else{
            log.warn("Product status cannot be toggled for Product ID: {}. Current Status: {}",productID,product.getProductStatus());
            throw new IllegalStateException("Product status cannot be toggled from: "+product.getProductStatus());
        }
        Product updatedProduct=productRepository.save(product);
        log.info("Product Status Updated Successfully. Product ID: {}, New Status: {}",productID,updatedProduct.getProductStatus());
        return convertToResponseDTO(updatedProduct);
    }


    private ProductResponseDTO convertToResponseDTO(Product product) {
        ProductResponseDTO response=modelMapper.map(product,ProductResponseDTO.class);
        if(product.getCategory()!=null){
            response.setCategoryId(product.getCategory().getCategoryId());
            response.setCategoryName(product.getCategory().getCategoryName());
        }
        return response;
    }
}