
package com.thunderbird.generadorpjs.service;

import org.springframework.stereotype.Service;

import com.thunderbird.generadorpjs.dto.ResultadoPersonaje;
import com.thunderbird.generadorpjs.model.Personaje;

@Service
public class CalculadoraCars {

    // Ataque base: FIS / 2, redondeado hacia abajo
    public int calcularAtaqueBase(Personaje personaje) {
        return personaje.getFisico() / 2;
    }

    // Defensa base: PSI / 2, redondeado hacia arriba
    public int calcularDefensaBase(Personaje personaje) {
        return (personaje.getPsiquico() + 1) / 2;
    }

    // Movimiento: (FIS * 2) + PSI
    public int calcularMovimiento(Personaje personaje) {
        return (personaje.getFisico() * 2)
                + personaje.getPsiquico();
    }

    // Puntos de Poder: (POD * 2) + PSI + (FIS / 2)
    public int calcularPuntosPoder(Personaje personaje) {
        if (!personaje.tienePoderes()) {
            return 0;
        }

        return (personaje.getPoder() * 2)
                + personaje.getPsiquico()
                + (personaje.getFisico() / 2);
    }

    // Bonificación de Combate según FIS
    public int calcularBonificacionCombate(Personaje personaje) {
        int fisico = personaje.getFisico();

        if (fisico >= 11) return 3;
        if (fisico >= 9) return 2;
        if (fisico >= 6) return 1;

        return 0;
    }

    // Habilidades de Acción Física según FIS
    public int calcularHabilidadesAccionFisica(Personaje personaje) {
        int fisico = personaje.getFisico();

        if (fisico >= 9) return 5;
        if (fisico >= 3) return 4;

        return 2;
    }

    // Dado de Daño Físico según FIS
    public String calcularDadoDanioFisico(Personaje personaje) {
        int fisico = personaje.getFisico();

        if (fisico <= 3) return "N/A (0)";
        if (fisico <= 6) return "1d2";
        if (fisico <= 9) return "1d3";
        if (fisico <= 12) return "1d4";

        return "1d6";
    }

    // Habilidades de Acción Psíquica según PSI
    public int calcularHabilidadesAccionPsiquica(Personaje personaje) {
        int psiquico = personaje.getPsiquico();

        if (psiquico == 13) return 10;
        if (psiquico >= 10) return 9;
        if (psiquico >= 7) return 8;
        if (psiquico >= 4) return 6;
        if (psiquico >= 2) return 4;

        return 3;
    }

    // Aspectos positivos derivados de FIS y PSI
    public int calcularAspectosPositivos(Personaje personaje) {
        int aspectos = 0;

        if (personaje.getFisico() >= 6) {
            aspectos++;
        }

        if (personaje.getPsiquico() >= 6) {
            aspectos++;
        }

        return aspectos;
    }

    // Aspectos negativos derivados de FIS y PSI
    public int calcularAspectosNegativos(Personaje personaje) {
        int aspectos = 0;

        if (personaje.getFisico() <= 4) {
            aspectos++;
        }

        if (personaje.getPsiquico() <= 4) {
            aspectos++;
        }

        return aspectos;
    }

    // Todos los personajes tienen un aspecto neutro
    public int calcularAspectosNeutros(Personaje personaje) {
        return 1;
    }

    // Generar todos los resultados de un personaje
    public ResultadoPersonaje calcularResultados(Personaje personaje) {

        return new ResultadoPersonaje(
                personaje,
                calcularAtaqueBase(personaje),
                calcularDefensaBase(personaje),
                calcularMovimiento(personaje),
                calcularPuntosPoder(personaje),
                calcularBonificacionCombate(personaje),
                calcularHabilidadesAccionFisica(personaje),
                calcularDadoDanioFisico(personaje),
                calcularHabilidadesAccionPsiquica(personaje),
                calcularAspectosPositivos(personaje),
                calcularAspectosNegativos(personaje),
                calcularAspectosNeutros(personaje)
        );
    }

}
