package com.security.app.dto;



import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LibroDto(
		Long id,
		
		@NotBlank(message = "El titulo no puede estar vacío")
		@NotNull
	    @Size(max = 100, message = "El titulo no puede tener más de 100 caracteres")
	    String titulo,
		@NotBlank(message = "El ISBN no puede estar vacío")
	    @Size(max = 20, message = "El ISBN no puede tener más de 20 caracteres")
	    String isbn,
		@NotNull(message = "El año no puede ser nulo")
		@Min(value  =1500, message = "El año debe tenr al menos 4 digitos")
		@Max(value = 2050, message = "el año no puede tener mas de 4 digitos")
	    Long anioPublicacion,
		
	    @NotNull(message = "El autor es obligatorio")
	    
	    AutorDto autor,

	    @NotNull(message = "La categoría es obligatoria")
	    
	    CategoriaDto categoria

		) {

}
