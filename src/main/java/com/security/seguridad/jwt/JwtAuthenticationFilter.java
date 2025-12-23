package com.security.seguridad.jwt;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import com.security.seguridad.security.JpaUserDetailsService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;


			//********se ejecuta una vex por request y se encarga de eer el jwt verifica carga usuario y mete roles
@Component 
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
  private final JwtService jwtService;
  private final JpaUserDetailsService userDetailsService;

  @Override //estas son rutas publicas evita que las filtre 
  protected boolean shouldNotFilter(HttpServletRequest request) {
    return request.getServletPath().startsWith("/api/auth/")|| request.getServletPath().startsWith("/swagger-ui")|| request.getServletPath().startsWith("/v3/api-docs");
  }

  @Override //este es la logica de la autenticacion 
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
      throws ServletException, IOException {
    String authHeader = request.getHeader("Authorization");               //este es la logica de la autenticacion 
    if (StringUtils.hasText(authHeader) && authHeader.startsWith("Bearer ")) {
      String token = authHeader.substring(7);  //extrae el token 
     
      try {
    	  
        String username = jwtService.extractUsername(token);  // obtiene el username del token 
        var userDetails = userDetailsService.loadUserByUsername(username);  //carga al usuario desde bd 
        if (jwtService.isValid(token, userDetails.getUsername())) {  //vrifica el jwt 
          var auth = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());  //crea la autenticacion
          SecurityContextHolder.getContext().setAuthentication(auth); // y recibe los roles de usuario
        }
      } catch (Exception ignored) {}
    }
    chain.doFilter(request, response); //practicamente es decir aqui termino yo y alguien mas se encarga  se llama cadena pipelaine 
    //se llama porque no deja continuar y se queda atrapada 
  }
}

