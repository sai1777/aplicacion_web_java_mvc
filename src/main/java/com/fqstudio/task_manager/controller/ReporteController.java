package com.fqstudio.task_manager.controller;

import com.fqstudio.task_manager.repository.PersonaRepository;
import com.fqstudio.task_manager.service.ReporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReporteController {

    @Autowired
    private PersonaRepository personaRepository;

    @Autowired
    private ReporteService reporteService;

    @GetMapping("/reporte.pdf")
    public ResponseEntity<InputStreamResource> generarReporte() {
        var personas = personaRepository.findAll();
        var bis = reporteService.generarReporte(personas);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "inline; filename=personas.pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(bis));
    }
}