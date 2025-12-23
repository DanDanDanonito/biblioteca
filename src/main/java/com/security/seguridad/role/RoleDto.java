package com.security.seguridad.role;

import jakarta.validation.constraints.NotNull;

public record RoleDto(
		
		Long id,
		@NotNull
		ERole name
		
		) {

}
