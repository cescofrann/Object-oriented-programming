package it.polito.po.generics;

import java.util.Arrays;
import java.util.Comparator;

public class MetodiGenerici {

    public static <T, E extends T> E remove (T[] ary, E el){
        for(int i=0; i<ary.length; ++i){
            if(ary[i] != null && ary[i].equals(el)){
                T removed = ary[i];
                ary[i] = null;
                return (E) removed;
            }
        }
        return null;
    }
    

    public static void main(String[] args) {
        String [] parole = {"uno", "due", "tre", "quattro"};
        String [] parole2 = Arrays.copyOf(parole, 4);
        String s = remove(parole, "tre");
        
        IO.println(Arrays.toString(parole));
        
        
        Number [] numeri = {2, 4, 3.14, 5}; //Number è padre delle varie classi wrapper Integer, Double...
        
        Integer i = remove(numeri, 4);
        IO.println(Arrays.toString(numeri));
        
        
        Comparator<String> cs = (s1, s2) -> {
            return s1.length() - s2.length();
        };
        
        Arrays.sort(parole2, cs);
        IO.println(Arrays.toString(parole2));
    }
}
