package com.security.seguridad.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.seguridad.dto.RequestsResponses.AuthResponse;
import com.security.seguridad.dto.RequestsResponses.LoginRequest;
import com.security.seguridad.dto.RequestsResponses.RegisterRequest;
import com.security.seguridad.service.AuthService;
import com.security.seguridad.service.UserAccountService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
//maneja registro y login y se mapea a auth y son publicas se definieron antes en config
@RestController @RequestMapping("/api/auth") @RequiredArgsConstructor
public class AuthController {
  private final UserAccountService userService;
  private final AuthService authService;

  //recibe un json, valida campos y llama al servicio register request 
  // crea el usuario, asigna roles encripta y guarda 
  @PostMapping("/register")
  public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
    var user = userService.register(request);
    return ResponseEntity.ok(Map.of("message","Usuario registrado","username", user.getUserName()));
  }
// login recibe json autentica usuario, gnera jwt incluye roles dentro del token y devuelve auth response 
  @PostMapping("/login")
  public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
    return ResponseEntity.ok(authService.login(req));
  }
  
}
