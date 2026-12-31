// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.fintech.infrastructure.adapter;

import com.mongodb.WriteConcern;
import com.mongodb.ReadConcern;
import com.mongodb.client.MongoCollection;
import com.fintech.domain.model.Product;
import com.fintech.domain.port.ProductRepositoryPort;
import com.fintech.infrastructure.config.ConsistencyConfigurator;
import org.bson.Document;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ProductRepository implements ProductRepositoryPort {

    private final MongoCollection<Product> collection;
    private final WriteConcern writeConcern;
    private final ReadConcern readConcern;

    public ProductRepository(MongoCollection<Product> collection,
                            ConsistencyConfigurator consistencyConfigurator) {
        this.collection = collection;
        this.writeConcern = consistencyConfigurator.getStrongWriteConcern();
        this.readConcern = consistencyConfigurator.getStrongReadConcern();
    }

    @Override
    public Product save(Product product) {
      throw new UnsupportedOperationException("TODO(reto): save");
    }

    @Override
    public Optional<Product> findById(String id) {
      throw new UnsupportedOperationException("TODO(reto): findById");
    }

    @Override
    public Page<Product> findAll(Pageable pageable) {
      throw new UnsupportedOperationException("TODO(reto): findAll");
    }

    @Override
    public Optional<Product> findByName(String name) {
      throw new UnsupportedOperationException("TODO(reto): findByName");
    }

    @Override
    public void deleteById(String id) {
      throw new UnsupportedOperationException("TODO(reto): deleteById");
    }

    @Override
    public Product update(Product product) {
      throw new UnsupportedOperationException("TODO(reto): update");
    }

    private Document toDocument(Product product) {
      throw new UnsupportedOperationException("TODO(reto): toDocument");
    }

    private Product fromDocument(Document doc) {
      throw new UnsupportedOperationException("TODO(reto): fromDocument");
    }

    public static class DuplicateKeyException extends RuntimeException {
        public DuplicateKeyException(String message) {
            super(message);
        }
    }

    public static class ProductNotFoundException extends RuntimeException {
        public ProductNotFoundException(String message) {
            super(message);
        }
    }

    public static class MongoOperationException extends RuntimeException {
        public MongoOperationException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}