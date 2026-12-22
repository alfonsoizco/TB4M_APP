
package com.thunderbird.generadorpjs.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonajeTest {

    @Test
    void debeCrearPersonajeSinPoderes() {

        Personaje personaje =
            new Personaje("John Carter", 6, 5, 0, false);

        assertEquals("John Carter", personaje.getNombre());
        assertEquals(6, personaje.getFisico());
        assertEquals(5, personaje.getPsiquico());
    }

    @Test
    void debeCrearPersonajeConPoderes() {

        Personaje personaje =
            new Personaje("Sarah Connor", 5, 4, 4, true);

        assertEquals(5, personaje.getFisico());
        assertEquals(4, personaje.getPsiquico());
        assertEquals(4, personaje.getPoder());
    }

    @Test
    void debeRechazarDistribucionIncorrecta() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Personaje("John", 9, 8, 0, false);
        });
    }

    @Test
    void debeRechazarNombreVacio() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Personaje("", 6, 5, 0, false);
        });
    }
}
