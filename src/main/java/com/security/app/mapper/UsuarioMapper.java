package com.security.app.mapper;

import java.util.List;
import java.util.stream.Collectors;

import com.security.app.dto.UsuarioDto;
import com.security.app.entity.Usuario;


public class UsuarioMapper {

	public static Usuario toEntity(UsuarioDto dto) {
        if (dto == null) return null;

        Usuario usuario = new Usuario();
        usuario.setIdUsuario(dto.idUsuario());
        usuario.setNombre(dto.nombre());
        usuario.setCorreo(dto.correo());
        usuario.setTelefono(dto.telefono());

        return usuario;
    }

    public static UsuarioDto toDTO(Usuario entity) {
        if (entity == null) return null;

        return new UsuarioDto(
            entity.getIdUsuario(),
            entity.getNombre(),
            entity.getCorreo(),
            entity.getTelefono()
        );
    }

    public static List<UsuarioDto> toDTOList(List<Usuario> usuarios) {
        return usuarios.stream()
                       .map(UsuarioMapper::toDTO)
                       .collect(Collectors.toList());
    }

    public static List<Usuario> toEntityList(List<UsuarioDto> dtos) {
        return dtos.stream()
                   .map(UsuarioMapper::toEntity)
                   .collect(Collectors.toList());
    }
    public static void updateEntityFromDTO(UsuarioDto dto, Usuario entity) {
        if (dto == null || entity == null) return;

        entity.setNombre(dto.nombre());
        entity.setCorreo(dto.correo());
        entity.setTelefono(dto.telefono());
    }

}
