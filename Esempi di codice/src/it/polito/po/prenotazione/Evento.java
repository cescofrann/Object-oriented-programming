package it.polito.po.prenotazione;

// Dichiarando la classe evento come abstract non posso generarne oggetti
public abstract class Evento {
    private int oraInizio, minInizio, oraFine, minFine;

    Aula aula;

    public void setAula(Aula aula) {
        this.aula = aula;
    }

    public Evento(int oraInizio, int minInizio, int oraFine, int minFine) {
        this.oraInizio = oraInizio;
        this.minInizio = minInizio;
        this.oraFine = oraFine;
        this.minFine = minFine;
    }

    // un metodo abstract forza le figlie ad implementare il metodo
    public abstract String tipoEvento();
    
    // utilizzo il metodo abstract che sarà sicuramente sovrascritto dalle classi figlie, così da avere un output personalizzato per ogni sottoclasse
    public String toString(){
        return "["+tipoEvento()+"]" +oraInizio + ":" + minInizio + " - " + oraFine + ":" + minFine + " " + aula.getNome();
    }
}
