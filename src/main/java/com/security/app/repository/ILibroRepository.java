package com.security.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.security.app.entity.Libro;


public interface ILibroRepository extends JpaRepository<Libro, Long>{
	
	   

}
