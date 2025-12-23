package com.security.seguridad.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.security.seguridad.jwt.JwtAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

  private final JwtAuthenticationFilter jwtFilter;

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http.csrf(csrf -> csrf.disable());
    http.sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

    http.authorizeHttpRequests(auth -> auth
        // Permitir acceso público a Swagger
        .requestMatchers(
            "/v3/api-docs/**",            // Ruta para la especificación OpenAPI (JSON)
            "/swagger-ui/**",             // Ruta para Swagger UI (HTML)
            "/swagger-ui.html"            // Ruta para el Swagger UI principal
        ).permitAll()

        // Rutas públicas de la API (auth, login, registro, etc.)
        .requestMatchers("/api/public/**", "/api/auth/**").permitAll()

	        // Requiere rol USER o superior para estas rutas
	        .requestMatchers(HttpMethod.GET, "/api/libros/**", "/api/categorias/**", "/api/autores/**")
	        .hasAnyRole("USER", "BIBLIOTECARIO", "ADMIN")
	        
	        // Permite a los roles de BIBLIOTECARIO y ADMIN gestionar préstamos y usuarios
	        .requestMatchers(HttpMethod.GET, "/api/prestamos/**", "/download-books-pdf/**", "/api/usuarios/**")
	        .hasAnyRole("BIBLIOTECARIO", "ADMIN")
	        
	        // Requiere rol BIBLIOTECARIO para crear, actualizar o eliminar recursos
	        .requestMatchers(HttpMethod.POST, "/api/libros/**", "/api/categorias/**", "/api/autores/**", "/api/prestamos/**", "/api/usuarios/**")
	        .hasRole("BIBLIOTECARIO")
	        .requestMatchers(HttpMethod.PUT, "/api/libros/**", "/api/categorias/**", "/api/autores/**", "/api/prestamos/**", "/api/usuarios/**")
	        .hasRole("BIBLIOTECARIO")
	        .requestMatchers(HttpMethod.DELETE, "/api/libros/**", "/api/categorias/**", "/api/autores/**", "/api/prestamos/**", "/api/usuarios/**")
	        .hasRole("BIBLIOTECARIO")

        // Rutas de admin
        .requestMatchers("/api/admin/**").hasRole("ADMIN")
        .requestMatchers("/api/user/**").hasAnyRole("USER", "ADMIN")
        
        // Requiere autenticación para todas las demás rutas
        .anyRequest().authenticated()
    );

    // Manejo de excepciones de autenticación y autorización
    http.exceptionHandling(ex -> ex
        .authenticationEntryPoint((req, res, e) -> {
          res.setStatus(401);
          res.setContentType("application/json");
          res.setCharacterEncoding("UTF-8");
          res.getWriter().write("{\"error\":\"UNAUTHORIZED\",\"message\":\"Credenciales inválidas o token ausente\"}");
        })
        .accessDeniedHandler((req, res, e) -> {
          res.setStatus(403);
          res.setContentType("application/json");
          res.setCharacterEncoding("UTF-8");
          res.getWriter().write("{\"error\":\"FORBIDDEN\",\"message\":\"No tienes permisos para este recurso\"}");
        })
    );

    // Agregar filtro JWT para autenticación con token
    http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

    return http.build();
  }

  // Bean para encriptar contraseñas
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  // Bean para el AuthenticationManager (necesario para login)
  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration cfg) throws Exception {
    return cfg.getAuthenticationManager();
  }
}
