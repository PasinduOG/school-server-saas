package edu.icet.saas.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI().info(
                new Info().title("School Management Server")
                        .description("A RESTful API for managing school details and student/teacher informations")
                        .version("1.0-SNAPSHOT")
        );
    }
}
