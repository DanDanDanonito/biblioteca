package com.security.seguridad.security;

import org.springframework.stereotype.Service;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.security.seguridad.cuenta.ICuentaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JpaUserDetailsService implements UserDetailsService {
  private final ICuentaRepository cuentaRepository; // servico de spring que implementa userdetails 
  //su trabajo es cargar usuario desde bd cuando hacen login o jwt se valida y spring obtiene username password y roles 

  @Override//cargar datos por usename
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	  // busca en la tabla cuentas un usario con el username del logiin o token si no esta lanza usernnotfoundexception
	  var user = cuentaRepository.findByUserName(username).orElseThrow(() -> new UsernameNotFoundException("No existe: " + username));
	  //convertir roles a authorities user.getroles() devuelve un set<role>
	  //para cada role obtiene un r.getNAme().name()
	    var authorities = user.getRoles().stream().map(r -> new SimpleGrantedAuthority(r.getName().name())).toList();
	   // contruir el userdetails implementacion estandar de userdetails de spring, asigna username password y authorities (los reols convertidos)
	    return User.withUsername(user.getUserName())
	        .password(user.getPassword())
	        .authorities(authorities.toArray(new GrantedAuthority[0]))
	        .build();
	  }
}