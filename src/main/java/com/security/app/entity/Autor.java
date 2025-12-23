package com.security.app.entity;

import java.time.LocalDate;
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

public class Autor {
	@Id
    @SequenceGenerator(
        name = "autor_sequence",
        sequenceName = "autor_sequence",
        allocationSize = 1
    )
    @GeneratedValue(
        generator = "autor_sequence",
        strategy = GenerationType.SEQUENCE
    )
    private Long id; // <-- ID generado automáticamente no se pone en constructor porque duplca informacion
    private String nombre;
    private String nacionalidad;
    private LocalDate fechaNacimiento; //moderno para jpa año mes dia 
    
    
    @OneToMany(mappedBy = "autor")// indica que autor no tiene la llave foranea
    private List<Libro> libros;// mappedby se usa solo en relaciones bidireccionales 

	
	

}
