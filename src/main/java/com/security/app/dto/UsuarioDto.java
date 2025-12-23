package com.security.app.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UsuarioDto(
		
		 	 Long idUsuario,

		    @NotBlank(message = "El nombre no puede estar vacío")
		    @Size(max = 100, message = "El nombre no puede tener más de 100 caracteres")
		     String nombre,

		    @NotBlank(message = "El correo es obligatorio")
		    @Email(message = "El correo debe tener un formato válido")
		     String correo,

		    @NotNull(message = "El teléfono es obligatorio")
		    @Pattern(regexp = "\\d{7,15}", message = "El teléfono debe tener entre 7 y 15 dígitos")
		     String telefono

		
		) {

}
