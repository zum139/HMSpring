# Library Service (Spring Boot + PostgreSQL)

REST API сервис для управления читателями и книгами (связь One-to-Many).

## Стек технологий
- Java 23, Spring Boot 3.4 (Web, Data JPA)
- PostgreSQL 16 (Docker Compose)
- JUnit 5, Mockito, MockMvc

## Основные эндпоинты
- `POST /api/readers` — создать читателя (`{"name": "Ivan", "age": 25}`)
- `GET /api/readers` — получить всех читателей со списком их книг
- `POST /api/books` — добавить книгу читателю (`{"nameBook": "Clean Code", "readerName": "Ivan"}`)
- `GET /api/books/search?title=Clean` — поиск книг по названию
