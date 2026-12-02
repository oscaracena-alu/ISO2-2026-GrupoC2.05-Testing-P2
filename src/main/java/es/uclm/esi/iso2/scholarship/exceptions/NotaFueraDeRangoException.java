package es.uclm.esi.iso2.scholarship.exceptions;

//Excepción que salta si la nota de un estudiante esta fuera del rango 0 a 10

public class NotaFueraDeRangoException extends Exception {

    public NotaFueraDeRangoException(String message) {
        super(message);
    }

}
