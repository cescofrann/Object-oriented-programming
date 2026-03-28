package it.polito.prenotazione;

/**
 * Classe per gestire le pronotazioni delle aule
 */
public class Prenotazione {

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

    public void prenotaIncontro(String aula, int oraInizio, int minInizio, int oraFine, int minFine) {
        Evento e = new Incontro(oraInizio, minInizio, oraFine, minFine);
        for (Aula a : aule) {
            if(a.getNome().equals(aula)){
                a.addEvento(e);
                break;
            }
        }
    }

    public void prenotaSeminario(String aula, int oraInizio, int minInizio, int oraFine, int minFine, String titolo) {
        Evento e = new Seminario(oraInizio, minInizio, oraFine, minFine, titolo); // questa tecnica è detta "poliformismo" e permette di assegnare un oggetto di tipo seminario a un riferimento ad evento perché il seminario è figlio di evento 
        for (Aula a : aule) {
            if(a.getNome().equals(aula)){
                a.addEvento(e);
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
}
