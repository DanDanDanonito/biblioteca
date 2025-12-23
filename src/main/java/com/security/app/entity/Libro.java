package com.security.app.entity;


import jakarta.persistence.Column;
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

public class Libro {

	 @Id
	    @SequenceGenerator(
	        name = "libro_sequence",
	        sequenceName = "libro_sequence",
	        allocationSize = 1
	    )
	    @GeneratedValue(
	        generator = "libro_sequence",
	        strategy = GenerationType.SEQUENCE
	    )
	    private Long id;
	    
	    private String titulo;
	    private String isbn;

	    // Mapeamos la columna "año_publicacion" de la base pero el atributo se llama sin ñ
	    @Column(name = "año_publicacion")
	    private Long anioPublicacion;

	    @ManyToOne
	    @JoinColumn(name = "autor_id", referencedColumnName = "id")
	    
	    private Autor autor;

	    @ManyToOne()
	    @JoinColumn(name = "categoria_id", referencedColumnName = "id")
	    
	    private Categoria categoria;
}
