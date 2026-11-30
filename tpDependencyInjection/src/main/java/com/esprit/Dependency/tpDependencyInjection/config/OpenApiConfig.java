package com.esprit.Dependency.tpDependencyInjection.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Atelier 4 : metadonnees de la documentation OpenAPI (http://localhost:8080/swagger-ui.html).
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI autoLocOpenApi() {
        return new OpenAPI().info(new Info()
                .title("AutoLoc API")
                .description("API REST de l'etude de cas AutoLoc - Architecture des SI")
                .version("1.0")
                .contact(new Contact().name("ESPRIT - 4SSA4")));
    }
}
