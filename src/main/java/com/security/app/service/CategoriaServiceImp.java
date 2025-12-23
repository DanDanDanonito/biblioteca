package com.security.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.security.app.dto.CategoriaDto;
import com.security.app.entity.Categoria;
import com.security.app.exceptions.NotFoundException;
import com.security.app.mapper.CategoriaMapper;
import com.security.app.repository.ICategoriaRepository;

import jakarta.transaction.Transactional;

@Service
public class CategoriaServiceImp implements ICategoriaService {

	ICategoriaRepository categoriaRepository;
	CategoriaMapper categoriaMapper;
	
	public CategoriaServiceImp(ICategoriaRepository categoriaRepository, CategoriaMapper categoriaMapper) {
		super();
		this.categoriaRepository = categoriaRepository;
		this.categoriaMapper = categoriaMapper;
	}
	
	
	
	
	
	
	public CategoriaDto findByNombre (String nombre) {
		
		return categoriaMapper.toDTO(categoriaRepository.findByNombre(nombre)
				.orElseThrow(()-> new NotFoundException("Categoria no encontrada")));
				
	
	}

	
	 @Override
	    @Transactional
	    public List<CategoriaDto> findAll() {
	        List<Categoria> categorias = categoriaRepository.findAll();
	        return categoriaMapper.toDTOList(categorias);
	    }

	    @Override
	    public CategoriaDto findById(Long id) {
	        return categoriaRepository.findById(id)
	                .map(categoriaMapper::toDTO)
	                .orElseThrow(() -> new NotFoundException("Categoría con ID " + id + " no encontrada"));
	    }

	    @Override
	    @Transactional
	    public CategoriaDto crearCategoria (CategoriaDto categoriaDto) {
	        Categoria categoria = categoriaMapper.crearToEntity(categoriaDto);
	        
	        Categoria guardado = categoriaRepository.save(categoria);
	        return categoriaMapper.toDTO(guardado);
	    }

	    @Override
	    @Transactional
	    public void eliminar(Long id) {
	        categoriaRepository.deleteById(id);
	    }

	    @Override
	    @Transactional
	    public CategoriaDto actualizar(CategoriaDto categoriaDto, Long id) {
	        Categoria categoriaExistente = categoriaRepository.findById(id)
	                .orElseThrow(() -> new NotFoundException("Categoría con ID " + id + " no encontrada"));

	        if (categoriaDto.nombre() != null) {
	            categoriaExistente.setNombre(categoriaDto.nombre());
	        }

	        if (categoriaDto.descripcion() != null) {
	            categoriaExistente.setDescripcion(categoriaDto.descripcion());
	        }

	        Categoria actualizado = categoriaRepository.save(categoriaExistente);
	        return categoriaMapper.toDTO(actualizado);
	    }







}