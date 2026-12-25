package com.example.EasyCart.Config;

import com.example.EasyCart.DTO.ProductRequestDTO;
import com.example.EasyCart.Model.Product;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        // Create an empty mapping configuration
        modelMapper.emptyTypeMap(ProductRequestDTO.class, Product.class)
                .addMappings(mapper -> {
                    mapper.skip(Product::setProductId);
                    mapper.skip(Product::setCategory);
                })
                .implicitMappings();

        return modelMapper;
    }
}