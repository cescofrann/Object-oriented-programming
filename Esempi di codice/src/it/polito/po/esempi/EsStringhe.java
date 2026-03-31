package it.polito.po.esempi;

public class EsStringhe {

    public static void main(String[] args) {
        String s1 = "esempio";
        String s2 = "esempio";

        String s3 = "esem";
        s3=s3 + "pio"; // in questo momento la JVM non ha sfruttato al meglio il pooling della classe string, s1 e s2 guardano allo stesso indirizzo di memoria perchè sono uguali e String fa pooling ma s3, seppur essendo uguale a s1, non guarda allo stesso indirizzo di memoria
        s3=s3.intern(); // il metodo intern controlla il pool della classe string e tramite metodo equals controlla se l'oggetto che l'ha invocato è già presenete nel pool. In caso lo fosse restituisce l'indirizzo di memoria altrimenti aggiunge la stringa al pool e ne restituisce il riferimento
        

    }

}
