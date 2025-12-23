package com.security.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaDto(
		 Long id,
		@NotBlank(message = "El nombre no puede estar vacío")
	    @Size(max = 100, message = "El nombre no puede tener más de 100 caracteres")
	     String nombre,
		@NotBlank(message = "La descripcion  no puede estar vacía")
	    @Size(max = 150, message = "La descripcion no puede tener más de 150 caracteres")
	     String descripcion
		
		) {

}
