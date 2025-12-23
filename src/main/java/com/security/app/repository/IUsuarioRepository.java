package com.security.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.security.app.entity.Usuario;

@Repository

public interface IUsuarioRepository extends JpaRepository<Usuario, Long> {

	Optional<Usuario>  findByCorreo(String correo);
}
