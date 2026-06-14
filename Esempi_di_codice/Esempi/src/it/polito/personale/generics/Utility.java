package it.polito.personale.generics;

import java.util.function.Consumer;

public class Utility {
    public static <E> E remove(E[] array, E elemento){
        E rimosso;
        for(int i=0; i<array.length; i++){
            if(array[i] != null && array[i].equals(elemento)){
                rimosso = array[i];
                array[i]=null;
                return rimosso;
            }
        }
        return null;
    }

    public static <E> void forEach(E[] array, Consumer<E> c){
        for(E elemento: array){
            c.accept(elemento);
        }
    }
}
