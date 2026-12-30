
package com.thunderbird.generadorpjs.model;

public class Personaje {

    // Atributos privados e inmutables
    private final String nombre;
    private final int fisico;
    private final int psiquico;
    private final int poder;

    // Constructor
    public Personaje(String nombre, int fisico,
                     int psiquico, int poder) {

        // Validar nombre
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                "El nombre es obligatorio");
        }

        // Validar características de Thunderbird
        if (fisico < 1 || fisico > 15 ||
            psiquico < 1 || psiquico > 15 ||
            poder < 0 || poder > 15) {

            throw new IllegalArgumentException(
                "FIS y PSI deben estar entre 1 y 15, y POD entre 0 y 15");
        }

        // Validar distribución de puntos
        if (fisico + psiquico + poder != 13) {
            throw new IllegalArgumentException(
                "La suma de FIS, PSI y POD debe ser 13");
        }

        // Asignar valores después de validar
        this.nombre = nombre;
        this.fisico = fisico;
        this.psiquico = psiquico;
        this.poder = poder;
    }

    // Métodos de consulta (getters)
    public String getNombre() {
        return nombre;
    }

    public int getFisico() {
        return fisico;
    }

    public int getPsiquico() {
        return psiquico;
    }

    public int getPoder() {
        return poder;
    }

    public boolean tienePoderes() {
        return poder > 0;
    }
}
