package es.uclm.esi.iso2.scholaship.domain;

public class TipologiaBeca {
    public Beca getTipologiaBeca(Estudiante estudiante) {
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
