package com.security.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.security.app.dto.AutorDto;
import com.security.app.dto.CategoriaDto;
import com.security.app.dto.LibroDto;
import com.security.app.entity.Autor;
import com.security.app.entity.Categoria;
import com.security.app.entity.Libro;
import com.security.app.exceptions.NotFoundException;
import com.security.app.mapper.AutorMapper;
import com.security.app.mapper.CategoriaMapper;
import com.security.app.mapper.LibroMapper;
import com.security.app.repository.IAutorRepository;
import com.security.app.repository.ICategoriaRepository;
import com.security.app.repository.ILibroRepository;

import jakarta.transaction.Transactional;

@Service
public class LibroServiceImp implements ILibroService {

    private final AutorMapper autorMapper;
	
	
	private final ILibroRepository iLibroRepository;
	private final CategoriaServiceImp categoriaServiceImp;
	private final CategoriaMapper categoriaMapper;
	private final AutorServiceImp autorServiceImp;
	private final LibroMapper libroMapper;
	public LibroServiceImp(AutorMapper autorMapper, ILibroRepository iLibroRepository, IAutorRepository autorRepository,
			ICategoriaRepository categoriaRepository, CategoriaServiceImp categoriaServiceImp,
			CategoriaMapper categoriaMapper, AutorServiceImp autorServiceImp, LibroMapper libroMapper) {
		super();
		this.autorMapper = autorMapper;
		this.iLibroRepository = iLibroRepository;
		
		this.categoriaServiceImp = categoriaServiceImp;
		this.categoriaMapper = categoriaMapper;
		this.autorServiceImp = autorServiceImp;
		this.libroMapper = libroMapper;
	}

    @Override
    @Transactional 
    public List<LibroDto> findAll(){
    	List<Libro> libros = iLibroRepository.findAll();
    	
    	return libroMapper.toDTOList(libros);
    }
    
   

    @Override
    public LibroDto findById(Long id) {
        return iLibroRepository.findById(id)
                .map(libroMapper::toDTO)
                .orElseThrow(() -> new NotFoundException("Libro con ID " + id + " no encontrado"));
    }

    
   
    @Override
    @Transactional
   
    public LibroDto crearLibro(LibroDto libroDto) {
    	Libro libro = libroMapper.crearToEntity(libroDto);
    	
    	AutorDto autordto = autorServiceImp.findById(libroDto.autor().id());
    	//System.out.println(autordto.getId() + autordto.getNombre());
    	libro.setAutor(autorMapper.toEntity(autordto));
    	   	
    	
    	CategoriaDto dto = categoriaServiceImp.findById(libroDto.categoria().id());
        libro.setCategoria( categoriaMapper.toEntity(dto));
        
        Libro guardado = iLibroRepository.save(libro);
        return libroMapper.toDTO(guardado);
        
        
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        iLibroRepository.deleteById(id);
    }
    
    

    @Override
    @Transactional
    	public LibroDto actualizar(LibroDto libroDto, Long id) {
        Libro libroExistente = iLibroRepository.findById(id)//busca libro existente
            .orElseThrow(() -> new NotFoundException("Libro con ID " + id + " no encontrado"));
        
        //actualizamos campo del libro usando el mapper 
        if(libroDto.titulo() != null) {
        	libroExistente.setTitulo(libroDto.titulo());
        }
        if (libroDto.isbn()!= null) {
        	libroExistente.setIsbn(libroDto.isbn());
        }
        if(libroDto.anioPublicacion()!=null) {
        	libroExistente.setAnioPublicacion(libroDto.anioPublicacion());
        }
        if ( libroDto.autor().nombre()!=null && !"".equalsIgnoreCase(libroDto.autor().nombre())) {
        	Autor autorActualizado= autorMapper.toEntity(autorServiceImp.findByNombre(libroDto.autor().nombre())) ;
        	libroExistente.setAutor(autorActualizado);
        	}
        if (libroDto.categoria().nombre()!=null) {
        	Categoria categoriaActualizada= categoriaMapper.toEntity(categoriaServiceImp.findByNombre(libroDto.categoria().nombre()));
        	libroExistente.setCategoria(categoriaActualizada);
        }
        Libro actualizado= iLibroRepository.save(libroExistente);
        return libroMapper.toDTO(actualizado);
    }
    
   



	


	
}
