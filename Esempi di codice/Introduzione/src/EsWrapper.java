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
    }
}
