package it.polito.po.prenotazione;

import java.util.Iterator;

import it.polito.po.json.Jsonable;

/**
 * Classe per gestire le pronotazioni delle aule
 */
public class Prenotazione implements Jsonable, Iterable{

    private static final int MAX_NUM_AULE = 50;
    private Aula [] aule = new Aula[MAX_NUM_AULE];
    private int numeroAule = 0;
    
    private static Prenotazione p=null;
    
    /**
     * Permette di registrare un'aula prenotabile 
     * @param nomeAula il nome dell'aula da registrare
     * @param numPosti il numero di posti disponibili
     */
    public void registraAula(String nomeAula, int numPosti) {
        Aula a = new Aula(nomeAula, numPosti);
        aule[numeroAule] = a; 
        numeroAule++;
    }

    public String[] elencoAule() {
        String nomiAule[] = new String[numeroAule];
        for(int i=0; i<numeroAule; i++){
            nomiAule[i]= aule[i].getNome();
        }
        return nomiAule;
    }

    public int numeroAule() {
        return numeroAule;
    }


    // Costruttore privato, utilizziamo getPrenotazione (metodo statico) per la creazione dell'oggetto così che non si creano più oggetti di questa classe
    private Prenotazione(){
        numeroAule = 0;
    }

    // Questo tecnica di inizializzazione è detta "singleton" e impone la creazione di un solo oggetto
    public static Prenotazione getPrenotazione(){ // è un factory method, crea un oggetto
        if(p==null){
            p=new Prenotazione();
        } 
        return p;
    }

    public void clear(){
        for(int i = 0; i<numeroAule; i++){
            aule[i] = null;
        }
        numeroAule = 0; 
    }

    public int numeroPosti() {
        int totale = 0;
        for(int i = 0; i<numeroAule; i++){
            totale += aule[i].getNumPosti();
        }
        return totale;
    }

    public void prenotaIncontro(String aula, int oraInizio, int minInizio, int oraFine, int minFine) throws PrenotazioneException { // per poter lanciare un eccezione bisogna "permettere" al metodo di farlo tramite "throws". In alternativa bisogna implementare qui il sistema try, catch

        if(oraInizio > oraFine  || (oraInizio == oraFine && minFine<minInizio)){
            PrenotazioneException eccezione = new PrenotazioneException();
            throw eccezione;
        }
        
        Evento e = new Incontro(oraInizio, minInizio, oraFine, minFine);
        for (Aula a : aule) {
            if(a.getNome().equals(aula)){
                a.addEvento(e);
                e.setAula(a);
                break;
            }
        }
    }

    public void prenotaSeminario(String aula, int oraInizio, int minInizio, int oraFine, int minFine, String titolo) {
        // Quest'operazione è detta "up cast"
        Evento e = new Seminario(oraInizio, minInizio, oraFine, minFine, titolo); // questa tecnica sfrutta il "poliformismo" delle classi e permette di assegnare un oggetto di tipo seminario (figlio) a un riferimento ad evento (padre) perché il seminario è figlio di evento 
        // ogni riferimento ad oggetto vuole un oggetto di quel tipo o un figlio di quel tipo. In questo caso, tramite cast esplicito converto il padre in figlio visto che il figlio non può accettare oggetti di tipo padre
        // "down cast"
        // Seminario s = (Seminario) e;
        for (Aula a : aule) {
            if(a.getNome().equals(aula)){
                a.addEvento(e);
                e.setAula(a);
                break;
            }
        }
    }

    public String[] elencaPrenotazioni(String aula) {
        String [] elencoEventi = null;
        for(int i = 0; i < numeroAule; i++){
            if(aule[i].getNome().equals(aula)){
                elencoEventi = aule[i].getEventiPrenotati();
                break;
            }
        }
        return elencoEventi;
    }

    @Override
    public String toJson() {
        return "";
    }

    @Override
    public Iterator iterator() { // serve ad iterare dentro prenotazione e non per iterare gualsiasi cosa quindi creo una classe interna ed anonima perché definirne un sarebbe eccessivo
        return new Iterator (){

            int prossimo = 0;
            @Override
            public boolean hasNext() { // essendo una classe innestata posso accedere a tutti gli attributi e metodi della classe principale. In questo caso mi interessa il vettore aule
                return aule[prossimo] != null && prossimo < aule.length;
            }

            @Override
            public Object next() {
                return aule[prossimo++].getNome(); // Restituisco il nome e non tutto l'oggetto perché tutto l'oggetto sarebbe superfluo
            }

        };
    }
}
