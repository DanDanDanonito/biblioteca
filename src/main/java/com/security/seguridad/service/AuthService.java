package com.security.seguridad.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.security.seguridad.dto.RequestsResponses.AuthResponse;
import com.security.seguridad.dto.RequestsResponses.LoginRequest;
import com.security.seguridad.jwt.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
	// servico de spring encargao de autenticar usuarios y generar tokens
  private final AuthenticationManager authManager; //autrentica credenciales 
  private final UserDetailsService uds;// carga info del usuario
  private final JwtService jwtService;// genera el jwt
  
  
  @Value("${app.security.jwt.expiration-minutes}") private long expMin; // lee desde propierties el tiempo del token

  //recibe un login request username y passwod 
  public AuthResponse login(LoginRequest req) {
	  //llama al authentications manager con UsernamePasswordAuthenticationTokenverifica si usuario existe y coincide contraseña 
    authManager.authenticate(new UsernamePasswordAuthenticationToken(req.username(), req.password()));
    //carga userdetails del usurio contiene username password y roles 
    var user = uds.loadUserByUsername(req.username());
    // extrae roles del usuario y convirte en array de strings 
    var roles = user.getAuthorities().stream().map(GrantedAuthority::getAuthority).toArray(String[]::new);
    // genera jwt subject = username claim = roles fecha de emisión y expiració firmado con la clave secreta
    String token = jwtService.generateToken(user.getUsername(), roles);
    //retorna authresponse con token tokentype y el tiempo 
    return new AuthResponse(token, "Bearer", expMin * 60);
  }
}

