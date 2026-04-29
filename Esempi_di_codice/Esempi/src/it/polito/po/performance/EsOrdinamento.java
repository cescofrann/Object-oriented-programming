package it.polito.po.performance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.TreeSet;
import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;

public class EsOrdinamento {
    private static final int N = 1000; 

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        Queue<Integer> q = new PriorityQueue<>(Comparator.reverseOrder()); // Inserisce automaticamente i numeri in ordine al suo interno. Si può specificare un comparator
        TreeSet<Integer> ts = new TreeSet<>(); // Già ordinato e senza duplicati

        RandomGenerator rg = RandomGeneratorFactory.of("Random").create(42); // il seed è il punto di partenza che porterà sempre agli stessi numeri randomici
        
        for(int i = 0; i<N; i++){
            //int n = (int) (Math.random() * N); // Da numeri diversi e casuali ad ogni iterazione
            int n = rg.nextInt(N);
            al.add(n);
            q.add(n);
            ts.add(n);
        }

        IO.println(al.subList(0, 10));
        
        Collections.sort(al);
        
        IO.println(al.subList(0, 10));
        
        Collections.sort(al, (a,b) -> b-a); //ordinamento decrescente
        
        IO.println(al.subList(0, 10));

        Collections.sort(al, Comparator.reverseOrder());
        
        IO.println(al.subList(0, 10));
        
        IO.println(q.peek()); // estrae il primo elemento
        
        IO.println(ts.subSet(0, 10)); // stampo i primi 10 valori nel range 1-10
    }
}
