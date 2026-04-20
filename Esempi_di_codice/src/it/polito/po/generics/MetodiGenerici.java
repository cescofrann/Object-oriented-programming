package it.polito.po.generics;

import java.util.Arrays;
import java.util.Comparator;

public class MetodiGenerici {

    public static <T, E extends T> E remove (T[] ary, E el){ // Accetto due parametri di cui un tipo e un per un elemento che deve estendere la classe del tipo. Restituisce un tipo E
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
        


        // Un'altra applicazione dei generici è con il comparator che permette una scrittura più leggera e sicura, s1-s2 devono essere stringhe, viene controllato a compilazione quindi non può esser eseguito.
        Comparator<String> cs = (s1, s2) -> {
            return s1.length() - s2.length();
        };
        
        Arrays.sort(parole2, cs);
        IO.println(Arrays.toString(parole2));


        Stack<String> st = new Stack<>();
        st.push("Ciao");
        
        
        // In java gli array sono covarianti. Cioè se T extends U => T[] extends U[]

        // In java i generici sono invarianti. Cioè se T extends U =/=> C(T) extends C(U)       con C(X) contenitore di x, qualsiasi

        
        //In questo caso ho errore perché il printStack utilizza i generici che sono invarianti e l'ho definito con il generico a oggetto e lo sto cercamdo di usare su uno stack a stringa. 
        // printStack(st);


        // printStackG(st);

        printStackU(st);



        String min = miin(parole2, Comparator.naturalOrder()); // In comparator è presente il metodo natuarOrder che definisce l'ordine numerico per gli interi e alfabetico per le stringhe
        IO.println("Minimo naturale: "+ min);

        min = miin(parole2, cs);
        IO.println("Minimo lunghezza: "+min); // Utilizziamo il metodo generico miin e il comparatore creato sopra da noi per cambiare il criterio di comparazione


        Comparator<Number> cn = (n1, n2) ->{
            return Double.compare(n1.doubleValue(), n2.doubleValue()); //Siccome la il tipo Number contiene int, double, short ecc, converto tutti i numeri a double così che posso fare un confronto su uno stesso tipo. Il comparator deve restituire un intero e per questo utilizzo il compare della classe double per confrontare i due double, se facessi la sottrazione otterei un double
        };

        Number minN = miin(numeri, cn);  

        Integer numeriI []= {1,4,2,6};
        Integer minI = miin(numeriI, cn);  
        
    }

    // Inutile utilizzare i generici a object. Perdo i vantaggi e rendo il codice più instabile ad n problemi
    static void printStack(Stack<Object> s){
        for (Object o : s) {
            IO.println(o);
        }
        s.push(45); // esempio di possibile errore, passo uno stack di string ma dentro printstack è uno stack di object e quindi quasta push "lecita" indurrebbe ad errore
    }

    static <T> void printStackG(Stack<T> s){
        for (Object o : s) {
            IO.println(o);
        }
        // s.push(Integer.valueOf(45)); azione non consentita perché 45 potrebbe non esser accettato a seconda di cosa sarà T
        s.push((T) Integer.valueOf(45)); // Funziona assumendo che T sarà sicuramente un Integer (il compilatore si fida perché noi lo stiamo speficando) ma scorretto a livello concettuale perché riduce l'utilità del metodo generico imponendolo ad integer. Il 45 verrà inserito nello stack dando possibilità di errori futuri
    }


    static void printStackU(Stack<?> s){ //Il ? è "Unknown". Serve a dichiarare che non si sa che tipo verrò dichiarato così da bloccare anticipatamente operazioni legate al tipo. Serve per metodi dove non si sa bene cosa arriverà e si vuole stare tranquilli sul tipo
        for (Object o : s) {
            IO.println(o);
        }
        // s.push(Integer.valueOf(45)); Va in errore perché si vorrebbe forzare un azione per integer. Anche il tentativo di cast con '?' non è lecito
    }

    // Esempio di metodo per trovare il minimo con i generici e comparator
    static <T> T miin(T[] array, Comparator<? super T > cs){ // Come generico per il comparatore mi aspetto T o qualcosa che arriva da una classe superiore ancora sconosciuta (Unknown). Permette di avere un comparatore basato su generici non invarianti
        T min = null;

        for (T o : array) {
            if(min==null || cs.compare(min, o)>0){
                min = o;
            }
        }
        
        return min;
    }
}
