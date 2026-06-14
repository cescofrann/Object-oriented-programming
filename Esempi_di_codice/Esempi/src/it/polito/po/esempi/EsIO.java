package it.polito.po.esempi;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class EsIO {
    private static final String FILE = "esempio.txt";

    public static void main(String[] args) throws IOException{
        
        String s=null;
        // try{
        //     out.write("è");
        //     // out.close(); //le write non sono effettuate immediatamente ma messe in dei buffer ed eseguite in modo intelligente per ottimizzare le risorse. Questo porta però alla possibilità di perdere scritture se non si effettua una close prima che il programma termini
        //     // out.flush(); // non chiude il file ma "svuota" il buffer sul file. Il file sarà comunque chiuso a fine programma in automatico
        //     s.toLowerCase(); // manda il programma in errore prima che il buffer si "svuoti" su file 
        // }finally{ // anche se il programma va in errore viene comunque chiuso il file e quindi sicuramente svuotato il buffer
        //     if(out!=null)
        //         out.close();
        // }
        try(FileWriter out = new FileWriter(FILE)){ //FileWriter implementa l'interfaccia autoclosable quindi anche se il codice va in errore il file viene chiuso da solo
            out.write("è");
            // s.toLowerCase();
        }

        try(FileReader in = new FileReader(FILE)){
            char [] caratteri = new char[10];
            in.read(caratteri);

            s = new String(caratteri);
            IO.println(s);
        }
        
        try (FileInputStream is = new FileInputStream(FILE);) {
            byte [] bytes = new byte[10];
            is.read(bytes);
            // IO.println(Arrays.toString(bytes));
            for(int i=0; i<10; i++){
                IO.print(String.format("%x ", bytes[i]));
            }
            IO.println();
        }

        IO.println("Inserisci qualcosa: ");
        BufferedReader br = new BufferedReader((new InputStreamReader(System.in)));
        String linea = br.readLine();
        IO.println(linea);
        // System.out.println(linea);

        
    }
}
