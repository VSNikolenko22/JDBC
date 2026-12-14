# Книжен каталог

Уеб приложение със Spring Boot и Spring MVC за управление на книги. Данните се пазят в H2, а всички операции с базата се изпълняват с `JdbcTemplate` и параметризирани SQL заявки.

## Стартиране

Необходима е Java 17 или по-нова. В IntelliJ избери JDK за Maven Runner, след което стартирай:

```powershell
.\mvnw.cmd spring-boot:run
```

Отвори [http://localhost:8080/books](http://localhost:8080/books). Приложението не изисква вход. H2 конзолата е на [http://localhost:8080/h2-console](http://localhost:8080/h2-console), JDBC URL `jdbc:h2:mem:booksdb`, потребител `sa`, празна парола.

## Функционалност

- MVC страници на български за списък, търсене, добавяне, редактиране и изтриване на книги.
- JSON REST API: `/api/books` (GET, POST), `/api/books/{id}` (GET, PUT, DELETE).
- Начални данни от `data.sql`; структурата е в `schema.sql`.
- `CommandLineRunner` демонстрира CRUD операциите в конзолата.
