#include <stdio.h>
#include <stdlib.h>

typedef struct Celula {
    int elemento;
    struct Celula *prox;
} Celula;

typedef struct FilaEncadeada{
    Celula *primeiro;
    Celula *ultimo;
} FilaEncadeada;

Celula* nova_celula(int elemento) {
    Celula *nova = (Celula*) malloc(sizeof(Celula));
    nova->elemento = elemento;
    nova->prox = NULL;
    return nova;
}

void start(FilaEncadeada *fila) {
    fila->primeiro = nova_celula(0);
    fila->ultimo = fila->primeiro;
}

void inserir(FilaEncadeada *fila, int x) {
    fila->ultimo->prox = nova_celula(x);
    fila->ultimo = fila->ultimo->prox;
}

int remover(FilaEncadeada *fila) {
    if (fila->primeiro == fila->ultimo) {
        printf("Erro: Fila Vazia!\n");
        exit(1); // similar ao throw Exception
    }

    Celula *tmp = fila->primeiro;
    fila->primeiro = fila->primeiro->prox;
    int elemento = fila->primeiro->elemento; 
    
    tmp->prox = NULL; // Desconecta
    free(tmp); // Libera a memória
    tmp = NULL;

    return elemento;
}


void mostrar(FilaEncadeada *fila) {
    printf("[ ");
    for (Celula *i = fila->primeiro->prox; i != NULL; i = i->prox) {
        printf("%d ", i->elemento);
    }
    printf("]\n");
}

int main() {
    FilaEncadeada fila; // Declara a fila
    
    start(&fila);

    inserir(&fila, 3);
    inserir(&fila, 7);
    inserir(&fila, 5);
    inserir(&fila, 9);

    mostrar(&fila); // [ 3 7 5 9 ]

    remover(&fila); 
    mostrar(&fila);

    return 0;
}