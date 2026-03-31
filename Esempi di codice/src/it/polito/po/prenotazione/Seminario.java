package it.polito.po.prenotazione;

public class Seminario extends Evento{
    private String titolo;

    public Seminario(int oraInizio, int minInizio, int oraFine, int minFine, String titolo) {
        super(oraInizio, minInizio, oraFine, minFine); // il metodo super all'interno di un costruttore richiama il costruttore del padre (superclasse). Costruisce la parte di "incontoro" che dipende da "Evento"

        // inizzializzazioni specifiche di incontro
        this.titolo = titolo;
    }

    // questo è un override del metodo nella classe padre per indicare un comportamento specifico
    @Override
    public String toString(){
        return super.toString() + " " + titolo; // super. permette di utilizzare i metodi pubblici della classe padre 
    }

    @Override
    public String tipoEvento(){
        return "Seminario";
    }
}
