package com.fqstudio.task_manager.controller;

import com.fqstudio.task_manager.model.Persona;
import com.fqstudio.task_manager.repository.PersonaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PersonaController {

    @Autowired
    private PersonaRepository personaRepository;

    @GetMapping("/")
    public String mostrarFormulario(Persona persona) {
        return "formulario";
    }

    @PostMapping("/procesar")
    public String procesar(@Valid Persona persona, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "formulario";
        }

        personaRepository.save(persona);
        model.addAttribute("persona", persona);
        model.addAttribute("esMayor", persona.getEdad() >= 18);
        return "resultado";
    }

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("personas", personaRepository.findAll());
        return "listado";
    }
}