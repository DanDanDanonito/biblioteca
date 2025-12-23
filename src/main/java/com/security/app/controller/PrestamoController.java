package com.security.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.app.dto.PrestamoDto;
import com.security.app.service.IPrestamoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api") // Ruta base
@Tag(name = "Prestamos", description = "Gestion de autores")
@Validated
public class PrestamoController {

    private final IPrestamoService prestamoService;

    public PrestamoController(IPrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    // Obtener todos los préstamos
    @Operation(summary = "Listar prestamos")

    @GetMapping("/prestamos")
    public ResponseEntity<List<PrestamoDto>> getAllPrestamos() {
        List<PrestamoDto> prestamos = prestamoService.findAll();
        return ResponseEntity.ok(prestamos);
    }

    // Obtener préstamo por ID
    @Operation(summary = "Listar prestamos por id ")

    @GetMapping("/prestamos/{id}")
    public ResponseEntity<PrestamoDto> getPrestamoById(@PathVariable Long id) {
        PrestamoDto prestamoDto = prestamoService.findById(id);
        return ResponseEntity.ok(prestamoDto);
    }

    // Crear un nuevo préstamo
    @Operation(summary = "Crear prestamos")

    @PostMapping("/prestamos")
    public ResponseEntity<PrestamoDto> crearPrestamo(@Valid @RequestBody PrestamoDto prestamoDto) {
        PrestamoDto creado = prestamoService.crearPrestamo(prestamoDto);
        return ResponseEntity.ok(creado);
    }

    // Actualizar un préstamo existente
    @Operation(summary = "Actualizar prestamos por id ")

    @PutMapping("/prestamos/{id}")
    public ResponseEntity<PrestamoDto> actualizarPrestamo(@PathVariable Long id, @RequestBody @Valid PrestamoDto prestamoDto) {
        PrestamoDto actualizado = prestamoService.actualizar(prestamoDto, id);
        return ResponseEntity.ok(actualizado);
    }

   
}
