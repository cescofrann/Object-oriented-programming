package it.polito.po.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import it.polito.po.prenotazione.Prenotazione;
import it.polito.po.prenotazione.PrenotazioneException;

public class TestAppPrenotazione {
    // Parametro di classe così che è accessibile e modificabile da tutti i metodi
    Prenotazione p;

    // Viene eseguito prima di ogni test così da inizzializzare l'oggetto prenotazione
    @BeforeEach
    public void setUp(){
        p = Prenotazione.getPrenotazione();
    }
    
    // Viene eseguito dopo ogni test per "pulire" l'oggetto prenotazione da ogni modifica fatta e permettere al test successivo di incominciare su un ambiente nuovo
    @AfterEach
    public void tearDown(){
        p.clear();
    }
    
    @Test
    public void testRegistraAula(){
        p.registraAula("Aula 14", 178);

        int numeroAule = p.numeroAule();
        assertEquals(1, numeroAule, "Numero di aule inesatto");
        //p.clear();// pulisce l'oggetto prenotazione per poter effettuare più test partendo sempre da 0. Questo metodo va quindi richiamato sempre risultando ridondante. Junit permette di eseguire alcune fixture prima o dopo i test. Questo comando è uno di quello che può aver senso eseguire dopo ogni test. 
    }

    @Test
    public void testElencoAule(){
        p.registraAula("Aula 8", 140);
        
        String elenco[] = p.elencoAule();
        assertNotNull(elenco);
        assertEquals(1, p.numeroAule(), "Numero di aule inesatto"); // In questo caso viene indotto un errrore se avviamo il test completo e solo testElencoAule. Perché tramite singleton l'oggetto prenotazione è unico all'interno di ogni applicazione. In questo caso è già stato creato nel test precedente, quindi esiste già la classe 14.
        assertEquals("Aula 8", elenco[0]); // Se effettuassi questo test alla riga 27 fallirebbe comunque perché il posizione 0 ci sarebbe l'aula 14.

        //p.clear();     
    }

    @Test
    public void totalePosti(){
        p.registraAula("Aula 14", 178);
        p.registraAula("Aula 8", 120);

        int numeroTotale = p.numeroPosti();
        assertEquals(298, numeroTotale);
    }

    @Test
    // public void testPrenotaIncontri() throws PrenotazioneException{ // questa soluzione rimanda il problema più in alto
    public void testPrenotaIncontri() {
        p.registraAula("Aula 14", 178);
        p.registraAula("Aula 8", 120);

        try{
            p.prenotaIncontro("Aula 14", 11,00,12,30);
        }catch (PrenotazioneException e){
            IO.println(e.getMessage());
        }

        String elencoPrenotazioni [] = p.elencaPrenotazioni("Aula 14");
        assertNotNull(elencoPrenotazioni);
        assertEquals(1, elencoPrenotazioni.length);
        assertTrue(elencoPrenotazioni[0].contains("Aula 14"));
    }

    @Test
    public void testPrenotaIncontroException(){ // controlliamo il corretto funzionamento dell'eccezione
        p.registraAula("Aula 14", 178);

        try{
            p.prenotaIncontro("Aula 14", 13,00,12,30);
            fail("Mi aspettavo un'ecceezione"); // metodo junit
        }catch (PrenotazioneException e){
            assertTrue(true);
        }

        // si abbrevia in 
        assertThrows(PrenotazioneException.class, () -> p.prenotaIncontro("Aula 14", 13,00,12,30), "Mi aspettavo un eccezione"); // l'attributo .class restituisce il tipo dell'oggetto. Ad esempio con un Object che contiene una stringa restituisce "class java.lang.String"
    }


    @Test
    public void testPrenotaSeminario(){
        p.registraAula("Aula 14", 178);
        p.registraAula("Aula 8", 120);

        p.prenotaSeminario("Aula 14", 11,00,12,30, "Titolo del seminario");

        String elencoPrenotazioni [] = p.elencaPrenotazioni("Aula 14");
        assertNotNull(elencoPrenotazioni);
        assertEquals(1, elencoPrenotazioni.length);
        assertTrue(elencoPrenotazioni[0].contains("Titolo"));
        assertTrue(elencoPrenotazioni[0].contains("Aula 14"));
        // Il tipo "Seminario" viene implementato tramite metodo statico 
        assertTrue(elencoPrenotazioni[0].contains("Seminario")); 
    }

    @Test
    public void testIterator(){
        Iterator it = p.iterator();
        Iterator it2 = p.iterator();
        assertFalse(it.hasNext()); // non ho registrato nulla quindi l'iteretor non dovrebbe avere alcun elemento a cui far riferimento
        p.registraAula("Aula 14", 178);
        p.registraAula("Aula 8", 120);
        p.registraAula("Aula 10", 143);
        assertTrue(it.hasNext()); // ora ho registrato due aule quindi elementi da scorrere esistono
        assertEquals("Aula 14", (String)it.next()); // Serve fare il down cast perché restituisce un object e non una stringa
        assertEquals("Aula 8", (String)it.next());
        assertNotEquals(it.next(), it2.next()); // posso creare più iterator per scorrere gli oggetti della classe mantenendo due ritmi diversi
        assertFalse(it.hasNext()); 

        // l'oggetto it si "consuma" man mano che faccio il comando next dunque potrebbe esser utile rigenerarlo 
        // it=p.iterator();

        // per un ciclo foreach viene creato un nuovo oggetto iterator senza modificarne esterni 
        int count = 0;
        for (Object o:p) {
            count++;
        }
        assertEquals(3, count); // Controllo che il numero delle aule registrate equivale al numero ottenuto tramite foreach

        // un buon ciclo che non crea un nuovo iterator potrebbe esser
        while (it.hasNext()) {
            // codice che usa 
            it.next();
        }
    }
}
