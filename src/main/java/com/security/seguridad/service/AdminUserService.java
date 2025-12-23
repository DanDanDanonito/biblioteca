package com.security.seguridad.service;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.security.seguridad.cuenta.Cuenta;
import com.security.seguridad.cuenta.ICuentaRepository;
import com.security.seguridad.role.ERole;
import com.security.seguridad.role.IRoleRepository;
import com.security.seguridad.role.Role;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminUserService {
	
	// es un servici de spring que nmaneja operaciones admn sobre usuarios 
	//la inyeccion permite listar usuarios y asignar roles

    private final ICuentaRepository cuentaRepository;
    private final IRoleRepository roleRepo;

    //indica que solo admin ejecuta este metodo spring verifica las authorities del usertdetails anted de la ejecucion 
    @PreAuthorize("hasRole('ADMIN')")
    public List<Cuenta> listAll() {
        return cuentaRepository.findAll(); // recupera usuarios de bd 
    }

    @PreAuthorize("hasRole('ADMIN')")
    // busca usuario cuenta por username 
    public Cuenta assignRole(String username) {

        Cuenta cuenta = cuentaRepository.findByUserName(username)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + username));
//busca rol roleadmin de bd
        Role role = roleRepo.findByName( ERole.ROLE_ADMIN)
                .orElseThrow(() -> new IllegalArgumentException("Rol Admin no encontrado: "    ));
//añade el rol al conjunto de roles y guarda actualizacion en bd 
        cuenta.getRoles().add(role);
        return cuentaRepository.save( cuenta);
    }
}