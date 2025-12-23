package com.security.app.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.app.dto.LibroDto;
import com.security.app.service.ILibroService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api") // Ruta base
@Tag(name = "Libros", description = "Gestion de libros")
@Validated
public class LibroController {

    private ILibroService libroService;
	public LibroController(ILibroService libroService) {
		this.libroService = libroService;
	} 
	
	
    // Obtener todos los libros
    @Operation(summary = "Listar libros")

    @GetMapping("/libros")
    public ResponseEntity<List<LibroDto>> getAllLibros() {
        List<LibroDto> libros = libroService.findAll();
        return ResponseEntity.ok(libros);
    }

    // Obtener libro por ID
    @Operation(summary = "Listar libros por id")

    @GetMapping("/libros/{id}")
    public ResponseEntity<LibroDto> getLibroById(@PathVariable Long id) {
        LibroDto libroDto = libroService.findById(id);
       return ResponseEntity.ok(libroDto);
    }

    // Crear un nuevo libro
    @Operation(summary = "Crear  libros")

    @PostMapping("/libros")
    public ResponseEntity<List<LibroDto>> crearLibros(@Valid @RequestBody List<LibroDto> librosDto) {
        List<LibroDto> librosCreados = librosDto.stream()
            .map(libro -> libroService.crearLibro(libro))
            .collect(Collectors.toList());

        return ResponseEntity.ok(librosCreados);
    }

    // Actualizar un libro existente
    @Operation(summary = "Actualizar libros")

    @PutMapping("/libros/{id}")
    public ResponseEntity<LibroDto> actualizarLibro(@PathVariable Long id, @RequestBody @Valid LibroDto libroDto) {
        LibroDto actualizado = libroService.actualizar(libroDto, id);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar un libro
    @Operation(summary = "Eliminar libros por id ")

    @DeleteMapping("/libros/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable Long id) {
        libroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}
