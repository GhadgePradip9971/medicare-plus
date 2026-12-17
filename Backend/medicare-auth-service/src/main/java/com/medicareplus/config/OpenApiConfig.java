package com.medicareplus.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI medicareAuthOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("MediCare Plus - Auth Service API")
                        .description(
                                "REST APIs for patient registration and authentication"
                        )
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("MediCare Plus Development Team")
                                .email("support@medicareplus.com")));
    }
}