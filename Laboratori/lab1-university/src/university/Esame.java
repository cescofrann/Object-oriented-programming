package university;

public class Esame {
    private int voto;
    private int codCorso;
    
    public Esame(int codCorso, int voto) {
        this.voto = voto;
        this.codCorso = codCorso;
    }

    public int getVoto() {
        return voto;
    }

    public int getCodCorso() {
        return codCorso;
    }

}
