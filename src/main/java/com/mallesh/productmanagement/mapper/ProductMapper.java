package com.mallesh.productmanagement.mapper;

import com.mallesh.productmanagement.dto.ProductRequestDTO;
import com.mallesh.productmanagement.dto.ProductResponseDTO;
import com.mallesh.productmanagement.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponseDTO entityToResponseDTO(Product product) {
        return ProductResponseDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .build();
    }

    public Product requestDTOToEntity(ProductRequestDTO dto) {
        return Product.builder()
                .name(dto.getName())
                .price(dto.getPrice())
                .quantity(dto.getQuantity())
                .build();
    }
}