package com.iqkv.foundation.servicename.infrastructure.config;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI / Swagger UI configuration.
 *
 * <p>Registers a global Bearer JWT security scheme so that every endpoint in
 * the Swagger UI shows a padlock and allows token input without per-operation
 * annotation.
 *
 * <p>When scaffolding a new service from this template, update the {@code title}
 * and {@code description} below to reflect the actual service purpose.
 */
@Configuration
@SecurityScheme(
    name = "bearerAuth",
    type = SecuritySchemeType.HTTP,
    scheme = "bearer",
    bearerFormat = "JWT"
)
public class OpenApiConfig {

  @Bean
  public OpenAPI openAPI() {
    return new OpenAPI()
        .info(new Info()
            .title("Servicename Service API")
            .description("Servicename Service — replace this description when scaffolding a new service")
            .version("1.0.0"))
        .addServersItem(new Server().url("/").description("Default"))
        .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
  }
}
