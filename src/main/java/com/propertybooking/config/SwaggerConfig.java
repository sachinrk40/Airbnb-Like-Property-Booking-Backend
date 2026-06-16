package com.propertybooking.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI propertyBookingOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Airbnb-Like Property Booking API")
                        .description("Backend API for Property Booking Platform")
                        .version("1.0.0"));
    }

}