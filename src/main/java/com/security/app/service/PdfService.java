package com.security.app.service;

import com.security.app.entity.Libro;
import com.security.app.repository.ILibroRepository;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class PdfService {

    @Autowired
    private ILibroRepository libroRepository;  // Asegúrate de tener un repositorio para obtener los libros

    // Generar PDF con tabla
    public byte[] generatePdfWithBooks() throws DocumentException, IOException {
        // Obtener la lista de libros desde el repositorio
        List<Libro> libros = libroRepository.findAll();  // Si no tienes un repositorio, usa un mock de libros

        // Crear un documento PDF
        Document document = new Document();

        // Usamos ByteArrayOutputStream para escribir el archivo en memoria
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        // Crear el escritor de PDF
        PdfWriter.getInstance(document, byteArrayOutputStream);

        // Abrimos el documento
        document.open();

        // Crear una tabla con 3 columnas (una para Título, Autor y Categoría)
        PdfPTable table = new PdfPTable(4);  // 3 columnas para Título, Autor y Categoría

        // Establecer los encabezados de la tabla
        table.addCell("Id");
        table.addCell("Titulo");
        table.addCell("Autor");
        table.addCell("Categoría");

        // Añadir los datos de cada libro en la tabla
        for (Libro libro : libros) {
            table.addCell(String.valueOf(libro.getId()));
            table.addCell(libro.getTitulo());
            table.addCell(libro.getAutor().getNombre());
            table.addCell(libro.getCategoria().getNombre());
        }

        // Agregar la tabla al documento
        document.add(table);

        // Cerramos el documento
        document.close();

        // Devolvemos el contenido del PDF como un array de bytes
        return byteArrayOutputStream.toByteArray();
    }
}
