package com.security.app.service;

import java.util.List;

import com.security.app.dto.PrestamoDto;

public interface IPrestamoService {
	
	List<PrestamoDto> findAll();
	PrestamoDto findById(Long id);
	PrestamoDto crearPrestamo(PrestamoDto prestamoDto);
	PrestamoDto actualizar(PrestamoDto prestamoDto, Long id);
}
