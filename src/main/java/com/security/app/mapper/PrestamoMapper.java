package com.security.app.mapper;

import org.springframework.stereotype.Component;

import com.security.app.dto.PrestamoDto;
import com.security.app.entity.Prestamo;



@Component
public class PrestamoMapper {
	
	private final LibroMapper libroMapper;
	public PrestamoMapper(LibroMapper libroMapper) {
		super();
		this.libroMapper = libroMapper;
	}
	

    // DTO → Entidad
    public  Prestamo toEntity(PrestamoDto dto) {
        if (dto == null) return null;

        Prestamo prestamo = new Prestamo();

        prestamo.setId(dto.id());
        prestamo.setLibro(libroMapper.toEntity(dto.libro()));
        prestamo.setUsuario(UsuarioMapper.toEntity(dto.usuario()));
        prestamo.setFechaPrestamo(dto.fechaPrestamo());
        prestamo.setFechaDevolucion(dto.fechaDevolucion());
        prestamo.setDevuelto(dto.devuelto());

        return prestamo;
    }

    // Entidad → DTO
    public  PrestamoDto toDTO(Prestamo entity) {
        if (entity == null) return null;

        return new PrestamoDto(
            entity.getId(),
            libroMapper.toDTO(entity.getLibro()),
            UsuarioMapper.toDTO(entity.getUsuario()),
            entity.getFechaPrestamo(),
            entity.getFechaDevolucion(),
            entity.isDevuelto()
        );
    }

	

  
}
