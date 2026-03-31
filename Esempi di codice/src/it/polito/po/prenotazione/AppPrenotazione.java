package it.polito.po.prenotazione;

import java.util.Arrays;

public class AppPrenotazione {
    public static void main(String[] args) {
        Prenotazione p = Prenotazione.getPrenotazione();
        IO.println("Numero di aule: " + p.numeroAule());

        p.registraAula("Aula 14", 178);
        p.registraAula("Aula 8", 100);

        IO.println("Numero di aule " + p.numeroAule());
        String aule[] = p.elencoAule();
        IO.println(Arrays.toString(aule));
    }
}
