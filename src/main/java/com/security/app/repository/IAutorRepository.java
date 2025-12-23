package com.security.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.security.app.entity.Autor;


public interface IAutorRepository extends JpaRepository<Autor, Long> {
	  Optional<Autor>findByNombre(String nombre);

	}
