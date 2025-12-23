package com.security.seguridad.cuenta;

import java.util.Set;

import com.security.app.dto.UsuarioDto;
import com.security.seguridad.role.RoleDto;

import jakarta.validation.constraints.NotBlank;

public record CuentaDto(
		Long id,
		@NotBlank
		String userName,
		@NotBlank
		String password,
		Set<RoleDto> roles,
		UsuarioDto usuario
		) {

}
