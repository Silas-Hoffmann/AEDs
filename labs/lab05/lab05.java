package lab05;
import java.util.*;
import java.io.*;

public class lab05 {
    static int[] array;

    public static void GerarArray(){
        Random rand = new Random();
        int tamanho = 10000;
        array = new int[tamanho];
        for(int i = 0 ; i < array.length ; i++){
            array[i] = rand.nextInt(10000)+1;
        }
    }

    public static void QuickSortFirstPivot(int[] array , int left , int right){
        int i=left, j=right, pivot=array[left];
        while (i<=j){
            while (array[i]<pivot){
                i++;
            }
            while (array[j]>pivot){
                j--;
            }
            if (i<=j){
                int temp=array[i];
                array[i]=array[j];
                array[j]=temp;
                i++;
                j--;
            }
        }
        if (left<j){
            QuickSortFirstPivot(array, left, j);
        }
        if (i<right){
            QuickSortFirstPivot(array, i, right);
        }
    }

    public static void QuickSortLastPivot(int[] array , int left , int right){
        int i=left, j=right, pivot=array[right];
        while (i<=j){
            while (array[i]<pivot){
                i++;
            }
            while (array[j]>pivot){
                j--;
            }
            if (i<=j){
                int temp=array[i];
                array[i]=array[j];
                array[j]=temp;
                i++;
                j--;
            }
        }
        if (left<j){
            QuickSortLastPivot(array, left, j);
        }
        if (i<right){
            QuickSortLastPivot(array, i, right);
        }
    }

    public static void QuickSortRandomPivot(int[] array , int left , int right){
        Random rand = new Random();
        int randomIndex = rand.nextInt(right - left + 1) + left;
        int i=left, j=right, pivot=array[randomIndex];
            while (i<=j){
                while (array[i]<pivot){
                    i++;
                }
                while (array[j]>pivot){
                    j--;
                }
                if (i<=j){
                    int temp=array[i];
                    array[i]=array[j];
                    array[j]=temp;
                    i++;
                    j--;
                }
            }
            if (left<j){
                QuickSortRandomPivot(array, left, j);
            }
            if (i<right){
                QuickSortRandomPivot(array, i, right);
            }
        }

    public static void QuickSortMedianOfThree(int[] array , int left , int right){
        int i=left, j=right, pivot=array[(left+right)/2];
        while (i<=j){
            while (array[i]<pivot){
                i++;
            }
            while (array[j]>pivot){
                j--;
            }
            if (i<=j){
                int temp=array[i];
                array[i]=array[j];
                array[j]=temp;
                i++;
                j--;
            }
        }
        if (left<j){
            QuickSortMedianOfThree(array, left, j);
        }
        if (i<right){
            QuickSortMedianOfThree(array, i, right);
        }
    }

    public static void main(String[] args) {
        java.io.File file = new java.io.File("Resultados.csv");
        boolean escreverCabecalho = !file.exists();
        try (PrintWriter writer = new PrintWriter(new FileWriter(file, true))) {

            if (escreverCabecalho) {
                writer.println("FirstPivot,LastPivot,RandomPivot,MedianOfThree");
            }

            for (int i = 0; i < 10000; i++) {
                GerarArray();

                int[] copia1 = array.clone();
                int[] copia2 = array.clone();
                int[] copia3 = array.clone();
                int[] copia4 = array.clone();

                long inicio, fim;
                long first, last, random, median;

                inicio = System.nanoTime();
                QuickSortFirstPivot(copia1, 0, copia1.length - 1);
                fim = System.nanoTime();
                first = fim - inicio;

                inicio = System.nanoTime();
                QuickSortLastPivot(copia2, 0, copia2.length - 1);
                fim = System.nanoTime();
                last = fim - inicio;

                inicio = System.nanoTime();
                QuickSortRandomPivot(copia3, 0, copia3.length - 1);
                fim = System.nanoTime();
                random = fim - inicio;

                inicio = System.nanoTime();
                QuickSortMedianOfThree(copia4, 0, copia4.length - 1);
                fim = System.nanoTime();
                median = fim - inicio;

                writer.println(first + "," + last + "," + random + "," + median);

                System.out.println("Execução " + (i + 1) + " concluída!");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}