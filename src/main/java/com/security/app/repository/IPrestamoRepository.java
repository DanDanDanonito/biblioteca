package com.security.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.security.app.entity.Prestamo;


public interface IPrestamoRepository extends JpaRepository<Prestamo, Long>{

}
