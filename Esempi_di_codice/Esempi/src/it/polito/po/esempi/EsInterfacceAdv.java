package it.polito.po.esempi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Consumer;

import it.polito.po.esempi.EsInterfacceAdv.Consumatore;

// esempio sulle interfacce avanzate
public class EsInterfacceAdv {

    public static void main(String[] args) {
        String[] parole = "Nel mezzo del cammin di nostra vita mi ritrovai".split(" ");
        IO.println(Arrays.toString(parole));

        // L'ordinamento di default delle stringhe è quello alfabetico
        Arrays.sort(parole);
        IO.println(Arrays.toString(parole));

        //Per cambiare il modo di ordinamento si può dichiarare una classe che implementa l'interfaccia comparator e un metodo comparatore
        // class Comparatore implements Comparator{ // Classe annidata locale

        //     @Override
        //     public int compare(Object o1, Object o2) {
        //         String s1 = (String) o1;
        //         String s2 = (String) o2;

        //         return s1.length() - s2.length(); ordina in lunghezza crescente
        //     }

        // }
        

        // Comparator comparatore = new Comparatore();
        // Arrays.sort(parole, comparatore);

        
        
        // Comparator comparatore = new Comparator(){ // Classe anonima: utilizzo una classe senza dichiararla tale. Infatti, tramite new creo una classe interna e locale che estende "Comparator", non sto creado un oggetto comparator anche perché essendo un interfaccia non lo permetterebbe
        
        //     @Override
        //     public int compare(Object o1, Object o2) {
        //         String s1 = (String) o1;
        //         String s2 = (String) o2;
        
        //         return s1.length() - s2.length();
        //     }
        
        // };
        // Arrays.sort(parole, comparatore);
        


        // Java come secondo paramentro del sort si aspetta un metodo "compare" derivato dalla classe comparetor.

        // Sapendo che java necessita solo di "compare" dall'interfaccia comparator allora lo posso sovrascrivere più direttamente e si può ridurre il codice
        // Arrays.sort(parole, new Comparator(){ 
        //     @Override
        //     public int compare(Object o1, Object o2) {
        //         String s1 = (String) o1;
        //         String s2 = (String) o2;

        //         return s1.length() - s2.length();
        //     }

        // }); Questo codice però è un po' incasinato e non chiarissimo


        // Notiamo che le uniche righe effettivamente utili sono i due cast e il return perché poi alla fine il sort si aspetta un comparator che sovrascriva "compare", che sappiamo sia definito con due parametri Object e restituisce un interno. Quindi possiamo semplificare notevolmente il codice rispettando le specifiche di "compare"
        Arrays.sort(parole, (o1, o2) -> { // Questo modo di scrivere è detto Lambda expression
            String s1 = (String) o1;
            String s2 = (String) o2;
            return s1.length() - s2.length();
            }
        ); // Abbiamo potuto usare una lambda expression perchè comparator è un interfaccia funzionale cioè definisce solo un metodo astratto che restituisce un risulato solo a partire dai parametri (funzione)
        
        
        // Metodo equivalente e più accorciato ancora
        // Arrays.sort(parole, (o1, o2) ->  ((String) o1).length() - ((String) o2).length());

        IO.println(Arrays.toString(parole));




        int [] nums = {23, 34, 65};
        int [] nums2 = {23, 34, 65};
        // Il metodo statico applicaInt funziona un po' come il sort della classe Arrays. I suoi parametri sono un vettore e un contenitore InttoInt (Comparetor) per forzare l'utilizzo del metodo "trasforma" (compare). Nello specifico, il metodo applicaInt scorre l'array nums e per ogni valore applica il metodo "trasforma" sovrascritto dal contenitore InttoInt assunto nel secondo parametro 

        // ---- potremmo vedere la richiesta del contenitore (l'interfaccia) come un modo per generalizzare estremamente l'utilizzo di un metodo. Infatti, per ogni contenitore specificato ci sarà una diversa sovrascrizione del metodo ----
        
        applicaInt(nums, new InttoIntImpl()); // In questo caso dichiaro un oggetto di una classe che implementa InttoInt e sovrascrive "trasforma"
        IO.println(Arrays.toString(nums));
        
        // equivale a 

        applicaInt(nums2, i -> i-5); // Lambda expression: è applicabile solo a functional interface (hanno solo un metodo e specificati i paramentri ottengo un risultato totalmente dipendente da essi). Come abbiamo visto prima, sapendo i parametri di "trasforma" e il suo return possiamo sovrascrivere il metodo tramite questa notazione.
        IO.println(Arrays.toString(nums2));



        applicaConsumatore(parole, new ConsumatoreImpl()); // con classe implementata
        applicaConsumatore(parole, o -> IO.println(o)); // lambda expression
        applicaConsumatore(parole, IO::println); // method reference
        // Questi tre modi sono equivalenti e funzionano solo con interfacce funzionali. Il metodo applicaConsumatore vuole un array in input, e un contenitore che specifica come bisogna sovrascrivere ".consuma". Nello specifico, in questo caso il metodo applicaConsumatore dice che l'array parole sarà percorso da un for e per ogni elemento applichera il metodo println



        // un altro comparatore di libreria è comparetoignorecase che ignora le maiuscole come carattere da primeggiare in caso di equivalenza. 
        Arrays.sort(parole, String::compareToIgnoreCase);// Method reference
        IO.println(Arrays.toString(parole));



        // Tramite interfaccia consumer 
        applicaConsumer(parole, new ConsumerImpl()); 
        applicaConsumer(parole, o -> IO.println(o)); 
        applicaConsumer(parole, IO::println);
    }

    // Classe annidata
    // Implementa "Comparator" non "Comparable"
    // static public class Comparatore implements Comparator{

    //     @Override
    //     public int compare(Object o1, Object o2) {
    //         String s1 = (String) o1;
    //         String s2 = (String) o2;

    //         return s1.length() - s2.length();
    //     }

    // }





    // Interfaccia funzionale
    interface InttoInt{
        int trasforma(int i);
    }
    static class InttoIntImpl implements InttoInt{
        @Override
        public int trasforma(int i) {
            return i*2;
        }
    }
    // Metodo statico genericio che chiede come parametro un oggetto che implemente InttoInt
    static void applicaInt(int[] numeri, InttoInt op){
        for(int i =0; i<numeri.length; i++){
            numeri[i] = op.trasforma(numeri[i]);
        }
    }



    interface Consumatore{
        void consuma(Object o);
    }
    static class ConsumatoreImpl implements Consumatore{
        @Override
        public void consuma(Object o) {
            IO.println(o);
        }
    }
    static void applicaConsumatore(Object [] oggetti, Consumatore op){
        for(int i = 0; i < oggetti.length; i++){
            op.consuma(oggetti[i]);
        }
    }



    // L'interfaccia consumer fa la stessa cosa di consumatore ma è già implementata in java. "consuma" l'oggetto e tu sovrascrivendo decidi che fare
    static class ConsumerImpl implements Consumer{
        @Override
        public void accept(Object o) {
            IO.println(o);
        }
    }

    static void applicaConsumer(Object[] oggetti, Consumer op) {
        for(int i = 0; i < oggetti.length; i++){
            op.accept(oggetti[i]); // Questo accept verrà sovrascitto dai vari metodi specificati in lambda expression o method reference
        }
    }
}
