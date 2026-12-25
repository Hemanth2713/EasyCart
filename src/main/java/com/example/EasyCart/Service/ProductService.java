package com.example.EasyCart.Service;

import com.example.EasyCart.DTO.ProductRequestDTO;
import com.example.EasyCart.DTO.ProductResponseDTO;

import java.util.List;

public interface ProductService {
    ProductResponseDTO saveProduct(ProductRequestDTO productRequestDTO);

    List<ProductResponseDTO> getAllProducts();

    ProductResponseDTO getProduct(Long productID);


    ProductResponseDTO updateProduct(Long productID, ProductRequestDTO productRequestDTO);

    String deleteProduct(Long productID);

    ProductResponseDTO updateProductStatus(Long productID);
}
