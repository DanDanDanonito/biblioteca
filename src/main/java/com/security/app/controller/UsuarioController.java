package com.security.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.app.dto.UsuarioDto;
import com.security.app.service.IUsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
@Tag(name = "Usuarios", description = "Gestión de usuarios")

public class UsuarioController {

	
    private final IUsuarioService usuarioService;

    public UsuarioController(IUsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Obtener todos los usuarios
    @Operation(summary = "Listar usuarios")

    @GetMapping ("/usuarios")
    public ResponseEntity<List<UsuarioDto>> getAllUsuarios() {
        List<UsuarioDto> usuarios = usuarioService.findAll();
        return ResponseEntity.ok(usuarios);
    }

    // Obtener usuario por ID
    @Operation(summary = "Listar usuarios por id ")

    @GetMapping("/usuarios/{id}")
    public ResponseEntity<UsuarioDto> getUsuarioById(@PathVariable Long id) {
        UsuarioDto usuarioDto = usuarioService.findById(id);
            return ResponseEntity.ok(usuarioDto);
        }
    

    // Crear un nuevo usuario
   // @PostMapping ("/usuarios")
   // public ResponseEntity<UsuarioDto> crearUsuario(@RequestBody @Valid UsuarioDto usuarioDto) {
   //     Usuario creado = usuarioService.save(usuarioDto);
    //    return ResponseEntity.ok(creado);
    

    // Actualizar usuario existente
    @Operation(summary = "actualizar usuarios por id ")

    @PutMapping("/usuarios/{id}")
    public ResponseEntity<UsuarioDto> actualizarUsuario(@PathVariable Long id, @Valid @RequestBody UsuarioDto usuarioDto) {
        UsuarioDto actualizado = usuarioService.update(id, usuarioDto);
       
            return ResponseEntity.ok(actualizado);
        }
    
    // Eliminar usuario
    @Operation(summary = "Eliminar  usuarios por id ")

    @DeleteMapping("/usuarios/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        usuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
