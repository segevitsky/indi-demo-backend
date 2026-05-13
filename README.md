# Indi Demo Backend

Spring Boot REST API with a hardcoded in-memory user store.

## Run

```
mvn spring-boot:run
```

The server listens on `http://localhost:8080`.

## Endpoints

Base path: `/api/users`

| Method | Path         | Description           |
| ------ | ------------ | --------------------- |
| GET    | `/`          | List all users        |
| GET    | `/{id}`      | Get user by id        |
| POST   | `/`          | Create user           |
| PUT    | `/{id}`      | Update user           |
| DELETE | `/{id}`      | Delete user           |

## User Schema

| Field         | Type   |
| ------------- | ------ |
| `id`          | string |
| `name`        | string |
| `email`       | string |
| `phoneNumber` | string |
