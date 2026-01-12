package com.example.demo.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "QuickShip Logistics Hub API", version = "1.0", description = "API for backend assessment"))
public class OpenApiConfig {

}
