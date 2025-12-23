package com.security.app.service;

import java.util.List;

import com.security.app.dto.CategoriaDto;


public interface ICategoriaService {

	CategoriaDto findByNombre (String nombre);
	List<CategoriaDto> findAll();
	CategoriaDto findById(Long id);
	CategoriaDto crearCategoria(CategoriaDto categoriaDto);
	void eliminar(Long id);
	 CategoriaDto actualizar(CategoriaDto categoriaDto, Long id);
}
