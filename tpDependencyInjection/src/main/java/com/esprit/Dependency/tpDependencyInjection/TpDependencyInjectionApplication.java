package com.esprit.Dependency.tpDependencyInjection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Point d'entrée de l'API REST (http://localhost:8080/api/...).
 * Swagger UI : http://localhost:8080/swagger-ui.html
 * Console H2 : http://localhost:8080/h2-console (JDBC URL : jdbc:h2:mem:autoloc)
 */
@SpringBootApplication
@EnableScheduling
public class TpDependencyInjectionApplication {

    public static void main(String[] args) {
        SpringApplication.run(TpDependencyInjectionApplication.class, args);
    }
}
