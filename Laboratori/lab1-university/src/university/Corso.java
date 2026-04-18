package university;

public class Corso {
    public final int MAX_PARTECIPANTI = 100;
    
    private String titolo;
    private String nomeResp;
    private int codCorso;
    
    // Insieme degli studenti iscritti al corso
    private Studente iscritti[] = new Studente[MAX_PARTECIPANTI];
    
    /**
     * Iscrive uno studente a questo corso
     * @param stud riferimento allo studente che dev'essere iscritto al corso
    */
    public void iscrizione(Studente stud) {
        int i=0;
        while(i<iscritti.length && iscritti[i] != null){
            i++;
        }
        iscritti[i]=stud;
    }
    
    /**
     * Costruttore della classe Corso
     * @param nomeCorso nome del corso
     * @param nomeResp nome del responsabile corso
    */
    public Corso(String nomeCorso, String nomeResp, int codCorso) {
        titolo = nomeCorso;
        this.nomeResp = nomeResp;
        this.codCorso = codCorso;
     }        

     public String getTitolo() {
        return titolo;
    }
    
    public String getNomeResp() {
        return nomeResp;
    }
    
    public Studente[] getIscritti() {
        return iscritti;
    }
    
    public int getCodCorso() {
        return codCorso;
    }
}
