
package com.thunderbird.generadorpjs.service;

import com.thunderbird.generadorpjs.model.Personaje;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraCarsTest {

    private final CalculadoraCars calculadora =
            new CalculadoraCars();

    @Test
    void debeCalcularValoresDePersonajeSinPoderes() {

        Personaje john =
                new Personaje("John Carter", 6, 5, 0, false);

        assertEquals(3, calculadora.calcularAtaqueBase(john));
        assertEquals(3, calculadora.calcularDefensaBase(john));
        assertEquals(17, calculadora.calcularMovimiento(john));
        assertEquals(8, calculadora.calcularPuntosPoder(john));
    }

    @Test
    void debeCalcularValoresDePersonajeConPoderes() {

        Personaje sarah =
                new Personaje("Sarah Connor", 5, 4, 4, true);

        assertEquals(2, calculadora.calcularAtaqueBase(sarah));
        assertEquals(2, calculadora.calcularDefensaBase(sarah));
        assertEquals(14, calculadora.calcularMovimiento(sarah));
        assertEquals(14, calculadora.calcularPuntosPoder(sarah));
    }
}
