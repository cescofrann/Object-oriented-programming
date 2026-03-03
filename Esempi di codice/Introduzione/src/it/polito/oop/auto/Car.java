package it.polito.oop.auto;
public class Car {
    private int annoImmatricolazione;
    private String targa;
    

    public int getAnnoImmatricolazione() {
        return annoImmatricolazione;
    }
    public String getTarga() {
        return targa;
    }
    public void setTarga(String targa) {
        this.targa = targa;
    }

    // Costruttore, non si specifica nessun tipo
    public Car(){
        annoImmatricolazione = 2020;
        targa = "AA111BB";
    }

    // Tramite l'overloading posso dichiarare metodi (contruttori) con lo stesso nome ma "signature" (o firma, è composta dal nome del metodo e nome e ordine dei parametri) differente
    public Car(int a, String t){
        annoImmatricolazione = a;
        setTarga(t);
    }

    public boolean equals(Car auto2) {
        // targa è una stringa, cioè un riferimento ad indirizzo di memoria. Per confrontare due stringhe non si può utilizzare ==
        return this.targa.equals(auto2.targa) 
                        && this.annoImmatricolazione == auto2.annoImmatricolazione;
    }

}
