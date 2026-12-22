
package com.thunderbird.generadorpjs.service;

import com.thunderbird.generadorpjs.model.Personaje;
import org.springframework.stereotype.Service;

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
        return (personaje.getPoder() * 2)
                + personaje.getPsiquico()
                + (personaje.getFisico() / 2);
    }
}
