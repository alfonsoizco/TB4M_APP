
package com.thunderbird.generadorpjs.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import com.thunderbird.generadorpjs.model.Personaje;

class CalculadoraCarsTest {

    private final CalculadoraCars calculadora =
            new CalculadoraCars();

    @Test
    void debeCalcularValoresDePersonajeSinPoderes() {

        Personaje john =
                new Personaje("John Carter", 7, 6, 0);

        assertEquals(3, calculadora.calcularAtaqueBase(john));
        assertEquals(3, calculadora.calcularDefensaBase(john));
        assertEquals(20, calculadora.calcularMovimiento(john));
        assertEquals(0, calculadora.calcularPuntosPoder(john));
    }

    @Test
    void debeCalcularValoresDePersonajeConPoderes() {

        Personaje sarah =
                new Personaje("Sarah Connor", 5, 4, 4);

        assertEquals(2, calculadora.calcularAtaqueBase(sarah));
        assertEquals(2, calculadora.calcularDefensaBase(sarah));
        assertEquals(14, calculadora.calcularMovimiento(sarah));
        assertEquals(14, calculadora.calcularPuntosPoder(sarah));
    }

    @Test
    void debeCalcularBonificacionCombateYHabilidadesFisicas() {
    
        Personaje personaje = new Personaje("Prueba", 11, 2, 0);
        assertEquals(3,
                calculadora.calcularBonificacionCombate(personaje));
        assertEquals(5,
                calculadora.calcularHabilidadesAccionFisica(personaje));
    
        Personaje personajeDano = new Personaje("Prueba", 12, 1, 0);
        assertEquals("1d4",
                calculadora.calcularDadoDanioFisico(personajeDano));
    }
    
    @Test
    void debeCalcularHabilidadesPsiquicas() {
        Personaje personaje = new Personaje("Prueba", 7, 6, 0);
    
        assertEquals(6, calculadora.calcularHabilidadesAccionPsiquica(personaje));
    }
    
    @Test
    void debeCalcularAspectos() {
        Personaje personaje = new Personaje("Prueba", 7, 6, 0);
    
        assertEquals(2, calculadora.calcularAspectosPositivos(personaje));
        assertEquals(0, calculadora.calcularAspectosNegativos(personaje));
        assertEquals(1, calculadora.calcularAspectosNeutros(personaje));
    }

    @Test
    void debeGenerarTodosLosResultadosDelPersonaje() {
    
        Personaje personaje = new Personaje("John", 7, 6, 0);
    
        var resultado = calculadora.calcularResultados(personaje);
    
        assertEquals("John", resultado.getPersonaje().getNombre());
        assertEquals(3, resultado.getAtaque());
        assertEquals(3, resultado.getDefensa());
        assertEquals(20, resultado.getMovimiento());
        assertEquals(0, resultado.getPuntosPoder());
    
        assertEquals(1, resultado.getBonificacionCombate());
        assertEquals(4, resultado.getHabilidadesAccionFisica());
        assertEquals("1d3", resultado.getDadoDanioFisico());
        assertEquals(6, resultado.getHabilidadesAccionPsiquica());
    
        assertEquals(2, resultado.getAspectosPositivos());
        assertEquals(0, resultado.getAspectosNegativos());
        assertEquals(1, resultado.getAspectosNeutros());
    }

}
