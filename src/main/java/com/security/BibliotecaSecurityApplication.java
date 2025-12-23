package com.security;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
 
@OpenAPIDefinition(
	    info = @Info(
	        title = "API Biblioteca Security", 
	        version = "1.0.3", 
	        description = "APIs Swagger para el proyecto Biblioteca Security",
	        license = @License(
	            name = "Apache 2.0", 
	            url = "https://www.apache.org/licenses/LICENSE-2.0"
	        )
	    ),
	    security = {@SecurityRequirement(name = "bearerAuth")},
	    servers = {
	        @Server(description = "Ambiente local", url = "http://localhost:8080/"),
	        @Server(description = "Ambiente dev", url = "https://dev.miempresa.com"),
	        @Server(description = "Ambiente QA", url = "https://qa.miempresa.com"),
	        @Server(description = "Ambiente prod", url = "https://prod.miempresa.com")
	    })
	    @SecurityScheme(
	    	    name = "bearerAuth",
	    	    type = SecuritySchemeType.HTTP,
	    	    scheme = "bearer",
	    	    bearerFormat = "JWT"
	)
	@SpringBootApplication
	
	public class BibliotecaSecurityApplication {

	    public static void main(String[] args) {
	        SpringApplication.run(BibliotecaSecurityApplication.class, args);
	    }
	}
