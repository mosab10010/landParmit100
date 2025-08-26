package com.landpermit.landpermit.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI landPermitOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Land Permit Management System API")
                        .description("REST API for managing land use permits and applications")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Land Permit Team")
                                .email("support@landpermit.com")
                                .url("https://landpermit.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
}

