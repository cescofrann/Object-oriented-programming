package it.polito.po.prenotazione;

public class Aula {
    private String nome;
    private int numPosti;
    private Evento eventi[] = new Evento[10];

    private int numEventi = 0;
    
    public String getNome() {
        return nome;
    }
    
    public int getNumPosti() {
        return numPosti;
    }
    
    public Aula(String nome, int numPosti){
        this.nome = nome;
        this.numPosti = numPosti;
    }

    public void addEvento(Evento e){
        eventi[numEventi++] = e;
    }

    // Non restituisco semplicemente l'array eventi perché non mi interessa avere tutto ciò che è contenuto dentro gli oggetti "eventi" ma solo una stringa che li descrive
    public String[] getEventiPrenotati(){
        String[] eventiPrenotati = new String[numEventi];
        for(int i = 0; i < numEventi; i++){
            eventiPrenotati[i] = this.eventi[i].toString();
        }
        return eventiPrenotati; // viene restituito un vettore di stringhe che descrivono ogni evento
    }
}
