package com.fintech.domain.port;

import com.fintech.domain.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ProductRepositoryPort {
    Product save(Product product);
    Optional<Product> findById(String id);
    Page<Product> findAll(Pageable pageable);
    Optional<Product> findByName(String name);
    void deleteById(String id);
    Product update(Product product);
}