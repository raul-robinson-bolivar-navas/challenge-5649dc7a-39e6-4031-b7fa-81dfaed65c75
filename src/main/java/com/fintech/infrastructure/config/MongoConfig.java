package com.fintech.infrastructure.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.fintech.domain.model.Product;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class MongoConfig {

    private final MongoClientFactory mongoClientFactory;
    private final ConsistencyConfigurator consistencyConfigurator;

    public MongoConfig(MongoClientFactory mongoClientFactory,
                       ConsistencyConfigurator consistencyConfigurator) {
        this.mongoClientFactory = mongoClientFactory;
        this.consistencyConfigurator = consistencyConfigurator;
    }

    @Bean
    public MongoClient mongoClient() {
        String connectionString = System.getenv("MONGO_CONNECTION_STRING");
        String databaseName = System.getenv("MONGO_DATABASE_NAME");

        if (connectionString == null || connectionString.isBlank()) {
            connectionString = "mongodb://localhost:27017";
        }
        if (databaseName == null || databaseName.isBlank()) {
            databaseName = "productdb";
        }

        return mongoClientFactory.createClient(connectionString, databaseName);
    }

    @Bean
    public MongoDatabase mongoDatabase(MongoClient mongoClient) {
        String databaseName = System.getenv("MONGO_DATABASE_NAME");
        if (databaseName == null || databaseName.isBlank()) {
            databaseName = "productdb";
        }
        return mongoClient.getDatabase(databaseName);
    }

    @Bean
    public MongoTemplate mongoTemplate(MongoClient mongoClient) {
        return new MongoTemplate(mongoClient, System.getenv().getOrDefault("MONGO_DATABASE_NAME", "productdb"));
    }

    @Bean
    public MongoCollection<Product> productCollection(MongoDatabase mongoDatabase) {
        return mongoDatabase.getCollection("products", Product.class);
    }
}