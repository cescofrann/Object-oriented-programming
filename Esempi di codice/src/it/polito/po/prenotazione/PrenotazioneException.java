package it.polito.po.prenotazione;

public class PrenotazioneException extends Exception{
    public PrenotazioneException(){ //costruttore vuoto che richiama quello di exception
        super("Errore in prenotaIncontro");
    }

    public PrenotazioneException(String msg){ //costruttore con parametro stringa per implementare il messaggio di errore custom. (Questo è un esempio di overloading perché ho creato due metodi con lo stesso nome - in questo caso costruttori - che sono differenziati solo dai parametri)
        super(msg);
    }

}
