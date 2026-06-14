package it.polito.personale.comparebleOcomparetor;

import java.util.function.Consumer;

public class Studente implements Comparable<Studente>{
    private int matricola;
    private String nome;
    private int eta;

    
    public Studente(int matricola, String nome, int eta) {
        this.matricola = matricola;
        this.nome = nome;
        this.eta = eta;
    }

    @Override
    public int compareTo(Studente o) {
        return this.eta - o.eta;
    }

    public static void forEach(Studente studenti[], Consumer<Studente> c){
        for(Studente s:studenti){
            c.accept(s);
        }
    }





    @Override
    public String toString() {
        return "Studente [matricola=" + matricola + ", nome=" + nome + ", eta=" + eta + "]";
    }
    public int getMatricola() {
        return matricola;
    }
    public String getNome() {
        return nome;
    }
    public int getEta() {
        return eta;
    }
    public void incEta(){
        eta++;
    }

}
