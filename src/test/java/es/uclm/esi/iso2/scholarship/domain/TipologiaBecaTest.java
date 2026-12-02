package es.uclm.esi.iso2.scholarship.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import es.uclm.esi.iso2.scholarship.exceptions.DistanciaNegativaException;
import es.uclm.esi.iso2.scholarship.exceptions.GradoDiscapacidadFueraDeRangoException;
import es.uclm.esi.iso2.scholarship.exceptions.NotaFueraDeRangoException;
import es.uclm.esi.iso2.scholarship.exceptions.NumeroHermanosNegativoException;
import es.uclm.esi.iso2.scholarship.exceptions.RentasNegativasException;

/**
 * Pruebas unitarias parametrizadas para {@link TipologiaBeca#getTipologiaBeca(Estudiante)}
 * a partir de los 221 casos definidos en {@code casos_p2.csv}.
 */
class TipologiaBecaTest {

    private static final Map<String, Class<? extends Throwable>> EXCEPCIONES = Map.of(
            "IllegalArgumentException", IllegalArgumentException.class,
            "NotaFueraDeRangoException", NotaFueraDeRangoException.class,
            "GradoDiscapacidadFueraDeRangoException", GradoDiscapacidadFueraDeRangoException.class,
            "RentasNegativasException", RentasNegativasException.class,
            "DistanciaNegativaException", DistanciaNegativaException.class,
            "NumeroHermanosNegativoException", NumeroHermanosNegativoException.class
    );

    private TipologiaBeca tipologiaBeca;

    @BeforeEach
    void setUp() {
        tipologiaBeca = new TipologiaBeca();
    }

    @ParameterizedTest(name = "[{0}] {1} -> {7}")
    @CsvFileSource(resources = "/casos_p2.csv", numLinesToSkip = 1, nullValues = "NULL")
    void testGetTipologiaBeca(String conjunto, String id,
                              Double nota, Long renta, Long distancia,
                              Integer discapacidad, Integer hermanos,
                              String esperado) throws Exception {
        Estudiante estudiante = (nota == null)
                ? null
                : new Estudiante(nota, renta, distancia, discapacidad, hermanos);

        Class<? extends Throwable> excepcionEsperada = EXCEPCIONES.get(esperado);
        if (excepcionEsperada != null) {
            assertThrows(excepcionEsperada,
                    () -> tipologiaBeca.getTipologiaBeca(estudiante),
                    () -> conjunto + " " + id + " debería lanzar " + esperado);
        } else {
            Beca becaEsperada = Beca.valueOf(esperado);
            assertEquals(becaEsperada,
                    tipologiaBeca.getTipologiaBeca(estudiante),
                    () -> conjunto + " " + id + " debería devolver " + esperado);
        }
    }
}
