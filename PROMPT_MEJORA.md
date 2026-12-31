# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/infrastructure/adapter/ProductRepository.java` — La pieza p2 (fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/application/service/ProductService.java` — La pieza p3 (fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/config/ConsistencyConfigurator.java` — La pieza p4 (fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Senior L2

### Brecha de conocimiento
Realiza operaciones básicas en bases de datos NoSQL, como crear, obtener, actualizar y eliminar (CRUD). Aplica las características principales de las bases de datos NoSQL, e identifica el Teorema CAP (Consistencia, Disponibilidad y Tolerancia al Particionado) y el modelo BASE (Básicamente Disponible, Estado Suave, Eventualmente Consistente).

### Datos adicionales
Senior Backend Developer con experiencia en Mongo, Cassandra, Redis. Necesita profundizar en CAP y BASE para sistemas distribuidos.

### Reto
- Tema: Domina las Operaciones CRUD y los Principios de CAP y BASE
- Seniority: senior-l2
- Tipo: practical
- Título: Implementación de Operaciones CRUD en Base de Datos NoSQL
- Tiempo estimado: 10 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 2: Implementación de Operaciones CRUD — objetivo: Implementar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) en MongoDB. — entregable (NO resolver): Código fuente que implementa las operaciones CRUD en MongoDB, junto con documentación que describa las operaciones y cómo manejar errores.
- Fase 3: Aplicación de los Principios CAP y BASE — objetivo: Aplicar y explicar los principios del Teorema CAP y el modelo BASE en el contexto de sistemas distribuidos. — entregable (NO resolver): Documentación técnica que describe cómo se aplican los principios CAP y BASE en la implementación, incluyendo ejemplos de configuración de consistencia fuerte y eventual en MongoDB.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: src/main/java/Application.java ===
package com.fintech;

import com.mongodb.ReadConcern;
import com.mongodb.WriteConcern;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.convert.MappingMongoConverter;

@SpringBootApplication
@ComponentScan(basePackages = {
    "com.fintech",
    "com.fintech.com.fintech.domain",
    "com.fintech.com.fintech.application",
    "com.fintech.com.fintech.infrastructure"
})
public class Application {

    // eventualConsistency: MongoDB supports eventual consistency by default
    // This can be configured via writeConcern and readConcern
    
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public MongoTemplate mongoTemplate(MongoDatabaseFactory mongoDbFactory, MappingMongoConverter converter) {
        MongoTemplate template = new MongoTemplate(mongoDbFactory, converter);
        
        // Configure writeConcern for write operations
        template.setWriteConcern(WriteConcern.ACKNOWLEDGED);
        
        // Configure readConcern for read operations
        template.setReadConcern(ReadConcern.MAJORITY);
        
        return template;
    }
}

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-configuration-processor</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-mongodb</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
        <dependency>
            <groupId>org.mongodb</groupId>
            <artifactId>mongodb-driver-core</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/com.fintech.domain/model/Product.java ===
package com.fintech.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "products")
@Data
@AllArgsConstructor
public class Product {
    @Id
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;
    private String category;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer version;

    public Product() {
    }
}

// === ARCHIVO: src/main/java/com.fintech.domain/model/ProductRequest.java ===
package com.fintech.domain.model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {
    @NotBlank(message = "Name is mandatory")
    @Size(min = 3, max = 100, message = "Name must be between 3 and 100 characters")
    private String name;

    @NotBlank(message = "Description is mandatory")
    @Size(min = 10, max = 500, message = "Description must be between 10 and 500 characters")
    private String description;

    @NotNull(message = "Price is mandatory")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private BigDecimal price;

    @NotNull(message = "Stock is mandatory")
    @Min(value = 0, message = "Stock must be greater than or equal to 0")
    private Integer stock;

    @NotBlank(message = "Category is mandatory")
    @Size(min = 3, max = 50, message = "Category must be between 3 and 50 characters")
    private String category;
}

// === ARCHIVO: src/main/java/com.fintech.domain/port/ProductRepositoryPort.java ===
package com.fintech.domain.port;

import com.fintech.domain.model.Product;
import org.springframework.data.com.fintech.domain.Page;
import org.springframework.data.com.fintech.domain.Pageable;

import java.util.Optional;

public interface ProductRepositoryPort {
    Product save(Product product);
    Optional<Product> findById(String id);
    Page<Product> findAll(Pageable pageable);
    Optional<Product> findByName(String name);
    void deleteById(String id);
    Product update(Product product);
}

// === ARCHIVO: src/main/java/com.fintech.infrastructure/config/MongoClientFactory.java ===
package com.fintech.infrastructure.config;

import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoIterable;
import lombok.extern.slf4j.Slf4j;
import org.bson.Document;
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

// === ARCHIVO: src/main/java/com.fintech.infrastructure/adapter/ProductRepository.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.fintech.infrastructure.adapter;

import com.mongodb.MongoException;
import com.mongodb.WriteConcern;
import com.mongodb.ReadConcern;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import com.fintech.domain.model.Product;
import com.fintech.domain.port.ProductRepositoryPort;
import com.fintech.infrastructure.config.ConsistencyConfigurator;
import org.bson.Document;
import org.bson.types.ObjectId;
import org.springframework.data.com.fintech.domain.Page;
import org.springframework.data.com.fintech.domain.PageImpl;
import org.springframework.data.com.fintech.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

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

// === ARCHIVO: src/main/java/com.fintech.application/service/ProductService.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.fintech.application.service;

import com.fintech.domain.model.Product;
import com.fintech.domain.model.ProductRequest;
import com.fintech.domain.port.ProductRepositoryPort;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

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

// === ARCHIVO: src/main/java/com.fintech.infrastructure/config/ConsistencyConfigurator.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.fintech.infrastructure.config;

import com.mongodb.ReadConcern;
import com.mongodb.WriteConcern;
import org.springframework.stereotype.Component;

@Component
public class ConsistencyConfigurator {

    public WriteConcern getStrongWriteConcern() {
        return WriteConcern.MAJORITY;
    }

    public ReadConcern getStrongReadConcern() {
        return ReadConcern.MAJORITY;
    }

    public WriteConcern getEventualWriteConcern() {
      throw new UnsupportedOperationException("TODO(reto): getEventualWriteConcern");
    }

    public ReadConcern getEventualReadConcern() {
        return ReadConcern.LOCAL;
    }
}

// === ARCHIVO: src/main/java/com.fintech.infrastructure/config/MongoConfig.java ===
package com.fintech.infrastructure.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;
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
}

// === ARCHIVO: src/main/java/com.fintech.infrastructure/adapter/ProductController.java ===
package com.fintech.infrastructure.adapter;

import com.fintech.application.service.ProductService;
import com.fintech.domain.model.Product;
import com.fintech.domain.model.ProductRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductRequest request) {
        Product created = productService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable String id) {
        Product product = productService.getProduct(id);
        return ResponseEntity.ok(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable String id,
                                                  @Valid @RequestBody ProductRequest request) {
        Product updated = productService.updateProduct(id, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}

// === ARCHIVO: src/main/resources/com.fintech.application.yml ===
spring:
  com.fintech.application:
    name: reto
  data:
    mongodb:
      uri: ${MONGO_URI:mongodb://localhost:27017/reto}
      database: ${MONGO_DATABASE:reto}
      auto-index-creation: true
      uuid-representation: standard
  validation:
    enabled: true
    fail-fast: true
    groups:
      enabled: false

server:
  port: ${SERVER_PORT:8080}
  shutdown: graceful

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
      base-path: /actuator
  endpoint:
    health:
      show-details: when_authorized
      probes:
        enabled: true
  health:
    mongo:
      enabled: true
    defaults:
      enabled: true

logging:
  level:
    root: INFO
    com.example: DEBUG
    org.springframework.data.mongodb: DEBUG
    org.mongodb.driver: DEBUG

retry:
  max-attempts: 3
  initial-interval: 1000
  multiplier: 2.0
  max-interval: 10000
```
