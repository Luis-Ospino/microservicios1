# 📘 Guía de Patrones - Arquitectura Profesional

Esta guía muestra cómo implementar nuevos componentes siguiendo la estructura base creada.

## 1️⃣ Crear una Entidad JPA

Extiende `BaseEntity` que ya incluye auditoría automática:

```java
package com.example.clientespersonas.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "clientes")
public class Cliente extends BaseEntity {

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false, length = 100)
    private String nombre;

    @Email(message = "Email inválido")
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @NotBlank(message = "El teléfono es obligatorio")
    @Column(length = 20)
    private String telefono;

    @Column(length = 500)
    private String direccion;

    @Column(name = "tipo_cliente", length = 50)
    private String tipoCliente; // NATURAL, JURIDICA

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Persona> personas;
}
```

## 2️⃣ Crear un DTO

Extiende `BaseDTO` y usa validaciones:

```java
package com.example.clientespersonas.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClienteDTO extends BaseDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Email inválido")
    private String email;

    @NotBlank(message = "El teléfono es obligatorio")
    @Size(min = 7, max = 20, message = "El teléfono debe tener entre 7 y 20 caracteres")
    private String telefono;

    @Size(max = 500, message = "La dirección no puede exceder 500 caracteres")
    private String direccion;

    @NotBlank(message = "El tipo de cliente es obligatorio")
    private String tipoCliente;
}
```

## 3️⃣ Crear un Mapper con MapStruct

Extiende `BaseMapper<E, D>`:

```java
package com.example.clientespersonas.mapper;

import com.example.clientespersonas.dto.ClienteDTO;
import com.example.clientespersonas.entity.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.Mapping;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ClienteMapper extends BaseMapper<Cliente, ClienteDTO> {

    @Override
    @Mapping(source = "id", target = "id")
    ClienteDTO toDTO(Cliente entity);

    @Override
    @Mapping(source = "id", target = "id")
    Cliente toEntity(ClienteDTO dto);
}
```

## 4️⃣ Crear un Repository

Extiende `BaseRepository<E>`:

```java
package com.example.clientespersonas.repository;

import com.example.clientespersonas.entity.Cliente;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends BaseRepository<Cliente> {

    // Métodos heredados de BaseRepository:
    // - findAll()
    // - findById(Long id)
    // - save(Cliente entity)
    // - delete(Cliente entity)
    // - findByActiveTrue()
    // - findByIdAndActiveTrue(Long id)

    // Métodos personalizados
    Optional<Cliente> findByEmailAndActiveTrue(String email);

    List<Cliente> findByTipoClienteAndActiveTrue(String tipoCliente);

    @Query("SELECT c FROM Cliente c WHERE c.nombre LIKE %:nombre% AND c.active = true")
    List<Cliente> buscarPorNombre(@Param("nombre") String nombre);
}
```

## 5️⃣ Crear un Servicio

Implementa la lógica de negocio:

```java
package com.example.clientespersonas.service;

import com.example.clientespersonas.dto.ClienteDTO;
import com.example.clientespersonas.entity.Cliente;
import com.example.clientespersonas.exception.BusinessException;
import com.example.clientespersonas.exception.ResourceNotFoundException;
import com.example.clientespersonas.mapper.ClienteMapper;
import com.example.clientespersonas.repository.ClienteRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public ClienteService(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }

    // Crear
    public ClienteDTO crearCliente(ClienteDTO dto) {
        log.info("Creando cliente: {}", dto.getNombre());
        
        // Validación de negocio
        clienteRepository.findByEmailAndActiveTrue(dto.getEmail())
                .ifPresent(c -> {
                    throw new BusinessException("El email ya existe");
                });

        Cliente cliente = clienteMapper.toEntity(dto);
        Cliente saved = clienteRepository.save(cliente);
        
        log.info("Cliente creado con ID: {}", saved.getId());
        return clienteMapper.toDTO(saved);
    }

    // Obtener por ID
    public ClienteDTO obtenerCliente(Long id) {
        log.info("Obteniendo cliente: {}", id);
        
        Cliente cliente = clienteRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> 
                    new ResourceNotFoundException("Cliente no encontrado con ID: " + id)
                );
        
        return clienteMapper.toDTO(cliente);
    }

    // Actualizar
    public ClienteDTO actualizarCliente(Long id, ClienteDTO dto) {
        log.info("Actualizando cliente: {}", id);
        
        Cliente cliente = clienteRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> 
                    new ResourceNotFoundException("Cliente no encontrado con ID: " + id)
                );

        cliente.setNombre(dto.getNombre());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefono(dto.getTelefono());
        cliente.setDireccion(dto.getDireccion());
        cliente.setTipoCliente(dto.getTipoCliente());

        Cliente updated = clienteRepository.save(cliente);
        return clienteMapper.toDTO(updated);
    }

    // Eliminar (soft delete)
    public void eliminarCliente(Long id) {
        log.info("Eliminando cliente: {}", id);
        
        Cliente cliente = clienteRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> 
                    new ResourceNotFoundException("Cliente no encontrado con ID: " + id)
                );

        cliente.setActive(false);
        clienteRepository.save(cliente);
    }

    // Listar activos
    @Transactional(readOnly = true)
    public List<ClienteDTO> listarClientes() {
        log.info("Listando clientes activos");
        
        return clienteRepository.findByActiveTrue()
                .stream()
                .map(clienteMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Buscar por tipo
    @Transactional(readOnly = true)
    public List<ClienteDTO> buscarPorTipo(String tipoCliente) {
        log.info("Buscando clientes por tipo: {}", tipoCliente);
        
        return clienteRepository.findByTipoClienteAndActiveTrue(tipoCliente)
                .stream()
                .map(clienteMapper::toDTO)
                .collect(Collectors.toList());
    }
}
```

## 6️⃣ Crear un Controlador

Expone los endpoints REST:

```java
package com.example.clientespersonas.controller;

import com.example.clientespersonas.dto.ApiResponse;
import com.example.clientespersonas.dto.ClienteDTO;
import com.example.clientespersonas.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/clientes")
@Tag(name = "Clientes", description = "API para gestión de clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    @Operation(summary = "Crear cliente", description = "Crea un nuevo cliente en el sistema")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Cliente creado exitosamente"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Error de validación"
            )
    })
    public ResponseEntity<ApiResponse<ClienteDTO>> crearCliente(@Valid @RequestBody ClienteDTO dto) {
        log.info("POST /clientes - Crear cliente");
        
        ClienteDTO created = clienteService.crearCliente(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(created, "Cliente creado exitosamente"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener cliente", description = "Obtiene los detalles de un cliente específico")
    public ResponseEntity<ApiResponse<ClienteDTO>> obtenerCliente(@PathVariable Long id) {
        log.info("GET /clientes/{} - Obtener cliente", id);
        
        ClienteDTO cliente = clienteService.obtenerCliente(id);
        return ResponseEntity.ok(ApiResponse.ok(cliente));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar cliente", description = "Actualiza los datos de un cliente")
    public ResponseEntity<ApiResponse<ClienteDTO>> actualizarCliente(
            @PathVariable Long id,
            @Valid @RequestBody ClienteDTO dto) {
        log.info("PUT /clientes/{} - Actualizar cliente", id);
        
        ClienteDTO updated = clienteService.actualizarCliente(id, dto);
        return ResponseEntity.ok(ApiResponse.ok(updated, "Cliente actualizado exitosamente"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cliente", description = "Elimina un cliente (soft delete)")
    public ResponseEntity<ApiResponse<Void>> eliminarCliente(@PathVariable Long id) {
        log.info("DELETE /clientes/{} - Eliminar cliente", id);
        
        clienteService.eliminarCliente(id);
        return ResponseEntity.ok(ApiResponse.ok(null, "Cliente eliminado exitosamente"));
    }

    @GetMapping
    @Operation(summary = "Listar clientes", description = "Obtiene el listado de todos los clientes activos")
    public ResponseEntity<ApiResponse<List<ClienteDTO>>> listarClientes() {
        log.info("GET /clientes - Listar clientes");
        
        List<ClienteDTO> clientes = clienteService.listarClientes();
        return ResponseEntity.ok(ApiResponse.ok(clientes, "Clientes obtenidos exitosamente"));
    }

    @GetMapping("/tipo/{tipo}")
    @Operation(summary = "Buscar por tipo", description = "Busca clientes por tipo")
    public ResponseEntity<ApiResponse<List<ClienteDTO>>> buscarPorTipo(@PathVariable String tipo) {
        log.info("GET /clientes/tipo/{} - Buscar por tipo", tipo);
        
        List<ClienteDTO> clientes = clienteService.buscarPorTipo(tipo);
        return ResponseEntity.ok(ApiResponse.ok(clientes));
    }
}
```

## 7️⃣ Publicar Mensajes en RabbitMQ

```java
// En el servicio, inyectar RabbitMQProducer
@Service
public class ClienteService {
    
    private final RabbitMQProducer rabbitMQProducer;

    public void crearCliente(ClienteDTO dto) {
        // Lógica...
        Cliente cliente = clienteRepository.save(...);
        
        // Publicar evento
        rabbitMQProducer.sendMessage(
            RabbitMQConfig.CLIENTES_EXCHANGE,
            "cliente.creado",
            clienteMapper.toDTO(cliente)
        );
    }
}
```

## 8️⃣ Consumir Mensajes de RabbitMQ

El consumidor ya está configurado en `RabbitMQConsumer`. Personalízalo:

```java
@Component
@Slf4j
public class RabbitMQConsumer {

    private final ClienteService clienteService;

    public RabbitMQConsumer(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @RabbitListener(queues = RabbitMQConfig.CLIENTES_QUEUE)
    public void consumeClienteMessage(ClienteDTO clienteDTO) {
        log.info("Mensaje recibido de clientes-queue: {}", clienteDTO.getId());
        // Procesar mensaje
    }
}
```

## 9️⃣ Testing

Ejemplo de test unitario:

```java
@SpringBootTest
class ClienteServiceTest {

    @MockBean
    private ClienteRepository clienteRepository;

    @MockBean
    private ClienteMapper clienteMapper;

    @Autowired
    private ClienteService clienteService;

    @Test
    void testCrearCliente() {
        // Arrange
        ClienteDTO dto = ClienteDTO.builder()
                .nombre("Juan")
                .email("juan@example.com")
                .telefono("1234567890")
                .tipoCliente("NATURAL")
                .build();

        Cliente cliente = Cliente.builder()
                .id(1L)
                .nombre("Juan")
                .email("juan@example.com")
                .build();

        when(clienteMapper.toEntity(dto)).thenReturn(cliente);
        when(clienteRepository.save(cliente)).thenReturn(cliente);
        when(clienteMapper.toDTO(cliente)).thenReturn(dto);

        // Act
        ClienteDTO result = clienteService.crearCliente(dto);

        // Assert
        assertNotNull(result);
        assertEquals("Juan", result.getNombre());
        verify(clienteRepository, times(1)).save(cliente);
    }
}
```

## 🔟 Notas Importantes

✅ **DO's**:
- Extender `BaseEntity` para auditoría automática
- Usar DTOs para separar lógica de presentación
- Validaciones en DTOs y Entidades
- Manejar excepciones con `@RestControllerAdvice`
- Usar `@Transactional` en servicios
- Logging en cada operación

❌ **DON'Ts**:
- No pasar Entities directamente en respuestas REST
- No usar Lazy loading sin cuidado (N+1 queries)
- No ignorar validaciones
- No dejar logs sin información útil
- No olvidar `@Transactional(readOnly = true)` en queries

---

**Versión**: 1.0  
**Actualizado**: Mayo 2024
