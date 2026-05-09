package com.example.clientespersonas.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "com.example.clientespersonas.repository")
@EnableJpaAuditing
public class DatabaseConfig {
}
