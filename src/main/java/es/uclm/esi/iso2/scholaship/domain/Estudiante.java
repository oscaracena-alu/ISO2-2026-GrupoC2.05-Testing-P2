package es.uclm.esi.iso2.scholaship.domain;

import es.uclm.esi.iso2.scholaship.exceptions.DistanciaNegativaException;
import es.uclm.esi.iso2.scholaship.exceptions.GradoDiscapacidadFueraDeRangoException;
import es.uclm.esi.iso2.scholaship.exceptions.NotaFueraDeRangoException;
import es.uclm.esi.iso2.scholaship.exceptions.RentasNegativasException;

public class Estudiante {

    private long notaMedia;        // Del 0 al 10
    private long rentaFamiliar;    // En euros
    private long distancia;        // Del domicilio al Campus, en km
    private int gradoDiscapacidad; // Del 0 al 100. En porcentaje.
    private int nHermanos;         // Número de hermanos

    // Constructor vacío
    public Estudiante() {
    }

    // Constructor con todos los parámetros
    public Estudiante(long notaMedia, long rentaFamiliar, long distancia,
                      int gradoDiscapacidad, int nHermanos) {
        this.notaMedia = notaMedia;
        this.rentaFamiliar = rentaFamiliar;
        this.distancia = distancia;
        this.gradoDiscapacidad = gradoDiscapacidad;
        this.nHermanos = nHermanos;
    }

    // Getters
    public long getNotaMedia() {
        return notaMedia;
    }

    public long getRentaFamiliar() {
        return rentaFamiliar;
    }

    public long getDistancia() {
        return distancia;
    }

    public int getGradoDiscapacidad() {
        return gradoDiscapacidad;
    }

    public int getNHermanos() {
        return nHermanos;
    }

    // Setters
    public void setNotaMedia(long notaMedia) {
        this.notaMedia = notaMedia;
    }

    public void setRentaFamiliar(long rentaFamiliar) {
        this.rentaFamiliar = rentaFamiliar;
    }

    public void setDistancia(long distancia) {
        this.distancia = distancia;
    }

    public void setGradoDiscapacidad(int gradoDiscapacidad) {
        this.gradoDiscapacidad = gradoDiscapacidad;
    }

    public void setNHermanos(int nHermanos) {
        this.nHermanos = nHermanos;
    }
}