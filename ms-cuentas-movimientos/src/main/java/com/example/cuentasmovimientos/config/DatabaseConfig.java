package com.example.cuentasmovimientos.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "com.example.cuentasmovimientos.repository")
@EnableJpaAuditing
public class DatabaseConfig {
}
