package com.security.app.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.security.app.dto.CategoriaDto;
import com.security.app.entity.Categoria;


@Component
public class CategoriaMapper {

    // DTO → Entidad
    public  Categoria toEntity(CategoriaDto dto) {
        if (dto == null) return null;
        Categoria categoria= new Categoria();
     if(dto.id() !=null) {
    	 categoria.setId(dto.id()); 
     }
     
        categoria.setNombre(dto.nombre());
        categoria.setDescripcion(dto.descripcion());
        return categoria;
    }

    // Entidad → DTO
    public  CategoriaDto toDTO(Categoria categoria) {
        if (categoria == null) return null;

        CategoriaDto dto = new CategoriaDto(
        	categoria.getId(),
            categoria.getNombre(),
            categoria.getDescripcion()
            );
            return dto;
            

        
    }

    // Lista de entidades → Lista de DTOs
    public  List<CategoriaDto> toDTOList(List<Categoria> categorias) {
       List<CategoriaDto> categoriaDTOs= new ArrayList<>();
       for (Categoria c: categorias) {
    	   CategoriaDto dto= new CategoriaDto(
    			   c.getId(),
    			   c.getNombre(),
    			   c.getDescripcion()
    			   );
    			   
    			 
    			   categoriaDTOs.add(dto);    			   
       }
       return categoriaDTOs;
    }
    
    
    //crear
    public Categoria crearToEntity (CategoriaDto dto) {
    	if( dto ==null) return null;
    	 Categoria categoria= new Categoria();
    	 		 categoria.setNombre(dto.nombre());
    	 		 categoria.setDescripcion(dto.descripcion());    		
    	 if( dto.id()!=null) {
    		 categoria.setId(dto.id());
    	 }
    	 return categoria;
    }
    
    	
   
}
