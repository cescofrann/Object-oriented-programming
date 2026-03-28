package it.polito.prenotazione;

public class Aula {
    private String nome;
    private int numPosti;

    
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
}
