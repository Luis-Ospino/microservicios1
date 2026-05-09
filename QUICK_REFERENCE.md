# 🚀 Referencia Rápida

## Estructura Generada - En 30 Segundos

✅ **2 Microservicios** con arquitectura profesional por capas  
✅ **9 Packages** en cada servicio (controller, service, entity, etc.)  
✅ **Clases Base** reutilizables (Entity, DTO, Mapper, Repository)  
✅ **Configuración Completa** (PostgreSQL, RabbitMQ, Swagger)  
✅ **Manejo de Errores** Global centralizado  
✅ **Validaciones** Bean Validation integradas  
✅ **Documentación** Swagger/OpenAPI automática  

---

## 🎯 Para Empezar

```bash
# 1. Levantar servicios
docker-compose up -d

# 2. Compilar
mvn clean install -DskipTests

# 3. Ejecutar
mvn spring-boot:run  # En cada carpeta

# 4. Ver Swagger
open http://localhost:8080/api/swagger-ui.html
open http://localhost:8081/api/swagger-ui.html
```

---

## 📦 Qué Está Incluido

| Componente | Estado | Puerto |
|-----------|--------|--------|
| PostgreSQL (Clientes) | ✅ Docker | 5432 |
| PostgreSQL (Cuentas) | ✅ Docker | 5433 |
| RabbitMQ | ✅ Docker | 5672 |
| ms-clientes-personas | ✅ Listo | 8080 |
| ms-cuentas-movimientos | ✅ Listo | 8081 |
| Swagger UI | ✅ Integrado | /swagger-ui.html |

---

## 🏗️ Arquitectura

```
Controller (REST)
    ↓
Service (Lógica)
    ├→ Repository (BD)
    └→ RabbitMQ (Eventos)
```

---

## 📝 Cómo Implementar Nueva Entidad

1. **Crear Entity** extendiendo `BaseEntity`
2. **Crear DTO** extendiendo `BaseDTO`
3. **Crear Mapper** implementando `BaseMapper<E, D>`
4. **Crear Repository** extendiendo `BaseRepository<E>`
5. **Crear Service** con `@Service` y `@Transactional`
6. **Crear Controller** con `@RestController` y `@RequestMapping`

📖 Ver `DESIGN_PATTERNS.md` para ejemplos completos

---

## 🔗 URLs Importantes

```
Swagger UI:        http://localhost:8080/api/swagger-ui.html
RabbitMQ:          http://localhost:15672 (guest/guest)
API Base:          http://localhost:8080/api
```

---

## 🛠️ Stack

- Java 21
- Spring Boot 3.3
- PostgreSQL 15
- RabbitMQ 3.12
- Lombok, MapStruct, Bean Validation

---

## 📚 Documentación

- `QUICKSTART.md` - Guía inicio rápido
- `DESIGN_PATTERNS.md` - Patrones de implementación
- `README.md` - En cada microservicio

---

**¡Listo para comenzar! 🎉**
