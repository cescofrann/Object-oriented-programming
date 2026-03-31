package it.polito.po.esempi;

public class EsObject {

    // Classe interna permettere di privatizzare il suo utilizzo solo alla classe EsObject ed evita di complicare la struttura dei vari file 
    static class Punto{
        int x;
        int y;

        public Punto(int x, int y){this.x=x; this.y=y;}

        @Override // Stiamo facendo un override del metodo toString ereditato dalla classe Object. Nativamente il metodo porterebbe alla stampa di "nome file completo@un simil puntatore all'indirizzo di memoria" così invece noi decidiamo di avere una descrizione migliore dell'oggetto 
        // Il metodo toString viene anche utilizzato dal debugger (se è stato scritto da te) per dare una visione più rapida dell'oggetto senza aprire la tendina
        public String toString(){
            return "("+x+", "+y+")";
        }

        @Override
        public boolean equals(Object o){ //per fare override del metodo equals bisogna seguire regole precise di robustezza
            if(o instanceof Punto p)
                return x==p.x && y == p.y;
            return false;
        }
    }
    public static void main(String[] args) {
        // La classe object è padre a tutte le classi esistenti e permette quindi di memorizzare all'interno di un vettore object tutti i tipi di oggetti. Richiedendo oggetti se si volesse memorizzare al suo interno dati primitivi bisonga passare dalle classi wrapper
        Object[] oggetti = {"Stringa", Integer.valueOf(25), new Punto(5,7)};

        for(Object o : oggetti){
            // // l'oggetto "o" potrebbe esser di qualsiasi tipo quindi per poter effettuare operazioni su di lui dobbiamo effettuare controlli di tipo tramite la parola chiave "istanceof"
            // if(o instanceof String){
            //     String s = (String) o; // down cast per poter utilizzare o con i metodi delle stringhe
            //     String s2 = s.substring(2);
            // }

            // if(o instanceof Integer){
            //     Integer i = (Integer) o;
            //     int j = i.intValue();
            // }

            // Modo più rapido per fare ciò che è fatto sopra prevede di fare un assegnazione direttamente durante il controllo
            if(o instanceof String s){
                // String s = (String) o; 
                String s2 = s.substring(2);
            }

            if(o instanceof Integer i){
                // Integer i = (Integer) o;
                int j = i.intValue();
            }
        }

        for(Object o : oggetti){
            // IO.println(o.toString());
            IO.println(o); // il compilatore sa che vogliamo stampare qualcosa e quindi richiama in automatico la il metodo toString() che è proprio della classe Object e quindi ereditato da tutte le classi. Non c'è quindi necessità di specificarlo
        }

        int count = 0;
        for (Object o : oggetti) {
            if(appartieneA(o, oggetti)){
                count ++;
            }
        }
        IO.println(count);


        // Object è padre di String 
        // Ma allora un array di Object è compatibile con un array di stringhe
        String [] nomi = {"Mario", "Marco"};
        Object[] o = nomi;
        // Essendo un array di object posso sovrascriverlo anche con integer però in questo momento è riempito tramite riferimento a stringa e quindi andrà in errore
        // o[0] = Integer.valueOf(34);
        
    }

    public static boolean appartieneA(Object o, Object [] oggetti){
        for(Object item:oggetti){
            if(item.equals(o))
                return true;
        }
        return false;
    }
}
