package com.security.seguridad.role;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IRoleRepository extends JpaRepository<Role, Long>{
    boolean existsByName(ERole name);

	Optional<Role> findByName (ERole name);
}
