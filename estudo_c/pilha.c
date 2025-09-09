#include <stdio.h>

void mostrar (int* pilha, int* posicao) {
    for (int i = 0; i < *posicao; i++) {
        printf("%d ", pilha[i]);
    }
}

void inserir (int* pilha, int* posicao, int tamanho) {
    if (*posicao >= tamanho) {
        printf ("pilha cheia\n");
        return;
    }
    printf ("Digite o valor a ser inserido: ");
    scanf ("%d", &pilha[*posicao]);
    (*posicao)++;
    mostrar(pilha, posicao);
}

void remover (int* pilha, int* posicao) {
    if (*posicao != 0) {
        (*posicao)--;
        printf ("Elemento removido\n");
        mostrar(pilha, posicao);
    } else {
        printf ("pilha vazia\n");
    }
}

int main (){
    int tamanho;
    printf ("Tamanho da pilha: ");
    scanf ("%d", &tamanho);
    int pilha[tamanho];
    int posicao = 0;

    int opcao = -1;
    while (opcao != 0) {
        printf("\nEscolha uma opcao:\n");
        printf("1 - Inserir\n");
        printf("2 - Remover\n");
        printf("3 - Mostrar a pilha\n");
        printf("0 - Sair\n");
        scanf("%d", &opcao);

        switch (opcao) {
            case 1:
                inserir(pilha, &posicao, tamanho);
                break;
            case 2:
                remover(pilha, &posicao);
                break;
            case 3:
                mostrar(pilha, &posicao);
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