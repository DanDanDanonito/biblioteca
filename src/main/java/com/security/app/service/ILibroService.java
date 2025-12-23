package com.security.app.service;

import java.util.List;

import com.security.app.dto.LibroDto;


public interface ILibroService {
	 List<LibroDto> findAll();
	 LibroDto findById(Long id);
	 LibroDto crearLibro(LibroDto libroDto);
	 void eliminar (Long id);
	 
	 LibroDto actualizar(LibroDto libroDto, Long id);
	 
}