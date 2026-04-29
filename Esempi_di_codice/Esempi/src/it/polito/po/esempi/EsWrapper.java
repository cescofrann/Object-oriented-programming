package it.polito.po.esempi;
public class EsWrapper {

    public static void main(String[] args) {
        // Classi wrapper: Classi che permettono l'utilizzo di dati primitivi attraverso oggetti
        // Integer obj = new Integer(88);
        // String s = obj.toString();
        // int i = obj.intValue();
        
        // int j = Integer.parseInt("99");
        // int k = (new Integer(99)).intValue(); 
        
        Integer i = new Integer(25);
        Integer j = new Integer(34);
        Integer sum = new Integer(i.intValue() + j.intValue());


        // L'utilizzo della classe wrapper Integer come le 3 righe sopra è deprecato. Infatti attualmente si utilizza l'autoboxing ovvero una semplificazione puramente a livello di scrittura che genera comunque un oggetto tramite costruttore e chiamata classica allo stack. 
        Integer i2 = 25;
        Integer j2 = 34;
        Integer sum2 = i2 + j2 + sum;


        // Si possono anche utilizzare metodi statici che attingono ad un pool di oggetti già creati. Questo risparima risorse 
        Integer i3 = Integer.valueOf(25);
        Integer j3 = Integer.valueOf(26);
        i3= i3+j3; // La classe integer è immutabile. Ciò, significa che i suoi attributi non possono cambiare valore ma possono esser comunque sovrascritti. Infatti, in questo caso nell'oggetto i3 non viene modificato il campo da 25 a 51 ma viene sovrascritto interamente l'oggetto con uno nuovo estratto dal pool il cui valore è 51ò
    }
}
