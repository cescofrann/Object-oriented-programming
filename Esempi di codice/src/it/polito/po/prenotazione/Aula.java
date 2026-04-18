package it.polito.po.prenotazione;

import java.util.Arrays;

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
        //Ordiniamo gli eventi prima di stamparli. Ogni oggetto che vuole utilizzare il metodo statico sort deve implementare l'interfaccia "Comparable" e definire il proprio metodo compareTo
        Arrays.sort(eventi, 0,numEventi); //facciamo l'ordinamento tra primo elemento (incluso) e ultimo elemento escluso
        String[] eventiPrenotati = new String[numEventi];
        for(int i = 0; i < numEventi; i++){
            eventiPrenotati[i] = this.eventi[i].toString();
        }
        return eventiPrenotati; // viene restituito un vettore di stringhe che descrivono ogni evento
    }
}
