# Microservicio: ms-cuentas-movimientos

## Descripción
Microservicio responsable de la gestión de cuentas y movimientos utilizando arquitectura por capas con Spring Boot 3 y Java 21.

## Estructura de Carpetas

```
ms-cuentas-movimientos/
├── src/main/java/com/example/cuentasmovimientos/
│   ├── controller/           # Controladores REST
│   ├── service/              # Lógica de negocio
│   ├── repository/           # Acceso a datos (JPA)
│   ├── entity/               # Entidades JPA
│   ├── dto/                  # Data Transfer Objects
│   ├── mapper/               # Mapeos DTO <-> Entity (MapStruct)
│   ├── exception/            # Excepciones personalizadas y manejador global
│   ├── config/               # Configuraciones (BD, RabbitMQ, OpenAPI)
│   ├── messaging/            # Productores y consumidores RabbitMQ
│   └── CuentasMovimientosApplication.java  # Clase principal
├── src/main/resources/
│   ├── application.yml       # Configuración por defecto
│   └── application-dev.yml   # Configuración para desarrollo
└── pom.xml                   # Dependencias Maven
```

## Arquitectura por Capas

### 1. Controller (Presentación)
- Recibe solicitudes HTTP
- Valida entrada con `@Valid`
- Retorna respuestas API limpias
- Documentación en Swagger/OpenAPI

### 2. Service (Lógica de Negocio)
- Implementa reglas de negocio
- Orchestración de operaciones
- Manejo de transacciones

### 3. Repository (Acceso a Datos)
- Interfaces JPA para operaciones CRUD
- Extiende `BaseRepository`
- Queries personalizadas si es necesario

### 4. Entity (Modelo de Datos)
- Entidades JPA mapeadas a BD
- Hereda de `BaseEntity` para auditoría
- Validaciones con `@Valid`

### 5. DTO (Transferencia de Datos)
- Separadas de entidades
- Hereda de `BaseDTO`
- Solo campos necesarios para API

### 6. Mapper (Transformación)
- Usa MapStruct para mapeos
- Convierte Entity ↔ DTO automáticamente
- Implementa `BaseMapper<E, D>`

### 7. Exception (Gestión de Errores)
- `GlobalExceptionHandler` centralizado
- `ResourceNotFoundException` para 404
- `BusinessException` para errores de negocio
- Respuestas de error estructuradas

### 8. Config (Configuración)
- `DatabaseConfig`: Configuración JPA y Auditoría
- `RabbitMQConfig`: Colas, exchanges y bindings
- `OpenApiConfig`: Documentación Swagger
- `AuditingConfig`: Auditoría automática

### 9. Messaging (Comunicación Asíncrona)
- `RabbitMQProducer`: Envía mensajes
- `RabbitMQConsumer`: Consume mensajes

## Tecnologías

- **Spring Boot 3.3.0**
- **Java 21**
- **PostgreSQL** (Base de datos)
- **RabbitMQ** (Mensajería asíncrona)
- **Lombok** (Reducir código boilerplate)
- **MapStruct** (Mapeo de objetos)
- **Spring Data JPA** (Persistencia)
- **Bean Validation** (Validaciones)
- **SpringDoc OpenAPI** (Documentación)

## Configuración

### Variables de Entorno

```bash
DB_USERNAME=postgres
DB_PASSWORD=password
RABBITMQ_HOST=localhost
RABBITMQ_PORT=5672
RABBITMQ_USERNAME=guest
RABBITMQ_PASSWORD=guest
RABBITMQ_VHOST=/
```

### PostgreSQL
- Base de datos: `cuentas_movimientos_db`
- Puerto: `5432`
- Usuario: `postgres`
- Contraseña: `password`

### RabbitMQ
- Host: `localhost`
- Puerto: `5672`
- Usuario: `guest`
- Contraseña: `guest`

## Colas RabbitMQ

| Cola | Exchange | Routing Key |
|------|----------|-------------|
| cuentas-queue | cuentas-exchange | cuenta.* |
| movimientos-queue | movimientos-exchange | movimiento.* |
| transacciones-queue | transacciones-exchange | transaccion.* |

## Construcción y Ejecución

### Compilar
```bash
mvn clean install
```

### Ejecutar
```bash
mvn spring-boot:run

# Con perfil dev
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
```

## Endpoints Base

- **API**: `http://localhost:8081/api`
- **Swagger UI**: `http://localhost:8081/api/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8081/api/v3/api-docs`

## Validaciones Bean Validation

Los DTOs y Entidades usan anotaciones de validación:
- `@NotNull` - Campo obligatorio
- `@NotBlank` - String no vacío
- `@Size` - Tamaño de colecciones/strings
- `@Email` - Formato de email
- `@Min/@Max` - Rangos numéricos
- `@Pattern` - Expresiones regulares

## Manejo de Excepciones

Todas las excepciones retornan respuestas JSON estructuradas:

```json
{
  "timestamp": "2024-05-09T10:30:00",
  "status": 404,
  "error": "NOT_FOUND",
  "message": "Recurso no encontrado",
  "path": "/api/cuentas/999",
  "validationErrors": null
}
```

## DTOs Limpios

Las respuestas API retornan:

```json
{
  "success": true,
  "message": "Operación exitosa",
  "data": { /* datos */ },
  "timestamp": "2024-05-09T10:30:00"
}
```

## Próximos Pasos

1. Crear entidades específicas extendiendo `BaseEntity`
2. Crear DTOs específicos extendiendo `BaseDTO`
3. Crear mappers implementando `BaseMapper<E, D>`
4. Crear repositories extendiendo `BaseRepository<E>`
5. Crear servicios con lógica de negocio
6. Crear controladores con endpoints REST

---

**Mantenedor**: Equipo Backend  
**Fecha Creación**: Mayo 2024  
**Versión**: 1.0
