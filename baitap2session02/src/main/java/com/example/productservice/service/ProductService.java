package com.example.productservice.service;

import com.example.productservice.dto.ProductResponseDTO;
import com.example.productservice.repository.ProductRepository;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Optional<ProductResponseDTO> findById(Long id) {
        return repository.findById(id)
                .map(product -> new ProductResponseDTO(
                        product.getId(),
                        product.getName(),
                        product.getSellPrice()
                ));
    }
}
