// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.fintech.application.service;

import com.fintech.domain.model.Product;
import com.fintech.domain.model.ProductRequest;
import com.fintech.domain.port.ProductRepositoryPort;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepositoryPort productRepository;
    private final Validator validator;

    public ProductService(ProductRepositoryPort productRepository, Validator validator) {
        this.productRepository = productRepository;
        this.validator = validator;
    }

    public Product createProduct(ProductRequest request) {
      throw new UnsupportedOperationException("TODO(reto): createProduct");
    }

    public Product getProduct(String id) {
      throw new UnsupportedOperationException("TODO(reto): getProduct");
    }

    public Product updateProduct(String id, ProductRequest request) {
      throw new UnsupportedOperationException("TODO(reto): updateProduct");
    }

    public void deleteProduct(String id) {
      throw new UnsupportedOperationException("TODO(reto): deleteProduct");
    }

    private void validateRequest(ProductRequest request) {
      throw new UnsupportedOperationException("TODO(reto): validateRequest");
    }

    public static class ProductNotFoundException extends RuntimeException {
        public ProductNotFoundException(String message) {
            super(message);
        }
    }

    public static class ProductAlreadyExistsException extends RuntimeException {
        public ProductAlreadyExistsException(String message) {
            super(message);
        }
    }

    public static class InvalidInputException extends RuntimeException {
        public InvalidInputException(String message) {
            super(message);
        }
    }
}