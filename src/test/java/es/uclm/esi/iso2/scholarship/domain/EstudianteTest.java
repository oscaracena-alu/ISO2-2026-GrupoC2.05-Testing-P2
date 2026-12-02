package es.uclm.esi.iso2.scholarship.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias de acceso y mutación para la entidad {@link Estudiante} (UP2).
 */
class EstudianteTest {

    @Test
    void testConstructorVacioYSetters() {
        Estudiante estudiante = new Estudiante();
        estudiante.setNotaMedia(8.75);
        estudiante.setRentaFamiliar(18500L);
        estudiante.setDistancia(75L);
        estudiante.setGradoDiscapacidad(40);
        estudiante.setNHermanos(2);

        assertEquals(8.75, estudiante.getNotaMedia());
        assertEquals(18500L, estudiante.getRentaFamiliar());
        assertEquals(75L, estudiante.getDistancia());
        assertEquals(40, estudiante.getGradoDiscapacidad());
        assertEquals(2, estudiante.getNHermanos());
    }

    @Test
    void testConstructorCompletoYGetters() {
        Estudiante estudiante = new Estudiante(6.5, 12000L, 51L, 0, 3);

        assertEquals(6.5, estudiante.getNotaMedia());
        assertEquals(12000L, estudiante.getRentaFamiliar());
        assertEquals(51L, estudiante.getDistancia());
        assertEquals(0, estudiante.getGradoDiscapacidad());
        assertEquals(3, estudiante.getNHermanos());
    }
}
