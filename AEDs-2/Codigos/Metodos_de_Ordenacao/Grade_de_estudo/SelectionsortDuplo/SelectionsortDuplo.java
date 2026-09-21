import java.util.Scanner;

public class SelectionsortDuplo {
    public static void selectionSortDuplo(int[] array) {
        for (int i = 0; i < array.length / 2; i++) {
            int menor = i;
            int maior = i;
            for (int j = i + 1; j < array.length - i; j++) {
                if (array[menor] > array[j]) menor = j;
                if (array[maior] < array[j]) maior = j;
            }
            int auxiliar = array[i];
            array[i] = array[menor];
            array[menor] = auxiliar;
            if (maior == i) maior = menor;
            auxiliar = array[array.length - i - 1];
            array[array.length - i - 1] = array[maior];
            array[maior] = auxiliar;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // leitura do tamanho e do array
        System.out.print("Tamanho do array: ");
        int n = sc.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        selectionSortDuplo(array);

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
