
package com.thunderbird.generadorpjs.model;

public class Personaje {

    // Atributos privados e inmutables
    private final String nombre;
    private final int fisico;
    private final int psiquico;
    private final int poder;
    private final boolean conPoderes;

    // Constructor
    public Personaje(String nombre, int fisico,
                     int psiquico, int poder,
                     boolean conPoderes) {

        // Validar nombre
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                "El nombre es obligatorio");
        }

        // Validar características
        if (conPoderes) {

            if (fisico < 1 || fisico > 15 ||
                psiquico < 1 || psiquico > 15 ||
                poder < 1 || poder > 15) {

                throw new IllegalArgumentException(
                    "Las características deben estar entre 1 y 15");
            }

            if (fisico + psiquico + poder != 13) {
                throw new IllegalArgumentException(
                    "La suma de FIS, PSI y POD debe ser 13");
            }

        } else {

            if (fisico < 1 || fisico > 10 ||
                psiquico < 1 || psiquico > 10 ||
                poder != 0) {

                throw new IllegalArgumentException(
                    "Características no válidas para un juego sin poderes");
            }

            if (fisico + psiquico != 11) {
                throw new IllegalArgumentException(
                    "La suma de FIS y PSI debe ser 11");
            }
        }

        // Asignar valores después de validar
        this.nombre = nombre;
        this.fisico = fisico;
        this.psiquico = psiquico;
        this.poder = poder;
        this.conPoderes = conPoderes;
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
        return conPoderes;
    }
}
