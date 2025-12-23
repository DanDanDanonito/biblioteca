package com.security.app.service;

import java.util.List;

import com.security.app.dto.AutorDto;


public interface IAutorService {
	 AutorDto findByNombre (String nombre);
	 List<AutorDto> findAll(); // Obtener todos los autores

	    AutorDto findById(Long id); // Obtener un autor por ID

	    AutorDto save(AutorDto autorDto); // Crear un nuevo autor

	    AutorDto update(Long id, AutorDto autorDto); // Actualizar autor

	    void delete(Long id); // Eliminar un aut
}