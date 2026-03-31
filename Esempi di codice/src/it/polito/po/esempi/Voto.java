package it.polito.po.esempi;

// classe "immutable"
public class Voto { // questa classe è del tipo "immutabile" perché dopo che è stata creata non c'è alcun metodo che la modifichi

    private int voto;
    private boolean lode;
    private static Voto pool[] = new Voto[32];

    public Voto(int voto, boolean lode){
        this.voto = voto;
        this.lode = lode;
    }

    // L'array pool definisce l'insieme di voti possibili compresi tra 0-31 dove 31 è la lode. La duplicazione di oggetti viene evitata
    public static Voto getVoto(int voto, boolean lode){
        if(voto < 0 || voto > 30){
            return null;
        }
        if(voto != 30 && lode){
            return null;
        }
        int indice=voto+(lode?1:0);
        if(pool[indice]==null){
            pool[indice] = new Voto(voto, lode);
        }
        return pool[indice];
    }

    public String toString(){
        return "Voto: " + voto + (lode? "e lode":"");
    }
}
