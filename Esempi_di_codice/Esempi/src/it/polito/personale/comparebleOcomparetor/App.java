package it.polito.personale.comparebleOcomparetor;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Consumer;

public class App {
    public static void main(String[] args) {
        Studente s[] = { (new Studente(143, "Mattia", 23)),
                new Studente(6432, "Mattia", 20),
                new Studente(1052, "Giovanni", 25) };

        // ------------- IMPLEMENTAZIONE di COMPARABLE ---------------
        // Ordinamento tramite implementazione della classe comparable 
        Arrays.sort(s); 

        

        // ----------- DEFINIZIONE LOCALE di un COMPARATOR -----------
        // tramite comparator e lambda expression
        Arrays.sort(s, (s1, s2) -> { 
            return s1.getMatricola() - s2.getMatricola();
        });

        
        // -------------- DEFINIZIONE di COMPARATOR ------------------
        Comparator<Studente> c = new Comparator<Studente>() {
            @Override
            public int compare(Studente o1, Studente o2) {
                return o1.getNome().compareTo(o2.getNome());
            }
        };
        Arrays.sort(s, c.thenComparing(Studente::getEta)); // tramite comparator per specificare l'ordinamento primario
                                                           // e method reference per casi di uguaglianza


        // -------- DEFINIZIONE di COMPARATOR e THENCOMPARING ---------
        Comparator<Studente> tc = new Comparator<Studente>() {
            @Override
            public int compare(Studente o1, Studente o2) {
                int r = o1.getNome().compareTo(o2.getNome());
                if(r!=0) return r;
                return o1.getEta() - o2.getEta();
            }
        };
        Arrays.sort(s, tc);
                                                           

        // ---------------- DEFINIZIONE di CONSUMER ------------------
        Consumer<Studente> printer = new Consumer<Studente>() {
            @Override
            public void accept(Studente t) {
                IO.println(t);
            }
        };

        Studente.forEach(s, printer); // definito un metodo statico in studente che accetta come parametro un
                                      // interfaccia funzionale consumer su cui impongo una struttura algoritmica,
                                      // prima di richiamare il metodo statico specifico come sfruttare quella
                                      // struttura
    }
}
