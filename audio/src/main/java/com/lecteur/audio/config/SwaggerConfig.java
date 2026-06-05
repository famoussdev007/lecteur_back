package com.lecteur.audio.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI myOpenAPI() {
        Contact contact = new Contact();
        contact.setEmail("support@ecole.com");
        contact.setName("Support API École");

        Info info = new Info()
                .title("API de Gestion des Artises")
                .version("1.0")
                .contact(contact)
                .description("Cette API expose les endpoints pour la gestion complète des Artistes (CRUD, recherche par id).");

        return new OpenAPI().info(info);
    }
}
