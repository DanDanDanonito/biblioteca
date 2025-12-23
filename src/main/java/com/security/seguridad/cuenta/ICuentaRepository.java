package com.security.seguridad.cuenta;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository

public interface ICuentaRepository extends JpaRepository<Cuenta, Long>{

	Optional<Cuenta>  findByUserName(String userName);
}
