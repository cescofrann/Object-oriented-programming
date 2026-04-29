package it.polito.po.performance;

import java.util.ArrayList;
import java.util.Iterator;

public class EsIterazioni {
    public static void main(String[] args) {
        
        String [] parole = "Quando il gatto non c'è i topi ballano".split(" ");
        
        ArrayList<String> lista = new ArrayList<>();
        for(String p:parole) lista.add(p);

        // Vari scorrimenti di collection con operazioni all'interno: 

        //Opzione 1: va in errore
        // for(String el: lista) {
        //     if(el.length()<4)
        //         lista.remove(el); // va in erroe per "CurrentModificationException" cioè si sta cercando di modificare la struttura (non il contenuto) di una lista su cui sta già lavorando qualcos'altro (il for)
        //     else
        //         IO.println(el);
        // }

        //Opzione 2: non bella
        // for(int i=0; i<lista.size(); i++){
        //     String p = lista.get(i);
        //     IO.println(" indice " + i + p);
        //     if(p.length()<4){
        //         // lista.remove(p); Questo equivale a fare la remove tramite indice ma è molto più lento perché deve cercare sequenzialmente la stringa
        //         lista.remove(i); // Estremamente più veloce perché accede direttamente alla posizione i
        //         i--; // dopo aver tolto un elemento devo riallineare l'indice della lista al nostro contatore
        //     }else
        //         IO.println(p);
        
        // }
        
        //Opzione 3: funzionando un foreach arriva allo stesso punto di prima
        // lista.forEach((p)->{IO.println(p);});

        //Opzione 4: funzionando un foreach arriva allo stesso punto di prima
        // lista.forEach(IO::println); 

        //Opzione 5:
        Iterator<String> it = lista.iterator(); 
        while(it.hasNext()){
            String p = it.next();
            if(p.length()<4)
                it.remove(); // questo metodo è interno all'iteratore quindi non ha bisogno di gestire il riallineamento dell'indice, ne ha bisogno di specificare cosa bisogna rimuovere perché lui già lo sa
            else
                IO.println(p);
        }

    }
}
