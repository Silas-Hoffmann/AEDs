#include <stdio.h>
#include <stdlib.h>

//--------------------------------
// estrutura da lista
typedef struct {
    int *array;
    int n;        // quantidade de elementos na lista
    int tamanho;  // tamanho máximo da lista
} Lista;

//--------------------------------
// construtor da lista
Lista* criarLista(int tamanho) {
    Lista *l = (Lista*) malloc(sizeof(Lista));
    l->array = (int*) malloc(tamanho * sizeof(int));
    l->n = 0;
    l->tamanho = tamanho;
    return l;
}

//--------------------------------
// metodos
int inserir(Lista *l, int valor, int posicao) {
    if (l->n >= l->tamanho) {
        printf("Erro: Lista cheia\n");
        return 0;
    }
    if (posicao < 0 || posicao > l->n) {
        printf("Erro: Posicao invalida\n");
        return 0;
    }

    // deslocar elementos (n - posicao) vezes
    for (int i = l->n; i > posicao; i--) {
        l->array[i] = l->array[i - 1];
    }

    l->array[posicao] = valor;
    l->n++;
    return 1;
}

int inserirInicio(Lista *l, int elemento) {
    if (l->n >= l->tamanho) {
        printf("Erro: Lista cheia\n");
        return 0;
    }

    // deslocar elementos n vezes
    for (int i = l->n; i > 0; i--) {
        l->array[i] = l->array[i - 1];
    }

    l->array[0] = elemento;
    l->n++;
    return 1;
}

int inserirFim(Lista *l, int elemento) {
    if (l->n >= l->tamanho) {
        printf("Erro: Lista cheia\n");
        return 0;
    }

    // nao precisa de deslocamento
    l->array[l->n++] = elemento;
    return 1;
}

int remover(Lista *l, int posicao, int *resp) {
    if (l->n == 0) {
        printf("Erro: Lista vazia\n");
        return 0;
    }
    if (posicao < 0 || posicao >= l->n) {
        printf("Erro: Posicao invalida\n");
        return 0;
    }

    *resp = l->array[posicao];
    l->n--;

    // deslocar elementos (n - posicao) vezes
    for (int i = posicao; i < l->n; i++) {
        l->array[i] = l->array[i + 1];
    }

    return 1;
}

int removerInicio(Lista *l, int *resp) {
    if (l->n == 0) {
        printf("Erro: Lista vazia\n");
        return 0;
    }

    *resp = l->array[0];
    l->n--;

    // desloca os elementos para sobrescrever a remocao
    for (int i = 0; i < l->n; i++) {
        l->array[i] = l->array[i + 1];
    }
    return 1;
}

int removerFim(Lista *l, int *resp) {
    if (l->n == 0) {
        printf("Erro: Lista vazia\n");
        return 0;
    }

    return (*resp = l->array[--l->n], 1); 
    // primeiro o "--" e depois o retorno
}

void mostrar(Lista *l) {
    printf("[ ");
    for (int i = 0; i < l->n; i++) {
        printf("%d ", l->array[i]);
    }
    printf("]\n");
}

//--------------------------------
// menu de escolhas de operacoes
int main() {
    int tam;
    printf("==== LISTA LINEAR ====\n");
    printf("Digite o tamanho da lista: ");
    scanf("%d", &tam);

    Lista *lista = criarLista(tam);
    int opcao = -1;

    while (opcao != 0) {
        printf("\nEscolha uma opcao:\n");
        printf("1 - Inserir no inicio\n");
        printf("2 - Inserir no fim\n");
        printf("3 - Inserir em uma posicao especifica\n");
        printf("4 - Remover no inicio\n");
        printf("5 - Remover no fim\n");
        printf("6 - Remover em uma posicao especifica\n");
        printf("7 - Mostrar a lista\n");
        printf("0 - Sair\n");
        scanf("%d", &opcao);

        int elemento, posicao, resp;
        switch (opcao) {
            case 1:
                printf("Digite um elemento: ");
                scanf("%d", &elemento);
                inserirInicio(lista, elemento);
                break;
            case 2:
                printf("Digite um elemento: ");
                scanf("%d", &elemento);
                inserirFim(lista, elemento);
                break;
            case 3:
                printf("Digite um elemento: ");
                scanf("%d", &elemento);
                printf("Digite a posicao: ");
                scanf("%d", &posicao);
                inserir(lista, elemento, posicao);
                break;
            case 4:
                if (removerInicio(lista, &resp)) {
                    printf("Removido: %d\n", resp);
                }
                break;
            case 5:
                if (removerFim(lista, &resp)) {
                    printf("Removido: %d\n", resp);
                }
                break;
            case 6:
                printf("Digite a posicao: ");
                scanf("%d", &posicao);
                if (remover(lista, posicao, &resp)) {
                    printf("Removido: %d\n", resp);
                }
                break;
            case 7:
                mostrar(lista);
                break;
            case 0:
                printf("Saindo...\n");
                break;
            default:
                printf("Opcao invalida\n");
        }
    }

    free(lista->array);
    free(lista);
    return 0;
}
