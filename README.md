# Музикална колекция

Уеб приложение със Spring Boot и Spring MVC за управление на песни (вариант №7). Данните се пазят в H2, а всички операции с базата се изпълняват с `JdbcTemplate` и параметризирани SQL заявки.

## Стартиране

Необходима е Java 17 или по-нова. В IntelliJ избери JDK за Maven Runner, след което стартирай:

```powershell
.\mvnw.cmd spring-boot:run
```

Отвори [http://localhost:8080/songs](http://localhost:8080/songs). Приложението не изисква вход. H2 конзолата е на [http://localhost:8080/h2-console](http://localhost:8080/h2-console), JDBC URL `jdbc:h2:mem:songsdb`, потребител `sa`, празна парола.

## Функционалност

- MVC страници на български за списък, търсене, добавяне, редактиране и изтриване на песни.
- JSON REST API: `/api/songs` (GET, POST), `/api/songs/{id}` (GET, PUT, DELETE).
- Начални данни от `data.sql`; структурата е в `schema.sql`.
- `CommandLineRunner` демонстрира CRUD операциите в конзолата.
