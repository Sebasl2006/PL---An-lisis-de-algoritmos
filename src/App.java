import java.util.List;
import java.util.concurrent.Callable;

import controllers.SortMethods;
import models.Results;

public class App {
    public static void main(String[] args) throws Exception {


        int[] originalArray = generate(250000);

        int[] array1000 = new int[1000];
        System.arraycopy(originalArray, 0, array1000, 0, 1000);

        int[]  array5000 = new int[5000];
        System.arraycopy(originalArray, 0, array5000, 0, 5000);

         int[]  array10000 = new int[10000];
        System.arraycopy(originalArray, 0, array10000, 0, 10000);

        int[] array100000 = new int[100000];
        System.arraycopy(originalArray, 0, array100000, 0, 100000);
        int[] [] arrays = {array1000 , array5000 , array10000, array100000, originalArray};
        SortMethods sorter = new SortMethods();
        for (int[] array : arrays) {
            int size = array.length;
            Callable<Void> fuCallable = () -> {
                sorter.sortBuble(array);
                return null;
            };
            Results results = BenchMarking.medir_tiempo(fuCallable , size , "Bubble Sort");
            System.out.println(results);
            
        }

        System.out.println("---------------------------------------------------");
        for (int[] array : arrays) {
            int size = array.length;
            Callable<Void> fuCallable = () -> {
                sorter.sortBubleMejorado(array);
                return null;
            };
            Results results = BenchMarking.medir_tiempo(fuCallable , size , "Bubble Sort Mejorado");
            System.out.println(results);
            
        }

        System.out.println("---------------------------------------------------");
        for (int[] array : arrays) {
            int size = array.length;
            Callable<Void> fuCallable = () -> {
                sorter.sortShell(array);
                return null;
            };
            Results results = BenchMarking.medir_tiempo(fuCallable , size , "Shell Sort");
            System.out.println(results);
            
        }


        System.out.println("---------------------------------------------------");
        for(int[] array : arrays) {
            int size = array.length;
            Callable<Void> fuCallable = () -> {
                sorter.MergeSort(array);
                return null;
            };
            Results results = BenchMarking.medir_tiempo(fuCallable , size , "Merge Sort");
            System.out.println(results);
            
        }

        // long inicio= System.nanoTime();
        // for (int i = 0; i < 100000; i++) {
        //     String s = "Numero: "+ i;
        //     System.out.println(s);

            
        // }
        // long fin = System.nanoTime();
        // System.out.println("Tiempo transcurrido" + (fin-inicio) + "nano segundos" );
        // System.out.println("Tiempo transcurrido " + (fin-inicio) / 1_000_000_000.0 + " Segundos");
        // Results results = new Results(1, "Imprimir 10000 numeros", (fin-inicio)/1_000_000_000.0);
        // System.out.println(results);

        Callable<Void> fuCallable = () ->{
            funcion1();
            return null;
        };

        // Results s =BenchMarking.medir_tiempo(fuCallable);
        // System.out.println(s);
    }

    public static void funcion1(){
        for (int i = 0; i < 100000; i++) {
            String r = "Numero: " + i;
            System.out.println(r);
            
        }
    }

    public static int[] generate( int size){
        int[] numeros = new int[size];
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int) (Math.random() * 10000);
            
        }
        return numeros;
    }
}
