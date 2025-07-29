# customer-service

Microservicio base en Java con Spring Boot.

## Estructura
- **Controller:** Exposición de endpoints REST.
- **Service:** Lógica de negocio (vacía por ahora).
- **Repository:** Acceso a datos (vacío por ahora).

## Cómo ejecutar

1. Ve al directorio `customer-service`.
2. Ejecuta:

```sh
./mvnw spring-boot:run
```

O si tienes Maven instalado globalmente:

```sh
mvn spring-boot:run
```

## Notas
- El proyecto está listo para agregar lógica en las capas indicadas.
- Usa H2 como base de datos en memoria para pruebas.
