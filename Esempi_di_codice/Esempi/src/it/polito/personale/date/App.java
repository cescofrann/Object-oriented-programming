package it.polito.personale.date;

public class App {
    public static void main(String[] args) {
        IO.println("Differenza in millisecondi tra adesso e l'1 gennaio 1970 alle 00.00=" +System.currentTimeMillis() +" Tempo in nanosecondi rispetto un riferimento relativo della JVM che può esser resettato in base alla temporizzazione interna della CPU="+ System.nanoTime());
    }
}
