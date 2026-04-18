package university;

public class Studente {
    private String nome;
    private int matricola;

    // insieme degli eami eseguiti dallo studente
    private Esame esami[] = new Esame [University.MAX_CORSI];
    
    /**
     * Costruttore della classe studente
     * @param nome nome dello studente
     * @param matricola matricola dello studente
     */
    public Studente(String nome, int matricola) {
        this.nome = nome;
        this.matricola = matricola;
    }

    /**
     * Metodo per memorizzare gli esami eseguiti dallo studente
     * @param codCorso codice del corso di cui è stato sostenuto l'esame
     * @param voto valutazione dell'esame, compreso tra 0-30.
     */
    public void faEsame(int codCorso, int voto){
        int i=0;
        while(esami[i]!=null) i++;
        voto = (voto <0 ? 0 : (voto > 30? 30:voto));
        esami[i] = new Esame(codCorso, voto);
    }

    /**
     * Calcola la media degli esami eseguiti dallo studente
     * @return media degli esami sotenuti, 0 se lo studente non ha sostenuto esami
     */
    public float getStudAvg(){
        float somma=0, cnt =0;
        for (Esame esame : esami) {
            if(esame!=null){
                somma+=esame.getVoto();
                cnt++;
            }
        }
        if(cnt==0) return 0;
        return somma/cnt;
    }

    /**
     * Conta a quanti corsi lo studente si è iscritto
     * @param corsi insieme dei corsi su cui bisogna effettuare la ricerca
     * @return numero di corsi a cui si è iscritto, può esser nullo
     */
    public int getNumIsc(Corso corsi[]){
        int cnt=0;
        for (Corso c : corsi) {
            if(c!= null){
                for (Studente s : c.getIscritti()) {
                    if(s == this){
                        cnt++;
                        break;
                    }
                }
            }
        }
        
        return cnt;
    }

    /**
     * Conta il numero di esami tentati
     * @return numero degli esami tentati
     */
    public int getNumTry(){
        int c=0;
        for (Esame esame : esami) {
            if(esame!=null) c++;
        }
        return c;
    }
    public Esame[] getEsami() {
        return esami;
    }

    public String getNome() {
        return nome;
    }

    public int getMatricola() {
        return matricola;
    }

}
