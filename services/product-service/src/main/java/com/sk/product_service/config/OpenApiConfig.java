package com.sk.product_service.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.models.OpenAPI;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenApiConfig
 * <p>
 * Configuration class for Swagger / OpenAPI documentation.
 * Defines global metadata like title, description, version, and contact details
 * for the Product Service.
 */
@OpenAPIDefinition(
        info = @Info(
                title = "Online Shopping App - Product Service",
                version = "1.0",
                description = "REST API documentation for Product Service. ",
                contact = @Contact(
                        name = "Sandeep Kumar",
                        email = "sandeepshekhar999@gmail.com",
                        url = "https://github.com/sk-05"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "http://www.apache.org/licenses/LICENSE-2.0.html"
                )
        ),
        tags = {
                @Tag(name = "Product", description = "Product Management APIs")
        }
)
@Configuration
@Slf4j
public class OpenApiConfig {

    /**
     * Configures and initializes the OpenAPI specification for the application.
     *
     * @return an OpenAPI instance for Swagger UI documentation
     */
    @Bean
    public OpenAPI userManagementAPI() {
        log.info("Initializing OpenAPI documentation for Product Service.");
        return new OpenAPI();
    }
}