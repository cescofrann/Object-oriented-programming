package it.polito.personale.generics;

import static it.polito.personale.generics.Utility.*;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Consumer;
public class App {
    public static void main(String[] args) {
        Integer vet_int[] = {1,2,4,2,5,6,7,3};
        String parole[] = "La capolista se ne va".split(" ");

        Consumer c = new Consumer(){
            @Override
            public void accept(Object i){
                IO.println(i);
            };
        };
        remove(vet_int, 5);
        forEach(vet_int,c);
        forEach(parole, c);


    }

}
