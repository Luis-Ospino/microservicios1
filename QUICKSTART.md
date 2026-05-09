# Guía de Inicio Rápido - Reto Técnico Backend

## 📋 Requisitos Previos

- Java 21+
- Maven 3.8+
- Docker y Docker Compose
- Git

## 🚀 Pasos de Inicio

### 1. Clonar o descargar el proyecto

```bash
cd Reto_Tecnico_Backend
```

### 2. Iniciar contenedores (PostgreSQL y RabbitMQ)

```bash
docker-compose up -d
```

Verifica que los contenedores estén corriendo:
```bash
docker-compose ps
```

### 3. Compilar ambos microservicios

```bash
# ms-clientes-personas
cd ms-clientes-personas
mvn clean install
cd ..

# ms-cuentas-movimientos
cd ms-cuentas-movimientos
mvn clean install
cd ..
```

### 4. Ejecutar los microservicios

En dos terminales diferentes:

**Terminal 1 - ms-clientes-personas:**
```bash
cd ms-clientes-personas
mvn spring-boot:run
```

**Terminal 2 - ms-cuentas-movimientos:**
```bash
cd ms-cuentas-movimientos
mvn spring-boot:run
```

## 🌐 Acceso a Servicios

Una vez iniciados los microservicios:

### ms-clientes-personas (Puerto 8080)
- **Base API**: http://localhost:8080/api
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api/v3/api-docs

### ms-cuentas-movimientos (Puerto 8081)
- **Base API**: http://localhost:8081/api
- **Swagger UI**: http://localhost:8081/api/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8081/api/v3/api-docs

### Servicios Externos
- **RabbitMQ Management**: http://localhost:15672
  - Usuario: `guest`
  - Contraseña: `guest`

- **PostgreSQL Clientes**: `localhost:5432`
  - Base de datos: `clientes_personas_db`
  - Usuario: `postgres`
  - Contraseña: `password`

- **PostgreSQL Cuentas**: `localhost:5433`
  - Base de datos: `cuentas_movimientos_db`
  - Usuario: `postgres`
  - Contraseña: `password`

## 📁 Estructura de Proyecto

```
Reto_Tecnico_Backend/
├── ms-clientes-personas/          # Microservicio 1
│   ├── src/main/java/
│   │   └── com/example/clientespersonas/
│   │       ├── controller/        # Controladores REST
│   │       ├── service/           # Lógica de negocio
│   │       ├── repository/        # Acceso a datos
│   │       ├── entity/            # Entidades JPA
│   │       ├── dto/               # DTOs
│   │       ├── mapper/            # MapStruct mappers
│   │       ├── exception/         # Manejo de excepciones
│   │       ├── config/            # Configuraciones
│   │       └── messaging/         # RabbitMQ productor/consumidor
│   ├── src/main/resources/
│   │   ├── application.yml        # Configuración por defecto
│   │   └── application-dev.yml    # Configuración desarrollo
│   ├── pom.xml
│   └── README.md
│
├── ms-cuentas-movimientos/        # Microservicio 2
│   ├── src/main/java/
│   │   └── com/example/cuentasmovimientos/
│   │       ├── controller/        # Controladores REST
│   │       ├── service/           # Lógica de negocio
│   │       ├── repository/        # Acceso a datos
│   │       ├── entity/            # Entidades JPA
│   │       ├── dto/               # DTOs
│   │       ├── mapper/            # MapStruct mappers
│   │       ├── exception/         # Manejo de excepciones
│   │       ├── config/            # Configuraciones
│   │       └── messaging/         # RabbitMQ productor/consumidor
│   ├── src/main/resources/
│   │   ├── application.yml        # Configuración por defecto
│   │   └── application-dev.yml    # Configuración desarrollo
│   ├── pom.xml
│   └── README.md
│
├── docker-compose.yml             # Configuración Docker
└── QUICKSTART.md                  # Este archivo
```

## 🧪 Validar que todo está funcionando

### 1. Verificar health de los microservicios

```bash
# ms-clientes-personas
curl http://localhost:8080/api/health

# ms-cuentas-movimientos
curl http://localhost:8081/api/health
```

### 2. Verificar RabbitMQ

Accede a http://localhost:15672 y verifica que los exchanges y queues estén creados:
- Exchanges: `clientes-exchange`, `personas-exchange`, `eventos-exchange` (ms-clientes)
- Exchanges: `cuentas-exchange`, `movimientos-exchange`, `transacciones-exchange` (ms-cuentas)

### 3. Verificar Base de Datos

```bash
# Con psql o herramienta SQL favorita
psql -h localhost -p 5432 -U postgres -d clientes_personas_db
psql -h localhost -p 5433 -U postgres -d cuentas_movimientos_db
```

## 🛠️ Comandos Útiles

### Maven
```bash
# Limpiar y compilar
mvn clean install

# Ejecutar con perfil dev
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"

# Ejecutar solo tests
mvn test

# Empaquetar JAR
mvn package
```

### Docker
```bash
# Levantar contenedores
docker-compose up -d

# Detener contenedores
docker-compose down

# Ver logs
docker-compose logs -f

# Reiniciar servicios
docker-compose restart
```

## 📝 Notas Importantes

### Configuración de Base de Datos

- **PostgreSQL para ms-clientes**: Puerto 5432
- **PostgreSQL para ms-cuentas**: Puerto 5433

Si necesitas cambiar la configuración, edita:
- `ms-clientes-personas/src/main/resources/application.yml`
- `ms-cuentas-movimientos/src/main/resources/application.yml`

### Validaciones

Los DTOs incluyen validaciones Bean Validation (JSR-380):
- `@NotNull` - Campo obligatorio
- `@NotBlank` - String no vacío
- `@Email` - Formato email
- `@Size` - Tamaño de colecciones/strings
- `@Pattern` - Expresiones regulares

### Respuestas API

Todas las respuestas siguen un formato estándar:

```json
{
  "success": true,
  "message": "Operación exitosa",
  "data": { },
  "timestamp": "2024-05-09T10:30:00"
}
```

En caso de error:

```json
{
  "timestamp": "2024-05-09T10:30:00",
  "status": 400,
  "error": "VALIDATION_ERROR",
  "message": "Error de validación en los datos enviados",
  "path": "/api/clientes",
  "validationErrors": {
    "email": "Email inválido"
  }
}
```

## 🆘 Solución de Problemas

### Puerto en uso
```bash
# Encontrar proceso usando puerto
lsof -i :8080
lsof -i :8081

# Matar proceso
kill -9 <PID>
```

### RabbitMQ no conecta
```bash
# Verificar que está corriendo
docker-compose logs rabbitmq

# Reiniciar
docker-compose restart rabbitmq
```

### Base de datos no conecta
```bash
# Verificar logs PostgreSQL
docker-compose logs postgres-clientes
docker-compose logs postgres-cuentas
```

## 📚 Tecnologías Utilizadas

| Componente | Versión |
|-----------|---------|
| Spring Boot | 3.3.0 |
| Java | 21 |
| PostgreSQL | 15 |
| RabbitMQ | 3.12 |
| Lombok | 1.18.x |
| MapStruct | 1.5.5 |
| SpringDoc OpenAPI | 2.3.0 |

## 📖 Documentación Adicional

- [Spring Boot 3.3 Documentation](https://spring.io/projects/spring-boot)
- [RabbitMQ Documentation](https://www.rabbitmq.com/documentation.html)
- [Spring Data JPA Documentation](https://spring.io/projects/spring-data-jpa)
- [MapStruct Documentation](https://mapstruct.org/)

## 📞 Contacto

Para preguntas o issues, contactar al equipo de backend.

---

**Última actualización**: Mayo 2024  
**Versión**: 1.0
