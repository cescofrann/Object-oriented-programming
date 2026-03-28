package it.polito.prenotazione;

public class Evento {
    private int oraInizio, minInizio, oraFine, minFine;

    public Evento(int oraInizio, int minInizio, int oraFine, int minFine) {
        this.oraInizio = oraInizio;
        this.minInizio = minInizio;
        this.oraFine = oraFine;
        this.minFine = minFine;
    }

    public String toString(){
        return oraInizio + ":" + minInizio + " - " + oraFine + ":" + minFine;
    }
}
