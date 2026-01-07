# Spring Boot Multiple Cache Managers Example

This project demonstrates how to use multiple cache managers in a Spring Boot application. It showcases the integration of both local caching (Caffeine) and a remote distributed caching (Infinispan/Red Hat Data Grid) within the same application.

## Overview

The application provides a simple REST API for managing employee data, with different endpoints using different caching strategies:
- Retrieving an employee by ID uses Infinispan (distributed cache)
- Searching employees by name uses Caffeine (local cache)

This approach allows you to leverage the benefits of both caching technologies:
- **Caffeine**: High-performance, in-memory local cache
- **Infinispan**: Distributed cache for clustered environments

## Technologies Used

- Java 21
- Spring Boot 3.5.9
- Spring Data JPA
- MySQL Database
- Caffeine Cache
- Infinispan/Red Hat Data Grid
- Lombok
- Maven

## Prerequisites

- JDK 21
- Maven
- MySQL Database
- Infinispan Server (for distributed caching)

## Setup and Configuration

### Database Setup

1. Create a MySQL database named `test_db`
2. Update the database connection details in `application.properties` if needed:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/test_db
   spring.datasource.username=root
   spring.datasource.password=password
   ```

### Infinispan Setup

1. Download and install Infinispan Server
2. Start the Infinispan Server
3. Update the Infinispan connection details in `application.properties` if needed:
   ```properties
   jdg.servers=localhost:11222
   jdg.userName=admin2
   jdg.password=password
   ```

### Caffeine Configuration

The Caffeine cache is configured with the following properties in `application.properties`:
```properties
caffeine.spec=maximumSize=500,expireAfterAccess=10m
```

This configuration:
- Sets a maximum cache size of 500 entries
- Sets entries to expire after 10 minutes of inactivity

## Building and Running

### Build the Application

```bash
mvn clean package
```

### Run the Application

```bash
java -jar target/spring-boot-multiple-cacheable-1.0-SNAPSHOT.jar
```

Or using Maven:

```bash
mvn spring-boot:run
```

The application will start on port 8080 by default.

## API Endpoints

### Root Endpoint

```
GET /
```
Returns a simple JSON response: `{"hello": "world"}`

### Employee Endpoints

#### Get Employee by ID

```
GET /employee/{id}
```
Retrieves an employee by ID. This endpoint uses the Infinispan cache manager.

#### Search Employees by Name

```
GET /employee/find-by-firstname-and-lastname/{firstname}/{lastname}
```
Searches for employees by firstname and lastname patterns. This endpoint uses the Caffeine cache manager.

## Caching Implementation

The project demonstrates how to configure and use multiple cache managers in Spring Boot:

1. **Cache Configuration**:
   - `CaffeineConfiguration.java`: Configures the local Caffeine cache
   - `InfinispanConfiguration.java`: Configures the distributed Infinispan cache

2. **Cache Usage**:
   - The `@Cacheable` annotation is used with the `cacheManager` attribute to specify which cache manager to use
   - Example from `EmployeeService.java`:
     ```java
     @Cacheable(value = "query-cache",
             key = "#id",
             cacheManager = "infinispanCacheManager")
     public Employee getEmployee(Long id) {
         // Method implementation
     }
     
     @Cacheable(value = "employee-cache",
             key = "#root.methodName + '-' + #firstname + '-' +  #lastname",
             cacheManager = "caffeineCacheManager")
     public List<Employee> findEmployeesByFirstnameAndLastname(String firstname, String lastname) {
         // Method implementation
     }
     ```

## Infinispan Cache Configuration
```yaml
query-cache: 
  replicatedCache: 
    mode: "SYNC"
    statistics: "true"
    encoding: 
      mediaType: "application/x-jboss-marshalling"
```

## Author

Muhammad Edwin