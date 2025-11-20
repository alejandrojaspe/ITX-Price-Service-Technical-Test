package com.itx.priceservice.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * OpenAPI/Swagger configuration
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI priceServiceOpenAPI() {
        Server localServer = new Server();
        localServer.setUrl("http://localhost:8080");
        localServer.setDescription("Local development server");


        Info info = new Info()
                .title("ITX Price Service API")
                .version("1.0.0")
                .description("REST API for querying product prices with date-based applicability and priority management. " +
                        "This service allows retrieving the applicable price for a product of a specific brand at a given date.");

        return new OpenAPI()
                .info(info)
                .servers(List.of(localServer));
    }
}
