package com.security.app.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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

public class Prestamo {
	@Id
    @SequenceGenerator(
        name = "prestamo_sequence",
        sequenceName = "prestamo_sequence",
        allocationSize = 1
    )
    @GeneratedValue(
        generator = "prestamo_sequence",
        strategy = GenerationType.SEQUENCE
    )
	private Long id;
	//private String usuario;  eliminarlo para poder tener mi atributo Usuario usuario;
	private LocalDate fechaPrestamo;
	private LocalDate fechaDevolucion;
	private boolean devuelto;
	
	@ManyToOne
	@JoinColumn(name = "usuario_id",referencedColumnName = "idUsuario")
	private Usuario usuario;
	
	@ManyToOne
	@JoinColumn(name = "libro_id", referencedColumnName = "id")
	private Libro libro;
	
}
