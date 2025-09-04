#include <stdio.h>

void mostrar (int* fila, int* posicao) {
    for (int i = 0; i < *posicao; i++) {
        printf("%d ", fila[i]);
    }
}

void inserir (int* fila, int* posicao, int tamanho) {
    if (*posicao >= tamanho) {
        printf ("Fila cheia\n");
        return;
    }
    printf ("Digite o valor a ser inserido: ");
    scanf ("%d", &fila[*posicao]);
    (*posicao)++;
    mostrar(fila, posicao);
}

void remover (int* fila, int* posicao) {
    if (*posicao != 1) {
        for (int i = 0; i < *posicao - 1; i++) {
            fila[i] = fila[i + 1];
        }
    }
    (*posicao)--;
    printf ("Elemento removido\n");
    if (*posicao == 0) {
        printf ("Fila vazia\n");
    } else {
        mostrar(fila, posicao);
    }
}

int main () {
    int tamanho;
    printf ("Tamanho da fila: ");
    scanf ("%d", &tamanho);
    int fila[tamanho];
    int posicao = 0;

    int opcao = -1;
    while (opcao != 0) {
        printf("\nEscolha uma opcao:\n");
        printf("1 - Inserir\n");
        printf("2 - Remover\n");
        printf("3 - Mostrar a fila\n");
        printf("0 - Sair\n");
        scanf("%d", &opcao);

        switch (opcao) {
            case 1:
                inserir(fila, &posicao, tamanho);
                break;
            case 2:
                remover(fila, &posicao);
                break;
            case 3:
                mostrar(fila, &posicao);
                break;
            case 0:
                break;
            default:
                printf("Opcao invalida\n");
                break;
        }

    }
    return 0;
}