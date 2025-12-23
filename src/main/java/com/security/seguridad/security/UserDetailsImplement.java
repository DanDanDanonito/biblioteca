package com.security.seguridad.security;

import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.security.seguridad.cuenta.Cuenta;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
 		//cuenta=usuario trqduce la informacion que recibe 
public class UserDetailsImplement implements UserDetails {

	private Long id;
	private String userName;
	private String password;
	private Collection<? extends GrantedAuthority> authorities;
	
	
	//metodo static  que transforma la entidad cuenta a un userdetails implement
	// convierte la cuenta en un objeto que pueda usar spring obtiene roles de cuenta.getroles() y convierte en simplegrantedauthority y los asigna a authorities
	public static UserDetailsImplement build (Cuenta cuenta) {
		
		//obetenr roles de la cuenta
		Collection<? extends GrantedAuthority> authorities= cuenta.getRoles() //en authoroties se guarda la lista de permisos 
				.stream()
				.map( role -> new SimpleGrantedAuthority(role.getName().name())) //simple es para trasnformarlos 
				.collect(Collectors.toSet());
		
		return new UserDetailsImplement( //transforma la informacion para usarlo despues
				cuenta.getId(),
				cuenta.getUserName(),
				cuenta.getPassword(),
				authorities
				
				);
				
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
}
