import java.util.Scanner;

public class Mergesort {

    public static void intercalar(int[] array, int esq, int meio, int dir) {
        int nEsq = (meio + 1) - esq;
        int nDir = dir - meio;

        int[] arrayEsq = new int[nEsq + 1];
        int[] arrayDir = new int[nDir + 1];

        // Copiar elementos para o subarray esquerdo
        for (int iEsq = 0; iEsq < nEsq; iEsq++) {
            arrayEsq[iEsq] = array[esq + iEsq];
        }

        // Copiar elementos para o subarray direito
        for (int iDir = 0; iDir < nDir; iDir++) {
            arrayDir[iDir] = array[meio + 1 + iDir];
        }

        // Colocar sentinelas
        arrayEsq[nEsq] = Integer.MAX_VALUE;
        arrayDir[nDir] = Integer.MAX_VALUE;

        // Intercalação
        int iEsq = 0, iDir = 0;
        for (int i = esq; i <= dir; i++) {
            if (arrayEsq[iEsq] <= arrayDir[iDir]) {
                array[i] = arrayEsq[iEsq++];
            } else {
                array[i] = arrayDir[iDir++];
            }
        }
    }

    public static void MergeSort(int[] array, int esq, int dir) {
        if (esq < dir) {
            int meio = (esq + dir) / 2;
            MergeSort(array, esq, meio);
            MergeSort(array, meio + 1, dir);
            intercalar(array, esq, meio, dir);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o tamanho do vetor: ");
        int n = sc.nextInt();
        int[] array = new int[n];

        System.out.println("Digite os elementos:");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        MergeSort(array, 0, n - 1);

        System.out.println("Vetor ordenado:");
        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        sc.close();
    }
}
