package com.security.app.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.security.app.dto.AutorDto;
import com.security.app.entity.Autor;

@Component
public class AutorMapper {

    // DTO → Entidad
    public  Autor toEntity(AutorDto dto) {
         Autor autor = new Autor();
      autor.setId(dto.id());
         autor.setNombre(dto.nombre());
           autor.setNacionalidad( dto.nacionalidad());
           autor.setFechaNacimiento(dto.fechaNacimiento()); 
        return autor;
    }

    // Entidad → DTO
    public  AutorDto toDTO(Autor autor) {
       
        AutorDto dto= new AutorDto(
        		autor.getId(),
        		autor.getNombre(),
        		autor.getNacionalidad(),
        		autor.getFechaNacimiento()
        		
        		) ;
	        
        return dto;
        
    }
    
    //crear
    public  Autor crearToEntity(AutorDto dto) {
        if (dto == null) return null;

       Autor autor = new Autor();
    	autor.setNombre(dto.nombre());   
        autor.setNacionalidad(dto.nacionalidad());
        autor.setFechaNacimiento(dto.fechaNacimiento());
        

        if (dto.id() != null) {
            autor.setId(dto.id());
        }
        return autor;
    }
    
    public List<AutorDto> toDTOList (List<Autor> autor){
    	List<AutorDto> autorDTOs= new ArrayList<>();
    	for( Autor a : autor ) {
    		AutorDto dto = new AutorDto(
    				a.getId(),
    	           a.getNombre(),
    	           a.getNacionalidad(),
    	           a.getFechaNacimiento()
    	        );
    		autorDTOs.add(dto);
    		

    	}
    	return autorDTOs; 
    	}

	

}
