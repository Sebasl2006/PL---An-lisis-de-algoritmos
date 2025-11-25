import java.util.concurrent.Callable;

import models.Results;

public class BenchMarking {

    public static Results medir_tiempo( Callable func, int sampleSize, String functionName  ){
        try {

        long inicio= System.nanoTime();
        func.call();
        long fin = System.nanoTime();
        Results results = new Results(sampleSize, functionName , (fin-inicio)/1_000_000_000.0);
        return results;
          
            
        } catch (Exception e) {
            throw new RuntimeException("Error midiendo tiempo" , e);
        }
    }
    
}
