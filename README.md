# terminal-manager

Simple Spring Boot app exposing `/household/terminals` endpoint.

Run:

```bash
mvn spring-boot:run
# then open http://localhost:8080/household/terminals
```

Fetch a single terminal by id:

```bash
# GET http://localhost:8080/household/terminals/{id}
```

MongoDB configuration:

The app reads `spring.data.mongodb.uri` from `MONGODB_URI` env var or uses `mongodb://localhost:27017/terminaldb` by default.

