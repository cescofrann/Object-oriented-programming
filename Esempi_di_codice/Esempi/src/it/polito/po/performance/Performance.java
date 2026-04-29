package it.polito.po.performance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Performance {
    Map<String, Runnable> algoritmi = new HashMap<>();
    Map <String, List<Long>> results; 
    
    public static long measure(Runnable algo){
        long t0 = System.currentTimeMillis();
        algo.run();
        long t1 = System.currentTimeMillis();
        
        return t1-t0;
    }
    
    public void addAlgorithm(String name, Runnable alg) {
        // Objects.requireNonNull(alg); Scatena un eccezione se nullo
        if(name == null || name.length() == 0 || alg == null){
            throw new IllegalArgumentException();
        }
        algoritmi.put(name, alg);
    }
    
    public Map<String, Long> measureAll() {
        Map<String, Long> result = new HashMap<>();

        // Siccome le mappe non sono collection e quindi non estendono collection, non possono esser lette direttamente tramite for devo utilizzare tecniche alterntive come:

        // Opzione 1: scorrimento sul keySet
        // for(String name: algoritmi.keySet()){ // Il metodo keySet sertituisce un set di tutte le chiavi, che è una collection quindi può esser letto tramite for 
        //     Runnable alg = algoritmi.get(name);
        //     result.put(name, measure(alg));
        // }

        // Opzione 2: scorrimento sulle entry
        // for(Map.Entry<String, Runnable> e : algoritmi.entrySet()){ // entrySet restituisce una collection composta da Map.Entry. Entry è una classe annidata di Map e rappresenta l'accoppiata. Essendo una collection posso scorrerla e contenendo "Entry" posso accedere direttamente ai valori che la compongono
        //     long t = measure(e.getValue());
        //     result.put(e.getKey(), t);
        // }   
        
        // Opzione 3: scorrimento con foreach di Map
        algoritmi.forEach((k,v) -> result.put(k, measure(v))); // Chiede come argomento un oggetto che estenda L'interfaccia BiConsumer chi si aspetta 2 parametri. Facendo parte della famiglia dei consumer è un'interfaccia funzionale che possiamo gestire con una lambda exression
        
        return result;
    }

    public Map<String, List<Long>> collectMeasures(int repetition){
        Map <String, List<Long>> collection = new HashMap<>();
        // Opzione 1: 
        // algoritmi.forEach((k,v) ->{
        //     List<Long> l= new ArrayList<>();
        //     for(int i = 0; i<n; i++){
        //         l.add(measure(v));
        //     }
        //     collection.put(k, l);
        // }); 
        // Questa soluzione presenta delle criticità come per esempio la possibilità che in un certo momento il mio pc stia effettuando dei calcoli in background e parallelamente testando n volte un dato algortimo. Bene, così facendo quell'algortimo sarà testato in condizioni svantaggiose rispetto agli altri che potrebbero esser eseguiti in momenti "liberi".

        // Opzione 2:
        for(int i = 0; i<repetition; i++){
            algoritmi.forEach((label,alg) -> {
                if(!collection.containsKey(label)){
                    collection.put(label, new ArrayList<>()); // se non esiste la Entry la creo. Non devo specificare che il tipo di ArrayList perché lo sa già dalla specifica del parametro
                }
                collection.get(label).add(measure(alg));
            }); // Quest'opzione è più robusta perché se in un certo momento il pc efettuasse calcoli in background questo avrebbe effetto su più algoritmi e per poche itereazioni dello stesso 
        }
        this.results = collection;
        return collection;
    }


    public Map<String, Statistics> statistics(){
        Map <String, Statistics> res = new HashMap<>();
        
        for(Map.Entry<String, List<Long>> e: results.entrySet()){
            long min = Long.MAX_VALUE;
            long max = Long.MIN_VALUE;
            double sum = 0;
            
            for(Long misura: e.getValue()){
                min = min > misura? misura:min;
                max = max < misura? misura:max; 
                sum += misura;
            }

            long avg = (long) sum/e.getValue().size();
            Statistics stat = new Statistics(min, max, avg);

            res.put(e.getKey(), stat);
        }
        
        return res;
    }

}

