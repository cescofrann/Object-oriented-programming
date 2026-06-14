package it.polito.po.stream;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class EsReduce {
    public static void main(String[] args) {
        int somma = Stream.iterate(0, i->i+2)
            .limit(10)
            .reduce(0, (a,b)->a+b); // operatore binario come secondo parametro per fare un operazione di riduzione su coppie di valori dove prende il primo parametro ("identità") e lo somma al primo valore dello stream e poi somma al loro risultato il prossimo elemento. Il primo parametro è anche il valore di default da restituire se non viene modificato
        IO.println(somma); 
        
        // IO.println(("\n\n"));
        long prodotto = Stream.iterate(2, i->i+2)
            .limit(8)
            .reduce(1, (a,b)->a*b);
        IO.println(prodotto); 


        Optional<Integer> prodotto2 = 
            Stream.iterate(2, i->i+2)
                .limit(8)
                .reduce( (a,b)->a*b); // togliendo l'identity è necessario utilizzare gli optional perché esser un return vuoto
        IO.println(prodotto2.orElse(1)); 


        Optional<String> concat = 
            Stream.iterate(2, i->i+2)
                .limit(8)
                .map(i-> i.toString()) // trasformo gli interi in stringhe
                .reduce( (a,b)->a + " - " + b);

        // Stream.iterate(0, i-> i+2)
        //     .limit(10)
        //     .reduce(0, (a,b)->Integer.valueOf(a.intValue()) + Integer.valueOf(b.intValue())); // questo è il procedimento di uno stream che deve sommare interi. Utilizzando gli oggetti è molto più lento delle stesse operazioni su tipi primitivi
        // Versione ottimizzata:
        OptionalInt sommaStreamInt =
            IntStream.iterate(0, i->i+2)
                .limit(10)
                .reduce((a,b) -> a+b); // somma tra int e non oggetti che devono trasformarsi in int
                
                
        IntStream.iterate(0, i->i+2)
            .limit(10)
            .mapToObj(Integer::toString) // trasforma i dati primitivi in oggetti string
            .reduce((a,b) -> a +" - " + b);
    

        Stream.iterate(2, i->i+2)
                .limit(8)
                .mapToInt(Integer::intValue) // trasformo gli oggetti in primitivi
                .reduce( (a,b)->a + b);

        Stream.iterate(0, i->i+2)
            .limit(10)
            .collect(
                ArrayList::new, //supplier: creo l'arreylist. Il supplier è l'oggetto che verrà utilizzato all'interno del collect per fare qualcosa 
                ArrayList::add, //accumulator: aggiungo i dati nell'arraylist. Metodo chiamato per ogni elemento dello stream
                ArrayList::addAll //combiner: in caso di parallelismo unisco tutte le liste in una sola. Gestisce i casi di parallelismo
            );
            

        // vogliamo sia il massimo e il minimo di lunghezza delle parole nel testo 
        String [] parole = Testi.PROMESSI_SPOSI.split("[ ,.\n]");
        MinMax mm = 
            Stream.of(parole)
                .parallel()
                .filter(s->s.length()>0)
                .map(s->s.length())
                .collect(
                    MinMax::new,
                    MinMax::accumulate, //aggiorna il massimo e il minimo dell'oggetto di tipo MinMax
                    MinMax::combine
                );
       IO.println(mm);

       List<String> listaAut= 
                Stream.of(parole).collect(Collectors.toList());


        Map<Integer, List<String>> lunghezze =
            Stream.of(parole)
                .filter(s->s.length()>0)
                .map(s->s.toLowerCase())
                .distinct()
                .collect(Collectors.groupingBy(String::length));
        
        // Equivalente senza stream
        // Map<Integer, List<String>> lunghe2 = new HashMap<>();
        // for(String s: parole){
        //     if (s.length()>0) {
        //         String low = s.toLowerCase();
        //         int len = s.length();
        //         List<String> lis = lunghe2.computeIfAbsent(len, l-> new ArrayList<String>()); // se nella mappa lunghe2 non esiste la key len allora crea nella mappa un entry key, lista e restituisce in entrambi i casi il punatore alla lista con chiave len all'interno della mappa

        //         if(!lis.contains(low)){ //distinct
        //             lis.add(low);
        //         }

        //     }
        // }

        IO.println(lunghezze);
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
