package com.security.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.security.app.dto.AutorDto;
import com.security.app.entity.Autor;
import com.security.app.exceptions.NotFoundException;
import com.security.app.mapper.AutorMapper;
import com.security.app.repository.IAutorRepository;

import jakarta.transaction.Transactional;

@Service
public class AutorServiceImp implements IAutorService{

	 IAutorRepository autorRepository;
	 AutorMapper autorMapper;
	 
	 public AutorServiceImp(IAutorRepository autorRepository, AutorMapper autorMapper) {
		 super();
		 this.autorRepository = autorRepository;
		 this.autorMapper = autorMapper;
	 }
	 
	
		public AutorDto findByNombre (String nombre) {
		
		return autorMapper.toDTO(autorRepository.findByNombre(nombre)
				.orElseThrow(()-> new NotFoundException("Autor " + nombre + " no encontrado")));
		}

		 @Override
		    @Transactional
		    public List<AutorDto> findAll() {
		        List<Autor> autores = autorRepository.findAll();
		        return autorMapper.toDTOList(autores);
		    }

		    @Override
		    public AutorDto findById(Long id) {
		        return autorRepository.findById(id)
		                .map(autorMapper::toDTO)
		                .orElseThrow(() -> new NotFoundException("Autor con ID " + id + " no encontrado"));
		    }

		    @Override
		    @Transactional
		    public AutorDto save(AutorDto autorDto) {
		        Autor autor = autorMapper.crearToEntity(autorDto);
		        Autor guardado = autorRepository.save(autor);
		        return autorMapper.toDTO(guardado);
		    }

		    @Override
		    @Transactional
		    public AutorDto update(Long id, AutorDto autorDto) {
		        Autor autorExistente = autorRepository.findById(id)
		                .orElseThrow(() -> new NotFoundException("Autor con ID " + id + " no encontrado"));

		        // Actualizar los campos del autor
		        if (autorDto.nombre() != null) {
		            autorExistente.setNombre(autorDto.nombre());
		      
		        }
		        if(autorDto.nacionalidad()!=null) {
		        	autorExistente.setNacionalidad(autorDto.nacionalidad());
		        }
		        if(autorDto.fechaNacimiento()!=null) {
		        	autorExistente.setFechaNacimiento(autorDto.fechaNacimiento());
		        }
		       

		        // Guardar los cambios
		        Autor actualizado = autorRepository.save(autorExistente);
		        return autorMapper.toDTO(actualizado);
		    }

		    @Override
		    @Transactional
		    public void delete(Long id) {
		        if (!autorRepository.existsById(id)) {
		            throw new NotFoundException("Autor con ID " + id + " no encontrado");
		        }
		        autorRepository.deleteById(id);
		    
		
		    
		    
	
	}


 }