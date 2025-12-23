package com.security.seguridad.cuenta;

import java.util.HashSet;
import java.util.Set;

import com.security.app.entity.Usuario;
import com.security.seguridad.role.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="cuentas") // representa cuentas de usuario login 
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cuenta {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotBlank
	@Column(unique = true)
	private String userName;
	
	@NotBlank
	private String password;

	//relacion m a m en roles 
	
	@ManyToMany(fetch =  FetchType.EAGER, targetEntity = Role.class) //indica a que entidad esta relacionada
	@JoinTable(						//con este ya no es necesario referencecolumn
			name = "user_roles",
			joinColumns = @JoinColumn (name = "cuenta_id"), //id de cuenta
			inverseJoinColumns = @JoinColumn (name = "role_id") //id de role 
			
			)
	private Set<Role> roles =new HashSet<>();
	
	@OneToOne
	@JoinColumn(name = "usuario_id" )
	private Usuario usuario;
	
}
