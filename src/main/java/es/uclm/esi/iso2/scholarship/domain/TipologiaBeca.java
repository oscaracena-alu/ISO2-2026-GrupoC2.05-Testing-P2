package es.uclm.esi.iso2.scholarship.domain;

import es.uclm.esi.iso2.scholarship.exceptions.DistanciaNegativaException;
import es.uclm.esi.iso2.scholarship.exceptions.GradoDiscapacidadFueraDeRangoException;
import es.uclm.esi.iso2.scholarship.exceptions.NotaFueraDeRangoException;
import es.uclm.esi.iso2.scholarship.exceptions.NumeroHermanosNegativoException;
import es.uclm.esi.iso2.scholarship.exceptions.RentasNegativasException;

public class TipologiaBeca {
    public Beca getTipologiaBeca(Estudiante estudiante)
            throws NotaFueraDeRangoException, GradoDiscapacidadFueraDeRangoException,
            RentasNegativasException, DistanciaNegativaException,
            NumeroHermanosNegativoException {

        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo");
        }

        double nota = estudiante.getNotaMedia();
        long renta = estudiante.getRentaFamiliar();
        long dist = estudiante.getDistancia();
        int disc = estudiante.getGradoDiscapacidad();
        int herm = estudiante.getNHermanos();

        if (Double.isNaN(nota) || nota < 0 || nota > 10) {
            throw new NotaFueraDeRangoException("La nota media debe estar entre 0 y 10");
        }
        if (disc < 0 || disc > 100) {
            throw new GradoDiscapacidadFueraDeRangoException("El grado de discapacidad debe estar entre 0 y 100");
        }
        if (renta < 0) {
            throw new RentasNegativasException("La renta familiar debe ser positiva");
        }
        if (dist < 0) {
            throw new DistanciaNegativaException("La distancia a la universidad debe ser positiva");
        }
        if (herm < 0) {
            throw new NumeroHermanosNegativoException("El número de hermanos no puede ser negativo");
        }

        if (nota >= 8.5 && renta < 30000) {
            return Beca.Beca_de_Excelencia;
        } else if (nota >= 6.5 && nota < 8.5 && renta < 20000 && dist > 50) {
            return Beca.Beca_de_Residencia;
        } else if (nota >= 5.0 && renta < 15000 && herm >= 3) {
            return Beca.Beca_de_Familia_Numerosa;
        } else if (disc >= 33 && nota >= 5.0) {
            return Beca.Beca_de_Inclusión;
        } else {
            return Beca.SIN_BECA;
        }
    }
}
