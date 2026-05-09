package com.mobyapp.segunda_evaluacion.model;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;
public class PartidoPoliticoTest {

    @Test
    void createPartidoPoliticoWithAllArgs() {

        PartidoPolitico partido = new PartidoPolitico(
                1L,
                "Partido de Libertad",
                "PL"
        );

        assertNotNull(partido);
        assertEquals(1L, partido.getId());
        assertEquals("Partido de Libertad", partido.getNombre());
        assertEquals("PL", partido.getSigla());
    }

    @Test
    void createPartidoPoliticoWithNoArgs() {

        PartidoPolitico partido = new PartidoPolitico();

        partido.setId(2L);
        partido.setNombre("Partido de Argentina");
        partido.setSigla("PA");

        assertEquals(2L, partido.getId());
        assertEquals("Partido de Argentina", partido.getNombre());
        assertEquals("PA", partido.getSigla());
    }

    @Test
    void initializeIdAsNull() {

        PartidoPolitico partido = new PartidoPolitico();

        assertNull(partido.getId());
    }
}