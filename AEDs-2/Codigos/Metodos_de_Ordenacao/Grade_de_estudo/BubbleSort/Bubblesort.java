public class Bubblesort {
    public static void swap (int[] vetor, int j) {
        int temp;
        temp = vetor[j];
        vetor[j] = vetor[j + 1];
        vetor[j + 1] = temp;
    }

    public static void bubbleSort(int vetor[], int tamanho) {
        int i, j;
        for (i = 0; i < tamanho - 1; i++) {
            int trocou = 0;
            for (j = 0; j < tamanho - i - 1; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    swap(vetor, j);
                    trocou = 1;
                }
            }
            if (trocou==0){
                break;
            }
        }
    }

    public static void main(String args[]) {
        int[] vetor = new int[] {5, 3, 4, 1, 2};
        int tamanho = vetor.length;
        System.out.print("Vetor antes: ");
        for (int i = 0; i < tamanho; i++){
            System.out.print("" + vetor[i]);
        }

        bubbleSort(vetor, tamanho);

        System.out.print("\nVetor depois: ");
        for (int i = 0; i < tamanho; i++){
            System.out.print("" + vetor[i]);
        }
    }
}
