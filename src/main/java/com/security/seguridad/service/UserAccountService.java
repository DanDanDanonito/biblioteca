package com.security.seguridad.service;


import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.security.app.dto.UsuarioDto;
import com.security.app.entity.Usuario;
import com.security.app.exceptions.NotFoundException;
import com.security.app.mapper.UsuarioMapper;
import com.security.app.repository.IUsuarioRepository;
import com.security.app.service.UsuarioServiceImp;
import com.security.seguridad.cuenta.Cuenta;
import com.security.seguridad.cuenta.ICuentaRepository;
import com.security.seguridad.dto.RequestsResponses.RegisterRequest;
import com.security.seguridad.role.ERole;
import com.security.seguridad.role.IRoleRepository;
import com.security.seguridad.role.Role;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserAccountService {
	//servicio que crea cuentas de usuario con dependencias 

    private final ICuentaRepository cuentaRepository;
    private final IRoleRepository roleRepo;
    private final PasswordEncoder encoder;
    private final UsuarioServiceImp usuarioServiceImp;
    private  UsuarioMapper mapper;
    private final IUsuarioRepository iUsuarioRepository;

    
    //verificaque el username no existe que el email no existe y si alguno existe lanza expecion 
    public Cuenta register(RegisterRequest dto) {
        cuentaRepository.findByUserName(dto.username()).ifPresent(u -> {
            throw new IllegalArgumentException("Username en uso");
            
        });
        iUsuarioRepository.findByCorreo(dto.email()).ifPresent(u -> {
            throw new IllegalArgumentException("Email en uso");
        });

        
        // Asegurar que exista ROLE_USER
        Role userRole = roleRepo.findByName(ERole.ROLE_USER)
                .orElseThrow(() -> new NotFoundException("Role user no encontrado")
                    );
        
        //crea un dto usuario y lo guarda en servicio userviceimp separa la informacion personal del usuario en la cuenta de acceso 
        UsuarioDto dto2= new UsuarioDto(null, dto.nombre(), dto.email(), dto.telefono());
        Usuario usuario= usuarioServiceImp.save(dto2);
        //crea la cuenta usuario y asi¿ocia username roles password y usuario 
        Cuenta cuenta=Cuenta.builder()
        		.userName(dto.username())
        		.roles(Set.of(userRole))
        		.password(encoder.encode(dto.password()))
        		.usuario(usuario)
        		.build();
      

        // guarda la cuenta en bd y devuelve la cuenta creada 
        return cuentaRepository.save(cuenta);
    }
}
