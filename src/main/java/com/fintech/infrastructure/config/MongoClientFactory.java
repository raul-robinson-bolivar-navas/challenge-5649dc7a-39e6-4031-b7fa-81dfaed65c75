package com.fintech.infrastructure.config;

import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoIterable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class MongoClientFactory {

    public MongoClient createClient(String connectionString, String databaseName) {
        log.info("Creating MongoDB client for database: {}", databaseName);

        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(new com.mongodb.ConnectionString(connectionString))
                .build();

        MongoClient client = MongoClients.create(settings);
        validateConnection(client, databaseName);

        log.info("MongoDB client created successfully for database: {}", databaseName);
        return client;
    }

    private void validateConnection(MongoClient client, String databaseName) {
        MongoDatabase database = client.getDatabase(databaseName);
        MongoIterable<String> collections = database.listCollectionNames();
        
        StringBuilder collectionNames = new StringBuilder();
        boolean first = true;
        for (String name : collections) {
            if (!first) {
                collectionNames.append(", ");
            }
            collectionNames.append(name);
            first = false;
        }
        
        long count = 0;
        for (String ignored : collections) {
            count++;
        }
        
        log.info("Connection validated. Found {} collections in database '{}': {}", 
                count, databaseName, collectionNames);
    }

    public static class MongoConnectionException extends RuntimeException {
        public MongoConnectionException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}