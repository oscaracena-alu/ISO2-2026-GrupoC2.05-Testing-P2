package es.uclm.esi.iso2.scholaship.domain;

import es.uclm.esi.iso2.scholaship.exceptions.DistanciaNegativaException;
import es.uclm.esi.iso2.scholaship.exceptions.GradoDiscapacidadFueraDeRangoException;
import es.uclm.esi.iso2.scholaship.exceptions.NotaFueraDeRangoException;
import es.uclm.esi.iso2.scholaship.exceptions.RentasNegativasException;

public class TipologiaBeca {
    public Beca getTipologiaBeca(Estudiante estudiante)
    throws NotaFueraDeRangoException, GradoDiscapacidadFueraDeRangoException,
    RentasNegativasException, DistanciaNegativaException{

        if (estudiante.getNotaMedia() < 0 || estudiante.getNotaMedia() > 10) throw new NotaFueraDeRangoException("La nota media debe estar entre 0 y 10");
        if (estudiante.getGradoDiscapacidad() < 0 || estudiante.getGradoDiscapacidad() > 100) throw new GradoDiscapacidadFueraDeRangoException("El grado de discapacidad debe estar entre 0 y 100");
        if (estudiante.getRentaFamiliar() < 0) throw new RentasNegativasException("La renta familiar debe ser positiva");
        if (estudiante.getRentaFamiliar() < 0) throw new DistanciaNegativaException("La distancia a la universidad debe ser positiva");

        if (estudiante.getNotaMedia() >= 8.5 && estudiante.getRentaFamiliar() < 30000){
            return Beca.Beca_de_Excelencia;
        } else if (estudiante.getNotaMedia() >= 6.5 && estudiante.getNotaMedia() <= 8.4 
                && estudiante.getRentaFamiliar() < 20000 && estudiante.getDistancia() > 50) {
                    return Beca.Beca_de_Residencia;
        } else if (estudiante.getNotaMedia() >= 5 && estudiante.getRentaFamiliar() < 15000 
                && estudiante.getNHermanos() >= 3) {
                    return Beca.Beca_de_Familia_Numerosa;
        } else if (estudiante.getGradoDiscapacidad() >= 33 && estudiante.getNotaMedia() >=5){
            return Beca.Beca_de_Inclusión;
        } else {
            return null;
        }
    }
}
