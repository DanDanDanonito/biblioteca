
package com.security.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.security.app.dto.PrestamoDto;
import com.security.app.entity.Libro;
import com.security.app.entity.Prestamo;
import com.security.app.entity.Usuario;
import com.security.app.exceptions.NotFoundException;
import com.security.app.mapper.LibroMapper;
import com.security.app.mapper.PrestamoMapper;
import com.security.app.mapper.UsuarioMapper;
import com.security.app.repository.IPrestamoRepository;

import jakarta.transaction.Transactional;

@Service
public class PrestamoServiceImp implements IPrestamoService {

    private final IPrestamoRepository iPrestamoRepository;
    private final PrestamoMapper prestamoMapper;
    private final UsuarioServiceImp usuarioServiceImp;  // 
    private final LibroServiceImp libroServiceImp;  // 
    private final LibroMapper libroMapper;
    
    
    public PrestamoServiceImp(IPrestamoRepository iPrestamoRepository, PrestamoMapper prestamoMapper,
                              UsuarioServiceImp usuarioServiceImp, LibroServiceImp libroServiceImp, LibroMapper libroMapper) {
        this.iPrestamoRepository = iPrestamoRepository;
        this.prestamoMapper = prestamoMapper;
        this.usuarioServiceImp = usuarioServiceImp;
        this.libroServiceImp = libroServiceImp;
        this.libroMapper= libroMapper;
    }

    @Override
    @Transactional
    public List<PrestamoDto> findAll() {
        List<Prestamo> prestamos = iPrestamoRepository.findAll();
        return prestamos.stream().map(prestamoMapper::toDTO).toList();
    }

    @Override
    public PrestamoDto findById(Long id) {
        return iPrestamoRepository.findById(id)
            .map(prestamoMapper::toDTO)
            .orElseThrow(() -> new NotFoundException("Préstamo con ID " + id + " no encontrado"));
    }

    @Override
    @Transactional
    public PrestamoDto crearPrestamo(PrestamoDto prestamoDto) {
        // Validamos si el libro y el usuario existen
        libroServiceImp.findById(prestamoDto.libro().id());  // Esto lanza NotFoundException si no se encuentra
        usuarioServiceImp.findById(prestamoDto.usuario().idUsuario());  // Lo mismo para el usuario

        // Convertimos el DTO a la entidad Prestamo
        Prestamo prestamo = prestamoMapper.toEntity(prestamoDto);
        
        // Guardamos el préstamo
        Prestamo prestamoGuardado = iPrestamoRepository.save(prestamo);
        return prestamoMapper.toDTO(prestamoGuardado);
    }

    @Override
    @Transactional
    public PrestamoDto actualizar(PrestamoDto prestamoDto, Long id) {
        Prestamo prestamoExistente = iPrestamoRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Préstamo con ID " + id + " no encontrado"));

        // Actualizamos los campos del préstamo
        if (prestamoDto.fechaPrestamo() != null) {
            prestamoExistente.setFechaPrestamo(prestamoDto.fechaPrestamo());
        }
        if (prestamoDto.fechaDevolucion() != null) {
            prestamoExistente.setFechaDevolucion(prestamoDto.fechaDevolucion());
        }
        if (prestamoDto.devuelto() != null) {
            prestamoExistente.setDevuelto(prestamoDto.devuelto());
        }
        if (prestamoDto.libro() != null) {
        	Libro libroActualizado= libroMapper.toEntity(libroServiceImp.findById(prestamoDto.libro().id()));
            prestamoExistente.setLibro(libroActualizado);
        }
        if (prestamoDto.usuario() != null) {
        	Usuario usuarioActualizado= UsuarioMapper.toEntity(usuarioServiceImp.findById(prestamoDto.usuario().idUsuario()));
            prestamoExistente.setUsuario(usuarioActualizado);
        }

        // Guardamos los cambios
        Prestamo prestamoActualizado = iPrestamoRepository.save(prestamoExistente);
        return prestamoMapper.toDTO(prestamoActualizado);
    }

    
}
