package Quicksort;
import java.util.Arrays;

public class Quicksort {
    static int arranjo[] = {37, 4, 22, 48, 9, 31, 15, 2, 44, 28};

    public static void swap (int i, int j){
        int aux = arranjo[i];
        arranjo[i] = arranjo[j];
        arranjo[j] = aux;
    }

    public static void quicksort_function (int esquerda, int direita){
        int i = esquerda, j = direita;
        int pivo = arranjo[(esquerda + direita) / 2];
        while (i<=j){
            while(arranjo[i] < pivo){
                i++;
            }
            while(arranjo[j] > pivo){
                j--;
            }
            if (i<=j){
                swap(i,j);
                i++;
                j--;
            }
        }
        if (esquerda < j){
            quicksort_function(esquerda, j);
        }
        if (direita > i){
            quicksort_function(i, direita);
        }
    }

    public static void main(String args[]){
        System.out.println("antes: " + Arrays.toString(arranjo));
        quicksort_function(0, arranjo.length - 1);
        System.out.println("depois: " + Arrays.toString(arranjo));
    }

}
