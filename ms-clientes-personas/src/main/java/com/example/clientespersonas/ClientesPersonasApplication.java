package com.example.clientespersonas;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "API Clientes y Personas",
                version = "1.0",
                description = "Microservicio para gestión de clientes y personas",
                contact = @Contact(
                        name = "Equipo Backend",
                        url = "https://example.com"
                )
        )
)
public class ClientesPersonasApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientesPersonasApplication.class, args);
    }
}
