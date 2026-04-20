package it.polito.po.esempi;

import java.util.Arrays;
import java.util.Comparator;

public class Comparatori {

    public static void main(String[] args) {
        String[] parole = "Nel mezzo del cammin di nostra vita mi ritrovai".split(" ");

        Arrays.sort(parole, Comparatori::comparaLunghezze);
        
        IO.println(Arrays.toString(parole));
        
        Arrays.sort(parole, confrontaOggetti(o -> ((String)o).length())); // Tramite lambda expression sovrascrivo il metodo estrai. In questo modo il metodo per il confronto è sempre lo stesso e specifichero io ogni volta (parametricamente) il meccanismo di conversione da oggetto a intero. Questo permette di utilizzare lo stesso meccanismo su oggetti di tipo diverso. 
        IO.println(Arrays.toString(parole));


        // Nativamente si fa come
        Arrays.sort(parole, Comparator.comparing(String::length)); // comparing da un oggetto vuole un intero poi fa il confronto in modo migliore rispetto a noi
        
        IO.println(Arrays.toString(parole));
    }

    static int comparaLunghezze(Object o1, Object o2){
        String s1 = (String) o1;
        String s2 = (String) o2;

        return s2.length() - s1.length(); // Ordina per lunghezza decrescente
    }

    interface ObjtoInt{
        int estrai(Object o);
    }
    
    static Comparator confrontaOggetti (ObjtoInt op){
        return (o1, o2) -> op.estrai(o1) - op.estrai(o2);
    }
}
