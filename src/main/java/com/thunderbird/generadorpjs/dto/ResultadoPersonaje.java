
package com.thunderbird.generadorpjs.dto;

import com.thunderbird.generadorpjs.model.Personaje;

public class ResultadoPersonaje {

    private final Personaje personaje;

    private final int ataque;
    private final int defensa;
    private final int movimiento;
    private final int puntosPoder;

    private final int bonificacionCombate;
    private final int habilidadesAccionFisica;
    private final String dadoDanioFisico;
    private final int habilidadesAccionPsiquica;

    private final int aspectosPositivos;
    private final int aspectosNegativos;
    private final int aspectosNeutros;

    public ResultadoPersonaje(
            Personaje personaje,
            int ataque,
            int defensa,
            int movimiento,
            int puntosPoder,
            int bonificacionCombate,
            int habilidadesAccionFisica,
            String dadoDanioFisico,
            int habilidadesAccionPsiquica,
            int aspectosPositivos,
            int aspectosNegativos,
            int aspectosNeutros) {

        this.personaje = personaje;
        this.ataque = ataque;
        this.defensa = defensa;
        this.movimiento = movimiento;
        this.puntosPoder = puntosPoder;
        this.bonificacionCombate = bonificacionCombate;
        this.habilidadesAccionFisica = habilidadesAccionFisica;
        this.dadoDanioFisico = dadoDanioFisico;
        this.habilidadesAccionPsiquica = habilidadesAccionPsiquica;
        this.aspectosPositivos = aspectosPositivos;
        this.aspectosNegativos = aspectosNegativos;
        this.aspectosNeutros = aspectosNeutros;
    }

    public Personaje getPersonaje() {
        return personaje;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public int getMovimiento() {
        return movimiento;
    }

    public int getPuntosPoder() {
        return puntosPoder;
    }

    public int getBonificacionCombate() {
        return bonificacionCombate;
    }

    public int getHabilidadesAccionFisica() {
        return habilidadesAccionFisica;
    }

    public String getDadoDanioFisico() {
        return dadoDanioFisico;
    }

    public int getHabilidadesAccionPsiquica() {
        return habilidadesAccionPsiquica;
    }

    public int getAspectosPositivos() {
        return aspectosPositivos;
    }

    public int getAspectosNegativos() {
        return aspectosNegativos;
    }

    public int getAspectosNeutros() {
        return aspectosNeutros;
    }
}
