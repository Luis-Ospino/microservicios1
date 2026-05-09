package com.example.cuentasmovimientos;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "API Cuentas y Movimientos",
                version = "1.0",
                description = "Microservicio para gestión de cuentas y movimientos",
                contact = @Contact(
                        name = "Equipo Backend",
                        url = "https://example.com"
                )
        )
)
public class CuentasMovimientosApplication {

    public static void main(String[] args) {
        SpringApplication.run(CuentasMovimientosApplication.class, args);
    }
}
