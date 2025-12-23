package com.security.app.service;

import java.util.List;

import com.security.app.dto.UsuarioDto;
import com.security.app.entity.Usuario;


public interface IUsuarioService {
	List<UsuarioDto> findAll();
    UsuarioDto findById(Long id);
    UsuarioDto update(Long id, UsuarioDto usuarioDto);
    void delete(Long id);
    Usuario save(UsuarioDto usuarioDto);
}
