#include <stdio.h>
#include <stdlib.h>

typedef struct Celula {
    int elemento;
    struct Celula *prox;
}Celula;

typedef struct ListaEncadeada {
    Celula *primeiro;
    Celula *ultimo;
} ListaEncadeada;

Celula *nova_celula(int elemento) {
    Celula *nova = (Celula*) malloc(sizeof(Celula));
    nova->elemento = elemento;
    nova->prox = NULL;
    return nova;
}

void start(ListaEncadeada *lista) {
    lista->primeiro = nova_celula(0);
    lista->ultimo = lista->primeiro;
}

void inserirFim (ListaEncadeada *lista, int x) {
    lista->ultimo->prox = nova_celula(x);
    lista->ultimo = lista->ultimo->prox;
}

void inserirInicio (ListaEncadeada *lista, int x) {
    Celula *nova = nova_celula(x);
    nova->prox = lista->primeiro->prox;
    lista->primeiro->prox = nova;
    if (lista->primeiro == lista->ultimo){
        lista->ultimo = lista->primeiro->prox;
    }
}

void inserir (ListaEncadeada *lista, int x, int pos) {
    Celula *p = lista->primeiro;
    for (int i = 0; i < pos && p->prox != NULL; i++) {
        p = p->prox;
    }
    Celula *nova = nova_celula(x);
    nova->prox = p->prox;
    p->prox = nova;
    if (nova->prox == NULL) {
        lista->ultimo = nova;
    }
}

int removerInicio (ListaEncadeada *lista) {
    if (lista->primeiro == lista->ultimo){
        printf("Erro: lista vazia!\n");
        exit(1);
    }
    int elemento = lista->primeiro->prox->elemento;
    Celula *tmp = lista->primeiro->prox;
    lista->primeiro->prox = tmp->prox;
    tmp->prox = NULL;
    free(tmp);
    tmp = NULL;
    return elemento;
}

int removerFim (ListaEncadeada *lista) {
    if (lista->primeiro == lista->ultimo){
        printf("Erro: lista vazia!\n");
        exit(1);
    }
    Celula *penultimo = lista->primeiro;
    for (/**/; penultimo->prox != lista->ultimo; penultimo = penultimo->prox);
    int elemento = lista->ultimo->elemento;
    lista->ultimo = penultimo;
    penultimo = penultimo->prox;
    lista->ultimo->prox = NULL;
    free(penultimo);

    return elemento;
}

int remover (ListaEncadeada *lista, int pos) {
    if (lista->primeiro == lista->ultimo){
        printf("Erro: lista vazia!\n");
        exit(1);
    }
    Celula *p = lista->primeiro;
    for (int i = 0; i < pos && p->prox != NULL; i++) {
        p = p->prox;
    }
    Celula *remover = p->prox;
    p->prox = remover->prox;

    int removido = remover->elemento;
    remover->prox = NULL;
    free(remover);
    remover = NULL;

    return removido;
}


void mostrar (ListaEncadeada *lista) {
    printf ("[ ");
    for (Celula *i = lista->primeiro; i!=NULL; i = i->prox){
        printf ("%d ", i->elemento);
    }
    printf ("]\n");
}

int main (){
    ListaEncadeada lista;

    start(&lista);

    inserirInicio(&lista, 3);
    mostrar(&lista); // [ 0 3 ]

    inserirInicio(&lista, 7);
    mostrar(&lista); // [ 0 7 3 ]

    inserirFim(&lista, 5);
    mostrar(&lista); // [ 0 7 3 5 ]

    inserirFim(&lista, 9);
    mostrar(&lista); // [ 0 7 3 5 9 ]

    inserir(&lista, 2, 3);
    mostrar(&lista); // [ 0 7 3 5 2 9 ]

    inserir(&lista, 14, 1);
    mostrar(&lista); // [ 0 7 14 3 5 2 9 ]

    int removido = removerInicio(&lista);
    printf("Remover: %d\n", removido);
    mostrar(&lista); // [ 0 14 3 5 2 9 ]

    removido = removerFim(&lista);
    printf("Remover: %d\n", removido);
    mostrar(&lista); // [ 0 14 3 5 2 ]

    removido = remover(&lista, 2);
    printf("Remover: %d\n", removido);
    mostrar(&lista); // [ 0 14 3 2 ]

    return 0;
}