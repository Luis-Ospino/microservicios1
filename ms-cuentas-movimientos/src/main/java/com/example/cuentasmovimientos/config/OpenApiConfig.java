package com.example.cuentasmovimientos.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .servers(List.of(
                        new Server().url("http://localhost:8081").description("Servidor Local"),
                        new Server().url("https://api.example.com").description("Servidor Producción")
                ))
                .info(new Info()
                        .title("API Cuentas y Movimientos")
                        .version("1.0.0")
                        .description("Microservicio para gestión de cuentas y movimientos")
                        .contact(new Contact()
                                .name("Equipo Backend")
                                .url("https://example.com")
                                .email("backend@example.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
