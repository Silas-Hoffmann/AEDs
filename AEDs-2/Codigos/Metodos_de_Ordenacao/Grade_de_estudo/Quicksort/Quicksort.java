import java.util.Arrays;

public class Quicksort {
    public static void swap (int[] arranjo, int i, int j){
        int aux = arranjo[i];
        arranjo[i] = arranjo[j];
        arranjo[j] = aux;
    }

    public static void quicksort_function (int[] arranjo, int esquerda, int direita){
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
                swap(arranjo, i,j);
                i++;
                j--;
            }
        }
        if (esquerda < j){
            quicksort_function(arranjo, esquerda, j);
        }
        if (direita > i){
            quicksort_function(arranjo, i, direita);
        }
    }

    public static void main(String args[]){
        int[] arranjo = {37, 4, 22, 48, 9, 31, 15, 2, 44, 28};
        System.out.println("antes: " + Arrays.toString(arranjo));
        quicksort_function(arranjo, 0, arranjo.length - 1);
        System.out.println("depois: " + Arrays.toString(arranjo));
    }

}
