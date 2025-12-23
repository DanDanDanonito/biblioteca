package com.security.app.controller;

import com.security.app.service.PdfService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class PdfController {

    private final PdfService pdfService;

    public PdfController(PdfService pdfService) {
        this.pdfService = pdfService;
    }

    // Endpoint para generar y descargar el PDF
    @GetMapping("/download-books-pdf")
    public ResponseEntity<byte[]> downloadBooksPdf() throws IOException {
        // Generar el PDF con la lista de libros, autores y categorías
        byte[] pdfContent = pdfService.generatePdfWithBooks();

        // Configurar los encabezados para que el navegador lo trate como un archivo PDF
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=libros.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfContent);
    }
}
