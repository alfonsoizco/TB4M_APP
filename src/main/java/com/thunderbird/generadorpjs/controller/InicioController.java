
package com.thunderbird.generadorpjs.controller;

import com.thunderbird.generadorpjs.model.Personaje;
import com.thunderbird.generadorpjs.service.CalculadoraCars;
import com.thunderbird.generadorpjs.dto.PersonajeForm;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    private final CalculadoraCars calculadora;

    // Inyección de dependencias por constructor
    public InicioController(CalculadoraCars calculadora) {
        this.calculadora = calculadora;
    }

    @GetMapping("/")
    public String inicio(Model model) {

        Personaje john =
                new Personaje("John Carter", 6, 5, 0, false);

        model.addAttribute("personajeForm", new PersonajeForm());
        
        model.addAttribute("personaje", john);

        model.addAttribute("ataque",
                calculadora.calcularAtaqueBase(john));

        model.addAttribute("defensa",
                calculadora.calcularDefensaBase(john));

        model.addAttribute("movimiento",
                calculadora.calcularMovimiento(john));

        model.addAttribute("puntosPoder",
                calculadora.calcularPuntosPoder(john));

        return "index";
    }
}