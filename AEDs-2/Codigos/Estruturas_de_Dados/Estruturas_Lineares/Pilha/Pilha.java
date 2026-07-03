package Pilha;
import java.util.*;

public class Pilha {
    static void mostrar(int[] pilha, int posicao) {
        if (posicao == 0) {
            System.out.println("Pilha vazia");
            return;
        }
        for (int i = 0; i < posicao; i++) {
            System.out.print(pilha[i] + " ");
        }
        System.out.println();
    }

    static void inserir(int[] pilha, int[] posicao, int tamanho, Scanner sc) {
        if (posicao[0] >= tamanho) {
            System.out.println("Pilha cheia");
            return;
        }
        System.out.print("Digite o valor a ser inserido: ");
        pilha[posicao[0]] = sc.nextInt();
        posicao[0]++;
        mostrar(pilha, posicao[0]);
    }

    static void remover(int[] pilha, int[] posicao) {
        if (posicao[0] > 0) {
            posicao[0]--;
            System.out.println("Elemento removido");
            mostrar(pilha, posicao[0]);
        } else {
            System.out.println("Pilha vazia");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Tamanho da pilha: ");
        int tamanho = sc.nextInt();

        int[] pilha = new int[tamanho];
        int[] posicao = {0}; // simulando passagem por referência

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\nEscolha uma opcao:");
            System.out.println("1 - Inserir");
            System.out.println("2 - Remover");
            System.out.println("3 - Mostrar a pilha");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> inserir(pilha, posicao, tamanho, sc);
                case 2 -> remover(pilha, posicao);
                case 3 -> mostrar(pilha, posicao[0]);
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opcao invalida");
            }
        }

        sc.close();
    }
}

