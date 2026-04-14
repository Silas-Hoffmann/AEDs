package lab05;

import java.util.*;
import java.io.*;

public class lab05 {
    static int[] array;

    public static void GerarArray() {
        Random rand = new Random();
        int tamanho = 10000;
        array = new int[tamanho];
        for (int i = 0; i < array.length; i++) {
            array[i] = rand.nextInt(10000) + 1;
        }
    }

    public static void QuickSortFirstPivot(int[] array, int left, int right) {
        int i = left, j = right, pivot = array[left];
        while (i <= j) {
            while (array[i] < pivot) {
                i++;
            }
            while (array[j] > pivot) {
                j--;
            }
            if (i <= j) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
                i++;
                j--;
            }
        }
        if (left < j) {
            QuickSortFirstPivot(array, left, j);
        }
        if (i < right) {
            QuickSortFirstPivot(array, i, right);
        }
    }

    public static void QuickSortLastPivot(int[] array, int left, int right) {
        int i = left, j = right, pivot = array[right];
        while (i <= j) {
            while (array[i] < pivot) {
                i++;
            }
            while (array[j] > pivot) {
                j--;
            }
            if (i <= j) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
                i++;
                j--;
            }
        }
        if (left < j) {
            QuickSortLastPivot(array, left, j);
        }
        if (i < right) {
            QuickSortLastPivot(array, i, right);
        }
    }

    public static void QuickSortRandomPivot(int[] array, int left, int right) {
        Random rand = new Random();
        int randomIndex = rand.nextInt(right - left + 1) + left;
        int i = left, j = right, pivot = array[randomIndex];
        while (i <= j) {
            while (array[i] < pivot) {
                i++;
            }
            while (array[j] > pivot) {
                j--;
            }
            if (i <= j) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
                i++;
                j--;
            }
        }
        if (left < j) {
            QuickSortRandomPivot(array, left, j);
        }
        if (i < right) {
            QuickSortRandomPivot(array, i, right);
        }
    }

    public static void QuickSortMedianOfThree(int[] array, int left, int right) {
        int i = left, j = right, pivot = array[(left + right) / 2];
        while (i <= j) {
            while (array[i] < pivot) {
                i++;
            }
            while (array[j] > pivot) {
                j--;
            }
            if (i <= j) {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
                i++;
                j--;
            }
        }
        if (left < j) {
            QuickSortMedianOfThree(array, left, j);
        }
        if (i < right) {
            QuickSortMedianOfThree(array, i, right);
        }
    }

    public static void SemiOrdenado(int[] array, int left, int right) {
        int meio = (array.length / 2) - 1;
        QuickSortMedianOfThree(array, 0, meio);
    }

    public static void main(String[] args) {
        java.io.File file = new java.io.File("Resultados_SemiOrdenado_t10000.csv");
        boolean escreverCabecalho = !file.exists();
        try (PrintWriter writer = new PrintWriter(new FileWriter(file, true))) {

            if (escreverCabecalho) {
                writer.println("FirstPivot,LastPivot,RandomPivot,MedianOfThree");
            }

            for (int i = 0; i < 10000; i++) {
                GerarArray();

                int[] baseSemi = array.clone();
                SemiOrdenado(baseSemi, 0, baseSemi.length - 1);

                long inicio, fim;
                long first, last, random, median;

                int[] copiaForFirst = baseSemi.clone();
                inicio = System.nanoTime();
                QuickSortFirstPivot(copiaForFirst, 0, copiaForFirst.length - 1);
                fim = System.nanoTime();
                first = fim - inicio;

                int[] copiaForLast = baseSemi.clone();
                inicio = System.nanoTime();
                QuickSortLastPivot(copiaForLast, 0, copiaForLast.length - 1);
                fim = System.nanoTime();
                last = fim - inicio;

                int[] copiaForRandom = baseSemi.clone();
                inicio = System.nanoTime();
                QuickSortRandomPivot(copiaForRandom, 0, copiaForRandom.length - 1);
                fim = System.nanoTime();
                random = fim - inicio;

                int[] copiaForMedian = baseSemi.clone();
                inicio = System.nanoTime();
                QuickSortMedianOfThree(copiaForMedian, 0, copiaForMedian.length - 1);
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