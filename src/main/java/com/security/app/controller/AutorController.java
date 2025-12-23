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

import com.security.app.dto.AutorDto;
import com.security.app.service.IAutorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
@Tag(name = "Autores" , description = "Gestion de autores") // agrupa endpoints 
public class AutorController {

    private final IAutorService autorService;

    
    public AutorController(IAutorService autorService) {
        this.autorService = autorService;
    }

    // Obtener todos los autores
    @Operation(summary = "Listar autores")  //agrega descriociones
    @GetMapping("/autores")
    public ResponseEntity<List<AutorDto>> getAllAutores() {
        List<AutorDto> autores = autorService.findAll();
        return ResponseEntity.ok(autores);
    }

    // Obtener autor por ID
    @Operation(summary = "Listar autores por id")

    @GetMapping("/autores/{id}")
    public ResponseEntity<AutorDto> getAutorById(@PathVariable Long id) {
        AutorDto autorDto = autorService.findById(id);
        return ResponseEntity.ok(autorDto);
    }

    // Crear un nuevo autor
    @Operation(summary = "Crear autores")

    @PostMapping("/autores")
 
    public ResponseEntity<List<AutorDto>> crearAutores(@RequestBody @Valid List<AutorDto> autoresDto) {
        List<AutorDto> creados = autoresDto.stream()
            .map(autor -> autorService.save(autor))
            .collect(Collectors.toList());

        return ResponseEntity.ok(creados);
    }


    // Actualizar autor existente
    @Operation(summary = "Actualizar autores por id ")

    @PutMapping("/autores/{id}")
    public ResponseEntity<AutorDto> actualizarAutor(@PathVariable Long id, 
                                                   @Valid @RequestBody AutorDto autorDto) {
        AutorDto actualizado = autorService.update(id, autorDto);
        return ResponseEntity.ok(actualizado);
    }

    // Eliminar autor
    @Operation(summary = "Eliminar autores por id ")

    @DeleteMapping("/autores/{id}")
    public ResponseEntity<Void> eliminarAutor(@PathVariable Long id) {
        autorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
