package it.polito.performance;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.TreeSet;

import it.polito.po.performance.Performance;

public class PerfSerch {
    public static final int N = 100000;
    public static final int R = 100000;
    public static void main(String[] args) {
        LinkedList<Integer> ll = new LinkedList<>();
        ArrayList<Integer> al = new ArrayList<>();
        TreeSet<Integer> ts = new TreeSet<>();
        HashSet<Integer> hs = new HashSet<>();

        // for(int i=0; i<N; i++){
        //     ll.add(i);
        // }

        // for(int i=0; i<N; i++){
        //     al.add(i);
        // }
        for(int i=0; i<N; i++){
            ts.add(i);
        }
        for(int i=0; i<N; i++){
            hs.add(i);
        }
        

        int n = N/2;

        // ll.contains(n); contains cerca n all'interno di ll

        Performance p = new Performance();
        // p.addAlgorithm("Linkedlist", ()->{for(int i=0;i<R; i++) ll.contains(n);});
        // p.addAlgorithm("Arraylist", ()->{for(int i=0;i<R; i++) al.contains(n);});
        p.addAlgorithm("Treeset", ()->{for(int i=0;i<R; i++) ts.contains(n);});
        p.addAlgorithm("Hashset", ()->{for(int i=0;i<R; i++) hs.contains(n);});
        
        p.collectMeasures(3);
        IO.println(p.statistics());
    }
}
