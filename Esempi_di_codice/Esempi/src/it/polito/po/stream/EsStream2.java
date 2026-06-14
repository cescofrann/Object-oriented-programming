package it.polito.po.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EsStream2 {

    public static void main(String[] args) {
        String [] parole = Testi.PROMESSI_SPOSI.split("[ ,.\n]");
        // Optional<Integer> max = 
        //     Stream.of(parole)
        //     .map(s->s.length()) //da string a integer
        //     .max(Comparator.naturalOrder()); //serve un comparator perché il confronto è tra oggetti
        // IO.println(max.orElse(-1)); 

        //Il max trovato sopra è lento perché confronta gli integer e non i dati primitivi int

        // max
        OptionalInt maxInt = 
            Stream.of(parole)
                .mapToInt(s->s.length()) // trasformiamo lo stream in dati primitivi
                .max(); // non serve il comparator perché gli int sono comparable

        maxInt.ifPresentOrElse(IO::println,()->IO.println(-1));


        // min
        OptionalInt minInt = 
            Stream.of(parole)
                .filter(s->s.length()>0)
                .mapToInt(s->s.length())
                .min();

        minInt.ifPresentOrElse(IO::println,()->IO.println(-1));


        // cerchiamo il massimo e il minimo tramite un vettore 
        //pos 0 -> min, 1-> max
        
        // int [] minMax = new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE};
        // Stream.of(parole)
        //     .parallel()
        //     .filter(s->s.length()>0)
        //     .mapToInt(s->s.length())
        //     .collect(
        //         ()->minMax,
        //         (mm, l) ->{
        //             if(l<mm[0]) mm[0] = l;
        //             if(l>mm[1]) mm[1] = l;
        //         },
        //         (mm1,mm2)-> {
        //             if(mm1[0] > mm2[0]) mm1[0] = mm2[0];
        //             if(mm1[1] < mm2[1]) mm1[1] = mm2[1];
        //     });

        // IO.println(Arrays.toString(minMax));
        
        // lo riassumiamo in
        
        MinMax mn = Stream.of(parole)
            .parallel()
            .filter(s->s.length()>0)
            .mapToInt(s->s.length())
            .collect(
                MinMax::new,
                MinMax::accumulate, 
                MinMax::combine);
        IO.println(mn);


        Map<String, Long> freq = 
            Stream.of(parole)
                .filter(s-> s.length()>0)
                .map(String::toLowerCase)
                .collect(
                    Collectors.groupingBy(
                        p->p, // p sarà la chiave della mappa
                        // HashMap::new,
                        TreeMap::new, // ottengo la matta ordinata
                        Collectors.counting() // un contatore sarà il valore delle entry
                    )
                );

        IO.println(freq);
        IO.println();
        


        // ordiniamo freq per ordine della frequenza decrescente
        List<String> freqString = freq.entrySet().stream()
                // .sorted((e1, e2) ->  (int) (e2.getValue() - e1.getValue()))
                .sorted(Comparator.comparing(Map.Entry<String, Long>::getValue).reversed())
                .map(e->e.getValue() + " : " + e.getKey())
                .toList();

        // facciamo lo stesso ma creando una mappa con chiave=freq, val=lista delle parole con quella freq
        Map <Long, List<String>> freqMap = freq.entrySet().stream()
                .collect(Collectors.groupingBy(
                    // e->e.getValue(),
                    Map.Entry::getValue,
                    ()->new TreeMap<>(Comparator.reverseOrder()),
                    Collectors.mapping(Map.Entry::getKey, Collectors.toList()) // visto che lo stream ha elementi "entry" (cioè coppie chiave, valore) se facessi solo Collectors.toList() otterrei una lista di Entry. Ma grazie a Collectors.mapping posso ottenere il valore di interesse (in qst caso la chiave) dall'entry che arriva e poi specificare come "collezionarla"
                ));
        IO.println(freqMap);
        IO.println();

        //arriviamo allo stesso risultato partendo però dalle parole e non dalle frequenze delle stesse
        Map<Long, List<String>> ml = 
        Stream.of(parole)
                .filter(s-> s.length()>0)
                .map(s->s.toLowerCase())
                .collect(Collectors.collectingAndThen( //prima li mette in una collezione poi li trasforma
                    Collectors.groupingBy( 
                        p->p,
                        TreeMap::new,
                        Collectors.counting()
                    ),
                    // (Map<String, Long> frequence) -> frequence.entrySet().stream() potrebbe esser necessario fare questo cast per sistemare degli errori
                    frequence -> frequence.entrySet().stream()
                        .collect(Collectors.groupingBy(
                            Map.Entry::getValue,
                            ()->new TreeMap<>(Comparator.reverseOrder()), // potrebbe esser necessario specificare i tipi del treemap
                            Collectors.mapping(Map.Entry::getKey, Collectors.toList())
                        ))
                    )
                );
        // questo visto qui sopra è il caso più estremo di combinaizone degli operatori che vedremo
        IO.println(ml);
        IO.println();

        //cerco le frequenze dei caratteri
        Map<Character, Long> freqC = Stream.of(parole)
            .filter(s-> s.length()>0)
            .map(s->s.toLowerCase())
            // .map(s->s.chars()) // restituisce un StreamInt, con ogni char che corrisponde al suo unicode. NB: ogni elemento ora è uno StreamInt con un codice, non un dato primitivo
            .flatMapToInt(s->s.chars()) // flatMap risolve il "problema" che map(s->s.chars()) restituisce più stream. Infatti, flatMap unisce più stream in uno solo
            .mapToObj(i-> (char) i) // il collect lavora su oggetti e attualmento lo stream è sul primitivo int quindi devo convertirlo. Per questo caso specifico lo porto in char e il mapToObj farà automaticamente il wrap
            .collect(Collectors.groupingBy(
                c->c,
                Collectors.counting()
            ));
        IO.println(freqC);
    }


    static class MinMax{
        long min = Long.MAX_VALUE; // è corretto tenerli invertiti
        long max = Long.MIN_VALUE;

        void accumulate(long l){
            if(l<min) min=l;
            if(l>max) max=l;
        }

        void combine(MinMax m){
            if(min>m.min) min = m.min;
            if(max<m.max) max = m.max;
        }

        @Override
        public String toString() {
            return "min " + min + " max " + max;
        }
    }
}
