package es.uclm.esi.iso2.scholarship.domain;

public class Estudiante {

    private double notaMedia;      // Del 0 al 10
    private long rentaFamiliar;    // En euros
    private long distancia;        // Del domicilio al Campus, en km
    private int gradoDiscapacidad; // Del 0 al 100. En porcentaje.
    private int nHermanos;         // Número de hermanos

    // Constructor vacío
    public Estudiante() {
    }

    // Constructor con todos los parámetros
    public Estudiante(double notaMedia, long rentaFamiliar, long distancia,
                      int gradoDiscapacidad, int nHermanos) {
        this.notaMedia = notaMedia;
        this.rentaFamiliar = rentaFamiliar;
        this.distancia = distancia;
        this.gradoDiscapacidad = gradoDiscapacidad;
        this.nHermanos = nHermanos;
    }

    // Getters
    public double getNotaMedia() {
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
    public void setNotaMedia(double notaMedia) {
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