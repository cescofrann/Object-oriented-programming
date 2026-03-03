import it.polito.oop.auto.Car;

public class App {
    public static void main(String[] args) throws Exception {
        // it.polito.oop.auto.Car auto1 = new it.polito.oop.auto.Car();                
        
        Car auto1 = new Car();
        Car auto2 = new Car(2021, "BB123ZZ");
        
        auto1.setTarga("AA111YY");

        IO.println(auto1.getTarga() + " "+ auto1.getAnnoImmatricolazione());
        IO.println(auto2.getTarga() + " "+ auto2.getAnnoImmatricolazione());

        //  questo verifica se auto1 fa riferimento allo stesso indirizzo di memoria di auto2 e non se l'oggetto auto1 contiene le stesse informazioni dell'oggetto di auto2
        boolean uguali = auto1 == auto2;
        
        // uguali = auto1.equals(auto2);
        // Controllo se due oggetti contengono le stesse informazioni, stampa il risultato booleano
        IO.println(auto1.equals(auto2));

    }
}
