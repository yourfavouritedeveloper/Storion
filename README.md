# Storion - File Storage Microservice

A microservice-based file storage system built with Spring Boot, featuring API key authentication, MinIO object storage, and a Spring Cloud Gateway.

## Architecture

```
Client → API Gateway (8765) → File Service (8081)
                             → API Key Service (8082)
                             
Eureka Server Registry (8761)
MinIO Object Storage (9000)
```

### Services
- **api-gateway** — Entry point, Basic Auth, routes requests to services
- **file-service** — File upload/download via MinIO
- **api-key-service** — API key generation and validation
- **server-registry** — Eureka service discovery

---

## Getting Started

### Prerequisites
- Docker & Docker Compose

### Run

```bash
git clone https://github.com/yourfavouritedeveloper/Storion.git
cd Storion
docker-compose up -d
```



## API Reference

### API Key Service

#### Create API Key
Generates a new API key. No API key required for this endpoint.

```
POST http://localhost:8765/api-key-service/api/v1/keys/create
```

**Headers:**
```
Authorization: Basic storion-username:storion-password
```

**Response:**
```json
{
  "apiKey": "quKT1jBwRK6WR_FoIVPRQ-Ie3Po60ms94IrFRWPF4ng"
}
```

> Save this key — it is only shown once and is stored hashed.

---

#### Validate API Key
Checks whether a given API key is valid. Used internally by other services.

```
GET http://localhost:8765/api-key-service/api/v1/keys/validate
```

**Headers:**
```
Authorization: Basic storion-username:storion-password
X-API-KEY: your-api-key
```

**Response:**
```
200 OK           → key is valid
401 Unauthorized → key is invalid or missing
```
---

### File Service

All file service endpoints require both Basic Auth and a valid `X-API-KEY` header.

#### Upload File

```
POST http://localhost:8765/file-service/api/v1/files/upload
```

**Headers:**
```
Authorization: Basic storion-username:storion-password
X-API-KEY: your-api-key
Content-Type: multipart/form-data
```

**Body:**
```
file: <your file>
fileName: my-document
```

**Response:**
```json
{
  "id": "e88973aa-d289-46ca-adff-eed8b9496cd2",
  "fileName": "my-document",
  "url": "http://localhost:9000/files/...?X-Amz-...",
  "size": 38322
}
```

#### Get File
Access the file using the presigned URL returned from the upload response directly in your browser or via GET request. The URL expires after **1 hour**.

```
GET {url from upload response}
```

---



## Tech Stack

- Java 21
- Spring Boot 4.0
- Spring Cloud Gateway (MVC)
- Spring Security
- Spring Cloud Netflix Eureka
- OpenFeign
- PostgreSQL
- Liquibase
- MinIO
- Docker & Docker Compose
