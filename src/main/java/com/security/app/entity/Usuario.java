package com.security.app.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Entity
@Data
@AllArgsConstructor
@Getter
@NoArgsConstructor

public class Usuario {


	@Id
	@SequenceGenerator(
			name = "usuario_sequence",
			sequenceName = "usuario_sequence",
			allocationSize = 1
			)
	@GeneratedValue(
			generator = "usuario_sequence",
			strategy = GenerationType.SEQUENCE
			)
	private Long idUsuario;
	private String nombre;
	private String correo;
	private String telefono;
	
	
	//relacion uno a muchos usuario tiene muchos prestamos
	
	@OneToMany (mappedBy = "usuario") //igual indica que usuario no tiene llave forranea, dueño prestamo
	private List<Prestamo> prestamos;
	
	
}
