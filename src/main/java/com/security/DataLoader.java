package com.security;

import java.util.HashSet;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.security.app.entity.Usuario;
import com.security.app.repository.IUsuarioRepository;
import com.security.seguridad.cuenta.Cuenta;
import com.security.seguridad.cuenta.ICuentaRepository;
import com.security.seguridad.role.ERole;
import com.security.seguridad.role.IRoleRepository;
import com.security.seguridad.role.Role;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final IRoleRepository roleRepository;
    private final ICuentaRepository cuentaRepository;
    private final IUsuarioRepository usuarioRepository;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {

        // 1️⃣ Crear roles si no existen
        crearRolSiNoExiste(ERole.ROLE_ADMIN);
        crearRolSiNoExiste(ERole.ROLE_BIBLIOTECARIO);
        crearRolSiNoExiste(ERole.ROLE_USER);

        // 2️⃣ Crear administrador por defecto si no existe
        crearAdminPorDefecto();
        crearBibliotecarioPorDefecto();

        System.out.println("✔ DataLoader ejecutado correctamente");
    }

    private void crearRolSiNoExiste(ERole eRole) {
        if (!roleRepository.existsByName(eRole)) {
            Role role = new Role();
            role.setName(eRole);
            roleRepository.save(role);
            System.out.println("→ Rol creado: " + eRole);
        }
    }

    private void crearAdminPorDefecto() {

        String adminUsername = "admin";
        String adminEmail = "admin@admin.com";

        // Verificar si el admin ya existe por username
        if (cuentaRepository.findByUserName(adminUsername).isPresent()) {
            System.out.println("✔ Administrador ya existe, no se crea.");
            return;
        }

        // Verificar si existe usuario con mismo correo
        if (usuarioRepository.findByCorreo(adminEmail).isPresent()) {
            System.out.println("✔ Usuario administrador ya existe por email.");
            return;
        }
        //insertamos rol biblio

        // Crear Usuario (tabla usuario)
        Usuario usuario = new Usuario();
        usuario.setNombre("Administrador");
        usuario.setCorreo(adminEmail);
        usuario.setTelefono("0000000000");
        usuarioRepository.save(usuario);

        // Obtener rol admin
        Role rolAdmin = roleRepository.findByName(ERole.ROLE_ADMIN)
                .orElseThrow(() -> new RuntimeException("ROLE_ADMIN no encontrado"));

        // Crear Cuenta (tabla cuenta) inicializando roles correctamente
        Cuenta cuenta = Cuenta.builder()
                .userName(adminUsername)
                .password(encoder.encode("admin123"))
                .usuario(usuario)
                .roles(new HashSet<>()) // 🔹 Inicializa roles para evitar NullPointerException
                .build();

        cuenta.getRoles().add(rolAdmin); // Agregar rol admin

        cuentaRepository.save(cuenta);

        System.out.println("✔ Administrador creado:");
        System.out.println("   • username: " + adminUsername);
        System.out.println("   • password: admin123");
    }
    //insertamos rol bibliotecario
    private void crearBibliotecarioPorDefecto() {
    	String bibliotecarioName = "bibliotecario";
    	String bibliotecarioEmail= "bibliotecario@bibliotecario.com";
    	
    	if(cuentaRepository.findByUserName(bibliotecarioName).isPresent()) {
    		System.out.println("bibliotecario ya existe");
    		return;
    	}
    	 if (usuarioRepository.findByCorreo(bibliotecarioEmail).isPresent()) {
             System.out.println("✔ Usuario bibliotecario ya existe por email.");
             return;
    	
    }
    	// Crear Usuario (tabla usuario)
         Usuario usuario = new Usuario();
         usuario.setNombre("Bibliotecario");
         usuario.setCorreo(bibliotecarioEmail);
         usuario.setTelefono("0000000000");
         usuarioRepository.save(usuario);

         // Obtener rol b
         Role rolBibliotecario = roleRepository.findByName(ERole.ROLE_BIBLIOTECARIO)
                 .orElseThrow(() -> new RuntimeException("ROLE_BIBLIOTECARIO no encontrado"));

         // Crear Cuenta (tabla cuenta) inicializando roles correctamente
         Cuenta cuenta = Cuenta.builder()
                 .userName(bibliotecarioName)
                 .password(encoder.encode("bibliotecario123"))
                 .usuario(usuario)
                 .roles(new HashSet<>()) // 🔹 Inicializa roles para evitar NullPointerException
                 .build();

         cuenta.getRoles().add(rolBibliotecario); // Agregar rol admin

         cuentaRepository.save(cuenta);

         System.out.println("✔ Administrador creado:");
         System.out.println("   • username: " + bibliotecarioName);
         System.out.println("   • password: bibliotecario123");
     }
    	 
    }
