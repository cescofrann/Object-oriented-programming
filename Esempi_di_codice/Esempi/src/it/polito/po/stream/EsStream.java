package it.polito.po.stream;

import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Stream;

public class EsStream {
    public static void main(String[] args) {
        String [] parole = Testi.PROMESSI_SPOSI.split("[    \n.,]");

        // Stream.of(parole).parallel() // parallel() porta all'esecuzione contemporanea di tutte le operazioni tramite thread diversi in cui le parole sono processate in contemporanea
        //     .map(s->s.toLowerCase()) // map serve ad applicare lambda expression (o method referance) su ogni dato dello stream
        //     // .map(String::toLowerCase)
        //     .limit(10) // prende le prime 10 parole
        //     .forEach(IO::println); // terminal operation

        // Equivalente dello stream sopra
        // for(int i=0; i<10; i++){
        //     parole[i] = parole[i].toLowerCase();
        //     IO.println(parole[i]);
        // }

        // IO.println(Stream.of(parole)
        //     .map(s->s.toLowerCase())
        //     .count()); // terminal operator che "nasconde" un ciclo al suo interno
     
        Stream<String> st = Stream.of(parole)
            .limit(10) // limiti subito impone allo stream di considerare solo le prime 10 parole per tutte le operazioni
            .filter(s->s.length()>3) // seleziona le stringhe con almeno 4 caratteri
            .map(s->s.toLowerCase());
            // .limit(10); farebbe eseguire le operazioni su tutte le parole e poi considererebbe solo le prime 10 
        
        st.forEach(IO::println); // gli stream non sono eseguiti finche non viene chiamata l'operazione terminatrice. Questo permette di dichiarare e attivare gli strem in momenti separati

        // Stream.generate(() -> Math.random()*10) // genera numeri randomici, il metodo generate è infinito, non si ferma mai
        //     .limit(10) // considero solo 10 numeri
        //     .forEach(IO::println); // stampa ogni numero dopo che è stato generato

        IO.println("\n\n");
        // Stream.of(parole)
        //     .filter(s->s.length()>3)
        //     .map(s->s.toLowerCase())
        //     .limit(10)
        //     // .sorted((s1,s2)-> s2.length()-s1.length())
        //     .sorted(Comparator.comparing((String s)->s.length()).reversed())
        //     .forEach(IO::println);

        Stream.of(parole) // questo esempio mette in evidenza l'importanza dell'ordine delle funzioni
            .filter(s->s.length()>0)
            .distinct() // serve a non avere duplicati
            .sorted(Comparator.comparing((String s)->s.length()))
            .limit(10)
            .forEach(IO::println);


        Optional<String> lunga = Stream.of(parole) // questo esempio mette in evidenza l'importanza dell'ordine delle funzioni
            .filter(s->s.length()>0)
            .distinct() // serve a non avere duplicati
            .sorted(Comparator.comparing((String s)->s.length()))
            .limit(10).max(Comparator.comparing((String s)->s.length())); // max restituisce la stringa massima rispetto il comparatore che fa parte dell'ordinamento

        IO.println("\n\n");
            
        String stLunga = lunga.orElse("Strina inesistente"); // Se l'optional non contiene nulla restituisce la stringa specificata
        // IO.println(stLunga);
        lunga.ifPresentOrElse(IO::println, ()->IO.println("Nessuna stringa"));
        }
            
}
