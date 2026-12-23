package com.thunderbird.generadorpjs.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.thunderbird.generadorpjs.dto.PersonajeForm;
import com.thunderbird.generadorpjs.model.Personaje;
import com.thunderbird.generadorpjs.service.CalculadoraCars;

@Controller
public class InicioController {

    private final CalculadoraCars calculadora;

    public InicioController(CalculadoraCars calculadora) {
        this.calculadora = calculadora;
    }

    // Mostrar el formulario
    @GetMapping("/")
    public String inicio(Model model) {

        model.addAttribute("personajeForm", new PersonajeForm());

        return "index";
    }

    // Recibir y procesar el formulario
    @PostMapping("/personajes")
    public String crearPersonaje(
            @ModelAttribute("personajeForm") PersonajeForm formulario,
            Model model) {

        try {

            Personaje personaje = new Personaje(
                    formulario.getNombre(),
                    formulario.getFisico(),
                    formulario.getPsiquico(),
                    formulario.getPoder(),
                    formulario.isConPoderes()
            );

            model.addAttribute("personaje", personaje);

            model.addAttribute("ataque",
                    calculadora.calcularAtaqueBase(personaje));

            model.addAttribute("defensa",
                    calculadora.calcularDefensaBase(personaje));

            model.addAttribute("movimiento",
                    calculadora.calcularMovimiento(personaje));

            model.addAttribute("puntosPoder",
                    calculadora.calcularPuntosPoder(personaje));

            return "resultado";

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());

            return "index";
        }
    }
}