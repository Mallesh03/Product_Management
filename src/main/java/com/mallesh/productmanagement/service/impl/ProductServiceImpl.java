package com.mallesh.productmanagement.service.impl;

import com.mallesh.productmanagement.dto.ProductRequestDTO;
import com.mallesh.productmanagement.dto.ProductResponseDTO;
import com.mallesh.productmanagement.entity.Product;
import com.mallesh.productmanagement.exception.ProductNotFoundException;
import com.mallesh.productmanagement.mapper.ProductMapper;
import com.mallesh.productmanagement.repository.ProductRepository;
import com.mallesh.productmanagement.service.ProductService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO dto) {
        Product product = productMapper.requestDTOToEntity(dto);
        Product savedProduct = productRepository.save(product);
        return productMapper.entityToResponseDTO(savedProduct);
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::entityToResponseDTO)
                .toList();
    }

    @Override
    public ProductResponseDTO getProductById(Long id) {
        Product product = findProductById(id);
        return productMapper.entityToResponseDTO(product);
    }

    @Override
    @Transactional
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {
        Product existingProduct = findProductById(id);
        existingProduct.setName(dto.getName());
        existingProduct.setPrice(dto.getPrice());
        existingProduct.setQuantity(dto.getQuantity());

        Product updatedProduct = productRepository.save(existingProduct);
        return productMapper.entityToResponseDTO(updatedProduct);
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
        Product product = findProductById(id);
        productRepository.delete(product);
    }

    private Product findProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
    }
}