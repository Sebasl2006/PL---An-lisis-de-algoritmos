package controllers;

import java.util.Arrays;

public class SortMethods {

    public void sortBuble (int[] numeros){
        int[] copia = Arrays.copyOf(numeros, numeros.length);
        int n = numeros.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (numeros[i] > numeros[j]) {
                    int temp = numeros[i];
                    numeros[i] = numeros[j];
                    numeros[j] = temp;
                }
            }
        }

    }

    public void sortBubleMejorado (int[] numeros){
        int[] copia = Arrays.copyOf(numeros, numeros.length);
        int n = numeros.length;
        boolean swapped;
        for (int i = 0; i < n; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }

    }


    public void sortShell (int[] numeros){
        int[] copia = Arrays.copyOf(numeros, numeros.length);
        int n = numeros.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = numeros[i];
                int j;
                for (j = i; j >= gap && numeros[j - gap] > temp; j -= gap) {
                    numeros[j] = numeros[j - gap];
                }
                numeros[j] = temp;
            }
        }

    }


    public void MergeSort(int[] numeros){
        int[] copia = Arrays.copyOf(numeros, numeros.length);
        if (numeros.length < 2) {
            return;
        }
        int mid = numeros.length / 2;
        int[] left = Arrays.copyOfRange(numeros, 0, mid);
        int[] right = Arrays.copyOfRange(numeros, mid, numeros.length);

        MergeSort(left);
        MergeSort(right);

        merge(numeros, left, right);
    }

    private void merge(int[] numeros, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                numeros[k++] = left[i++];
            } else {
                numeros[k++] = right[j++];
            }
        }
        while (i < left.length) {
            numeros[k++] = left[i++];
        }
        while (j < right.length) {
            numeros[k++] = right[j++];
        }
    }

  

    
}
