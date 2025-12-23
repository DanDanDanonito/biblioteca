package com.security.seguridad.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class RequestsResponses {
	
	//son los datos que recibira en el json  contiene vslidaciones 
		public record RegisterRequest(
			      @NotBlank String username,
			      @NotBlank @Email String email,
			      @NotBlank String password,
			      @NotBlank String nombre,
			  				 String telefono
		  ) {}
		
		//dto para iniciar sesion 
		  public record LoginRequest(
		      @NotBlank String username,
		      @NotBlank String password
		  ) {}
		  
		  //dto para devolver informacion del token 
		  public record AuthResponse(
		      String token,
		      String tokenType,
		      long expiresInSeconds
		  ) {}


}