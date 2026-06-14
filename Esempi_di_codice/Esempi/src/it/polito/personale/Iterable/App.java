package it.polito.personale.Iterable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import it.polito.personale.comparebleOcomparetor.Studente;;

public class App {
    public static void main(String[] args) {
        
        List<Studente> listaStudenti = new ArrayList<>();
        listaStudenti.add(new Studente(143, "Mattia", 23));
        listaStudenti.add(new Studente(6432, "Mattia", 20));
        listaStudenti.add(new Studente(1052, "Giovanni", 25));


        Iterable<Studente> i = new ArrayList<>(listaStudenti);
        i.forEach(IO::println);
        i.forEach(s ->{
            s.incEta();
            IO.println(s);
        });
        
        IO.println();



        Iterator<Studente> it = listaStudenti.iterator();
        int k=0;
        for(; it.hasNext();){ // while
            it.next();
            if(k==1) it.remove();
            k++;
        }
        i.forEach(IO::println);


        IO.println();
        Map<Integer, List<Studente>> m = new HashMap<>();
        m.put(1, listaStudenti);
        m.put(2, listaStudenti);
        m.put(3, listaStudenti);

        Stream.of(m)
            .flatMap(Stream::of)
            .forEach((s)->{
                IO.println();
            });
    }
}
