package com.mallesh.productmanagement.service;

import com.mallesh.productmanagement.dto.ProductRequestDTO;
import com.mallesh.productmanagement.dto.ProductResponseDTO;
import java.util.List;

public interface ProductService {

    ProductResponseDTO createProduct(ProductRequestDTO dto);

    List<ProductResponseDTO> getAllProducts();

    ProductResponseDTO getProductById(Long id);

    ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto);

    void deleteProduct(Long id);
}