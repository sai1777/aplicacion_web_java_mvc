package com.fqstudio.task_manager.service;

import com.fqstudio.task_manager.model.Persona;
import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import org.springframework.stereotype.Service;

import java.awt.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ReporteService {

    public ByteArrayInputStream generarReporte(List<Persona> personas) {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            // Título
            Font tituloFont = new Font(Font.HELVETICA, 18, Font.BOLD, Color.BLUE);
            Paragraph titulo = new Paragraph("Reporte de Personas Registradas", tituloFont);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(20);
            document.add(titulo);

            // Tabla
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{1, 3, 4, 2});

            // Encabezados
            Font headFont = new Font(Font.HELVETICA, 12, Font.BOLD);
            String[] headers = {"ID", "Nombre", "Email", "Edad"};
            for (String h : headers) {
                PdfPCell cell = new PdfPCell(new Phrase(h, headFont));
                cell.setBackgroundColor(Color.LIGHT_GRAY);
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(cell);
            }

            // Filas
            for (Persona p : personas) {
                table.addCell(String.valueOf(p.getId()));
                table.addCell(p.getNombre());
                table.addCell(p.getEmail());
                table.addCell(String.valueOf(p.getEdad()));
            }

            document.add(table);
            document.close();
        } catch (DocumentException e) {
            throw new RuntimeException("Error al generar PDF", e);
        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}
