package it.polito.po.prenotazione;

public class Incontro extends Evento{
    
    public Incontro(int oraInizio, int minInizio, int oraFine, int minFine) {
        super(oraInizio, minInizio, oraFine, minFine); // il metodo super all'interno di un costruttore richiama il costruttore del padre (superclasse). Costruisce la parte di "incontoro" che dipende da "Evento"

        // inizzializzazioni specifiche di incontro
    }

    @Override
    public String tipoEvento() {
        return "Incontro";    
    }
}
