# Bookstore API 📚

A RESTful API built with **Java, Spring Boot, Spring Data JPA, and MySQL** to manage books and authors.

## Features
- MVC Architecture with Controller, Service, Repository, Model layers
- CRUD APIs for Authors and Books
- One-to-Many relationship between Author and Books
- Tested with Postman (collection included)

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA + Hibernate
- MySQL
- Maven

## API Endpoints
### Authors
- POST `/api/authors`
- GET `/api/authors`
- GET `/api/authors/{id}`
- PUT `/api/authors/{id}`
- DELETE `/api/authors/{id}`

### Books
- POST `/api/books`
- GET `/api/books`
- GET `/api/books/{id}`
- PUT `/api/books/{id}`
- DELETE `/api/books/{id}`

## How to Run
1. Clone this repo
   ```bash
   git clone https://github.com/<your-username>/bookstore-api.git
