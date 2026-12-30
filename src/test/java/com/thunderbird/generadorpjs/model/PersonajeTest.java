
package com.thunderbird.generadorpjs.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class PersonajeTest {

    @Test
    void debeCrearPersonajeSinPoderes() {

        Personaje personaje =
            new Personaje("John Carter", 7, 6, 0);

        assertEquals("John Carter", personaje.getNombre());
        assertEquals(7, personaje.getFisico());
        assertEquals(6, personaje.getPsiquico());
        assertEquals(0, personaje.getPoder());

        assertFalse(personaje.tienePoderes());
    }

    @Test
    void debeCrearPersonajeConPoderes() {

        Personaje personaje =
            new Personaje("Sarah Connor", 5, 4, 4);

        assertEquals(5, personaje.getFisico());
        assertEquals(4, personaje.getPsiquico());
        assertEquals(4, personaje.getPoder());

        assertTrue(personaje.tienePoderes());
    }

    @Test
    void debeRechazarDistribucionIncorrecta() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Personaje("John", 6, 4, 0);
        });
    }

    @Test
    void debeRechazarCaracteristicasFueraDeRango() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Personaje("John", 16, 1, -4);
        });
    }

    @Test
    void debeRechazarNombreVacio() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Personaje("", 7, 6, 0);
        });
    }
}
