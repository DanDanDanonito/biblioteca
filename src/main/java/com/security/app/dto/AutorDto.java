package com.security.app.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

public record AutorDto(
		 Long id,
		@NotBlank(message = "El nombre no puede estar vacío")
	    @Size(max = 100, message = "El nombre no puede tener más de 100 caracteres")
	     String nombre,

	    @NotBlank(message = "La nacionalidad no puede estar vacía")
	    @Size(max = 60, message = "La nacionalidad no puede tener más de 60 caracteres")
	     String nacionalidad,

	    @NotNull(message = "La fecha de nacimiento es obligatoria")
	    @Past(message = "La fecha de nacimiento debe ser en el pasado")
	     LocalDate fechaNacimiento
		) {}
