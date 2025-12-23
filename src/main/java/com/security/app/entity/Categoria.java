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

public class Categoria {
	@Id
	@SequenceGenerator(
			name = "categoria_sequence",
		sequenceName = "categoria_sequence",
		allocationSize = 1
		)
	@GeneratedValue(
			generator = "categoria_sequence",
			strategy = GenerationType.SEQUENCE
			)
	private Long id;
	
	private String nombre;
	private String descripcion;
	
	
	//mappedby para indicar quien tiene la llave e idicar bidireccion  y one to many una categoria muchos libros
	@OneToMany( mappedBy = "categoria")
	private List<Libro> libros;
	
}
