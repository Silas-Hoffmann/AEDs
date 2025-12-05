import java.util.*;

public class fila {

    static void mostrar(int[] fila, int posicao) {
        for (int i = 0; i < posicao; i++) {
            System.out.print(fila[i] + " ");
        }
        System.out.println();
    }

    static void inserir(int[] fila, int[] posicao, int tamanho, Scanner sc) {
        if (posicao[0] >= tamanho) {
            System.out.println("Fila cheia");
            return;
        }
        System.out.print("Digite o valor a ser inserido: ");
        fila[posicao[0]] = sc.nextInt();
        posicao[0]++;
        mostrar(fila, posicao[0]);
    }

    static void remover(int[] fila, int[] posicao) {
        if (posicao[0] > 0) {
            for (int i = 0; i < posicao[0] - 1; i++) {
                fila[i] = fila[i + 1];
            }
            posicao[0]--;
            System.out.println("Elemento removido");
            if (posicao[0] == 0) {
                System.out.println("Fila vazia");
            } else {
                mostrar(fila, posicao[0]);
            }
        } else {
            System.out.println("Fila já está vazia");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o tamanho da fila: ");
        final int TAMANHO = sc.nextInt();
        int[] fila = new int[TAMANHO];
        int[] posicao = {0};

        while (true) {
            System.out.println("\n1 - Inserir");
            System.out.println("2 - Remover");
            System.out.println("3 - Mostrar");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> inserir(fila, posicao, TAMANHO, sc);
                case 2 -> remover(fila, posicao);
                case 3 -> mostrar(fila, posicao[0]);
                case 0 -> {
                    System.out.println("Saindo...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Opção inválida");
            }
        }
    }
}
