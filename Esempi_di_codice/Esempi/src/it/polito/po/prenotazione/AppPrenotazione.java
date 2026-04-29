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

        try{
            p.prenotaSeminario("Aula 14",11,00,12,30, "Titolo");
            p.prenotaIncontro("Aula 14",13,00,12,30);
            p.prenotaSeminario("Aula 14",12,00,12,30, "Titolo");
            p.prenotaIncontro("Aula 14",9,00,12,30);
        }catch(PrenotazioneException e){
            e.printStackTrace();
        }

        String[] elenco = p.elencaPrenotazioni("Aula 14");
        IO.println(Arrays.toString(elenco));
    }
}
