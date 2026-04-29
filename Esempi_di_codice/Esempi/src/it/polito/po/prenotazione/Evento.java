package it.polito.po.prenotazione;

import it.polito.po.json.Jsonable;

// Dichiarando la classe evento come abstract non posso generarne oggetti
public abstract class Evento implements Jsonable, Comparable {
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

    @Override
    public String toJson(){
        return "{ \"tipo\" : \"" +tipoEvento()+"\", \"aula\" : \"" + aula.getNome() + "\"";
    }

    // Il metodo compareTo è necessario implementarlo perché richiesto dall'interfaccia Comparable. Permette l'utilizzo del metodo statico sort per gli array
    @Override
    public int compareTo(Object o){
        if(o instanceof Evento e){
            int diffOra = this.oraInizio - e.oraInizio;
            if(diffOra != 0) return diffOra;
            return this.minInizio - e.minInizio;
        }
        return -1;

        /* Deve restituire un numero:
            <0 se this avviene prima del paramentro
            >0 se this avviene dopo il parametro
            0  se this avviene in contemporanea al paramentro
         */
    }
}
