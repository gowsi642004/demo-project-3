
package com.example.demo.Config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI movieBookingOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Movie Booking System API")
                        .version("1.0")
                        .description("REST API documentation for the Movie Booking System.")
                        .contact(new Contact()
                                .name("Gowsalya")
                                .email("gowsalya642004@gmail.com")));
    }
}
