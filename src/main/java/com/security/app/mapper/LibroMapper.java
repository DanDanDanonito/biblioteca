package com.security.app.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.security.app.dto.LibroDto;
import com.security.app.entity.Libro;


@Component
public class LibroMapper {
	private final AutorMapper autorMapper;
	private final CategoriaMapper categoriaMapper;
	public LibroMapper(AutorMapper autorMapper, CategoriaMapper categoriaMapper) {
		super();
		this.autorMapper = autorMapper;
		this.categoriaMapper = categoriaMapper;
	}
	
	
    // DTO → Entidad
    public  Libro toEntity(LibroDto dto) {
        if (dto == null) return null;

        Libro libro = new Libro();
        		libro.setId(dto.id());
        		libro.setTitulo(dto.titulo());
        		libro.setIsbn(dto.isbn());
        		libro.setAnioPublicacion(dto.anioPublicacion());
        

        // Convertir autor y categoria usando sus mappers
        libro.setAutor(autorMapper.toEntity(dto.autor()));
        libro.setCategoria(categoriaMapper.toEntity(dto.categoria()));

        return libro;
    }

    // Entidad → DTO
    public  LibroDto toDTO(Libro libro) {
        if (libro == null) return null;

        LibroDto dto = new LibroDto(
        	libro.getId(),
            libro.getTitulo(),
            libro.getIsbn(),
            libro.getAnioPublicacion(),
            autorMapper.toDTO(libro.getAutor()),
            categoriaMapper.toDTO(libro.getCategoria())
        );


        return dto;
    }

    
    //crear
    public  Libro crearToEntity(LibroDto dto) {
        if (dto == null) return null;

        Libro libro = new Libro();
        libro.setTitulo(dto.titulo());
        libro.setIsbn(dto.isbn());
        libro.setAnioPublicacion(dto.anioPublicacion());

        if (dto.id() != null) {
            libro.setId(dto.id());
        }

       
        return libro;
    }
    
    public List<LibroDto> toDTOList (List<Libro> libros){
    	List<LibroDto> libroDTOs= new ArrayList<>();
    	for( Libro l : libros ) {
    		LibroDto dto = new LibroDto(
    				l.getId(),
    	            l.getTitulo(),
    	            l.getIsbn(),
    	            l.getAnioPublicacion(),
    	            autorMapper.toDTO(l.getAutor()),
    	            categoriaMapper.toDTO(l.getCategoria())
    	        );
    	        libroDTOs.add(dto);        
    	}
    	return libroDTOs; 
    	}

	


}
