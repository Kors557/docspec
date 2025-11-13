# DocSpec

Простое CRUD-приложение со связкой **Master-Detail**:
- **Document** - номер, дата, сумма (пересчитывается), примечание
- **Specification** - наименование, сумма, принадлежит документу
- Проверка уникальности:
  - `documents.number` - уникален
  - `specifications (document_id, name)` - уникальны в пределах документа
- При нарушении уникальности создаётся запись в **error_log** (в новой транзакции)

---

## Стек технологий

- Java 17
- Spring Boot 3.5.x
- Spring Data JPA
- Flyway (PostgreSQL)
- Swagger / OpenAPI
- H2 / PostgreSQL
- Docker + Docker Compose

---

#  Запуск приложения

## Вариант 1 - H2 (in-memory)

```bash
./mvnw clean package
./mvnw spring-boot:run "-Dspring-boot.run.profiles=h2"
```

После запуска:

- Swagger: http://localhost:8080/swagger-ui.html

---

## Вариант 2 - PostgreSQL + приложение (Docker Compose)

```bash
docker compose up --build
```

После запуска:

- Swagger: http://localhost:8080/swagger-ui.html

Остановка:

```bash
docker compose down
```

Очистка данных:

```bash
docker compose down -v
```

---

# Переменные окружения (`.env`)

```env
PG_DB=docspec
PG_USER=docspec
PG_PASSWORD=docspec
PG_PORT=5432
APP_PORT=8080
```


# Требования

- JDK 17
- Maven
- Docker + Docker Compose

---

Swagger UI: http://localhost:8080/swagger-ui.html
