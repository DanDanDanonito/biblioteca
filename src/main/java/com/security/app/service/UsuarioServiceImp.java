package com.security.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.security.app.dto.UsuarioDto;
import com.security.app.entity.Usuario;
import com.security.app.exceptions.NotFoundException;
import com.security.app.mapper.UsuarioMapper;
import com.security.app.repository.IUsuarioRepository;


@Service
public class UsuarioServiceImp implements IUsuarioService {

    private final IUsuarioRepository usuarioRepository;

    // Constructor para inyección de dependencias
    public UsuarioServiceImp(IUsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override//::......buscartodos
   public List<UsuarioDto> findAll(){
    	List<Usuario> usuarios= usuarioRepository.findAll();
    	return UsuarioMapper.toDTOList(usuarios);
    }

    @Override//_-------------por id
    public UsuarioDto findById(Long id) {
    	Usuario usuario= usuarioRepository.findById(id)
    			.orElseThrow(()-> new NotFoundException("usuario no encontrado con id:" + id));
    	return UsuarioMapper.toDTO(usuario);
    }

    @Override
    public Usuario save(UsuarioDto usuarioDto) {
        Usuario usuario = UsuarioMapper.toEntity(usuarioDto);
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return usuarioGuardado;
    }
    @Override //-----------actualizar
    public UsuarioDto update(Long id, UsuarioDto usuarioDto) {
        Usuario usuarioExistente = usuarioRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado con ID: " + id));

        UsuarioMapper.updateEntityFromDTO(usuarioDto, usuarioExistente);

        Usuario usuarioActualizado = usuarioRepository.save(usuarioExistente);
        return UsuarioMapper.toDTO(usuarioActualizado);
    }
//................boorar por id
    @Override
    public void delete(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new NotFoundException("Usuario no encontrado con ID: " + id);
        }
        usuarioRepository.deleteById(id);
}
}