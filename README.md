# Address Book App - PP04

Spring Boot REST Application for Address Book Management.

## Sections Covered
- Section 1: Address Book App Setup (UC1 - Project Setup, UC2 - REST Controller)
- Section 2: DTO and Model in Service Layer (UC1 - DTO/Model, UC2 - Service Layer, UC3 - In-Memory Storage)

## Tech Stack
- Java 21
- Spring Boot 3.2.5
- Maven
- MySQL

## Database
- DB Name: addressbook_service
- Username: root
- Password: bridgelabz

## Run
```
mvn spring-boot:run
```

## CURL Commands
### GET all contacts
curl localhost:8080/addressbook/ -w "\n"

### GET by ID
curl localhost:8080/addressbook/get/1 -w "\n"

### POST create
curl -X POST -H "Content-Type: application/json" -d '{"name":"Alice","phoneNumber":"9876543210","address":"123 Main St"}' http://localhost:8080/addressbook/create -w "\n"

### PUT update
curl -X PUT -H "Content-Type: application/json" -d '{"name":"Alice Updated","phoneNumber":"9123456789","address":"456 New St"}' http://localhost:8080/addressbook/update/1 -w "\n"

### DELETE
curl -X DELETE localhost:8080/addressbook/delete/1 -w "\n"
