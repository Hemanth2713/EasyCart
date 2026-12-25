package com.example.EasyCart.Controller;
import com.example.EasyCart.DTO.ProductRequestDTO;
import com.example.EasyCart.DTO.ProductResponseDTO;
import com.example.EasyCart.Service.ProductService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/products")
@Slf4j
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO productRequestDTO) {
        log.info("Received request to create a new product. Product Name: {}",productRequestDTO.getProductName());
        ProductResponseDTO product=productService.saveProduct(productRequestDTO);
        log.info("Product created successfully. Product ID: {}, Product Name: {}",product.getProductId(),product.getProductName());
        return new ResponseEntity<>(product,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        log.info("Received request to fetch all products");
        List<ProductResponseDTO> products=productService.getAllProducts();
        log.info("Successfully fetched {} products",products.size());
        return new ResponseEntity<>(products,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable("id") Long productID) {
        log.info("Received request to fetch product with Product ID: {}",productID);
        ProductResponseDTO product=productService.getProduct(productID);
        log.info("Successfully fetched product. Product ID: {}, Product Name: {}",productID,product.getProductName());
        return new ResponseEntity<>(product,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable("id") Long productID,@Valid @RequestBody ProductRequestDTO productRequestDTO) {
        log.info("Received request to update product with Product ID: {}",productID);
        ProductResponseDTO product=productService.updateProduct(productID,productRequestDTO);
        log.info("Product updated successfully. Product ID: {}, Product Name: {}",product.getProductId(),product.getProductName());
        return new ResponseEntity<>(product,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProductById(@PathVariable("id") Long productID) {
        log.info("Received request to delete product with Product ID: {}",productID);
        String message=productService.deleteProduct(productID);
        log.info("Product deleted successfully. Product ID: {}",productID);
        return new ResponseEntity<>(message,HttpStatus.OK);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ProductResponseDTO> toggleProductStatus(@PathVariable("id") Long productID) {
        log.info("Received request to toggle product status. Product ID: {}",productID);
        ProductResponseDTO product=productService.updateProductStatus(productID);
        log.info("Product status updated successfully. Product ID: {}, New Status: {}",productID,product.getProductStatus());
        return new ResponseEntity<>(product,HttpStatus.OK);
    }
}