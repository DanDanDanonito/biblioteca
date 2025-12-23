package com.security.app.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.app.dto.CategoriaDto;
import com.security.app.service.ICategoriaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
@Tag(name = "Categorias", description = "Gestión de categorias.")

	public class CategoriaController {

	    private final ICategoriaService categoriaService;
	    public CategoriaController(ICategoriaService categoriaService) {
			super();
			this.categoriaService = categoriaService;
		}
	
	    // Obtener todas las categorías
	    @Operation(summary = "Listar categorias")
	    @GetMapping("/categorias")
	    public ResponseEntity<List<CategoriaDto>> getAllCategorias() {
	        List<CategoriaDto> categorias = categoriaService.findAll();
	        return ResponseEntity.ok(categorias);
	    }

	    // Obtener categoría por ID
	    @Operation(summary = "Listar categorias por id ")

	    @GetMapping("/categorias/{id}")
	    public ResponseEntity<CategoriaDto> getCategoriaById(@PathVariable Long id) {
	        CategoriaDto categoriaDto = categoriaService.findById(id);
	        return ResponseEntity.ok(categoriaDto);
	    }

	    // Crear una nueva categoría
	    @Operation(summary = "Crear categorias")

	    @PostMapping("/categorias")
	    public ResponseEntity<List<CategoriaDto>> crearCategorias(@RequestBody @Valid List<CategoriaDto> categoriasDto) {
	        List<CategoriaDto> creadas = categoriasDto.stream()
	            .map(categoria -> categoriaService.crearCategoria(categoria))
	            .collect(Collectors.toList());

	        return ResponseEntity.ok(creadas);
	    }

	    // Actualizar categoría existente
	    @Operation(summary = "Actualizar categorias por id ")

	    @PutMapping("/categorias/{id}")
	    public ResponseEntity<CategoriaDto> actualizarCategoria(@PathVariable Long id, 
	                                                           @Valid @RequestBody CategoriaDto categoriaDto) {
	        CategoriaDto actualizada = categoriaService.actualizar(categoriaDto, id);
	        return ResponseEntity.ok(actualizada);
	    }

	    // Eliminar categoría
	    @Operation(summary = "Eliminar categorias por id ")

	    @DeleteMapping("/categorias/{id}")
	    public ResponseEntity<Void> eliminarCategoria(@PathVariable Long id) {
	        categoriaService.eliminar(id);
	        return ResponseEntity.noContent().build();
	    }

		
	}
