// Selection Sort duplo
// esse metodo faz o mesmo numero de comparacoes, mas com menos repeticoes
// confira no final do codigo, um exemplo explicado

package SelectionsortDuplo;
import java.util.Scanner;

public class SelectionsortDuplo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // leitura do tamanho e do array
        System.out.print("Tamanho do array: ");
        int n = sc.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        // ordenacao dupla
        int men, mai, aux;
        for (int i = 0; i < n / 2; i++) { // ate a metade
            men = i;
            mai = n - i - 1;
            for (int j = i + 1; j < n - i; j++) { // escopo vai afunilando
                if (array[men] > array[j]) {
                    men = j;
                }
                if (array[mai] < array[j]) {
                    mai = j;
                }
            }
            aux = array[i];
            array[i] = array[men];
            array[men] = aux;
            if (mai == i) {
                mai = men;
            }
            aux = array[n - i - 1];
            array[n - i - 1] = array[mai];
            array[mai] = aux;
        }

        // exibicao
        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
        sc.close();
    }
}
/*
exemplo
8
0 6 2 5 3 8 9 1 -> 7 comparacoes com menor + 7 comparacoes com maior
0 6 2 5 3 8 1 9 -> 5 comparacoes com menor + 5 comparacoes com maior
0 1 2 5 3 6 8 9 -> 2 comparacoes com menor + 2 comparacoes com maior
0 1 2 3 5 6 8 9 -> resultado com 28 comparacoes ao todo

comparacao com execucao padrao:
8
0 6 2 5 3 8 9 1 -> 7 comparacoes com menor
0 6 2 5 3 8 9 1 -> 6 comparacoes com menor
0 1 2 5 3 8 9 6 -> 5 comparacoes com menor
0 1 2 5 3 8 9 6 -> 4 comparacoes com menor
0 1 2 3 5 8 9 6 -> 3 comparacoes com menor
0 1 2 3 5 8 9 6 -> 2 comparacoes com menor
0 1 2 3 5 6 9 8 -> 1 comparacoes com menor
0 1 2 3 5 6 8 9 -> resultado com 28 comparacoes ao todo
*/
