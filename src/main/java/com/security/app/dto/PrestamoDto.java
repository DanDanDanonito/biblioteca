package com.security.app.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

public record PrestamoDto(
		
			Long id,

		    
		    @NotNull(message = "El libro es obligatorio")
		    LibroDto libro,

		    @NotNull(message = "El usuario es obligatorio")
		    UsuarioDto usuario,
		    @NotNull(message = "La fecha de préstamo es obligatoria")
		    @PastOrPresent(message = "La fecha de préstamo no puede ser en el futuro")
		    LocalDate fechaPrestamo,

		    @NotNull(message = "La fecha de devolución es obligatoria")
		    @FutureOrPresent(message = "La fecha de devolución no puede ser en el pasado")
		    LocalDate fechaDevolucion,

		    @NotNull(message = "El estado de devolución es obligatorio")
		    Boolean devuelto

		) {

}
