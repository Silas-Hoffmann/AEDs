#include <stdio.h>
#include <stdlib.h>

typedef struct Celula {
    int elemento;
    struct Celula *prox;
} Celula;

typedef struct PilhaEncadeada {
    Celula *Topo;
} PilhaEncadeada;

Celula* nova_celula(int elemento) {
    Celula *nova = (Celula*) malloc(sizeof(Celula));
    nova->elemento = elemento;
    nova->prox = NULL;
    return nova;
}

void start (PilhaEncadeada *pilha) {
    pilha->Topo = nova_celula(0);
}

void inserir (PilhaEncadeada *pilha, int x) {
    Celula *nova = nova_celula(x);
    nova->elemento = x;
    nova->prox = pilha->Topo;
    pilha->Topo = nova;
}

int remover (PilhaEncadeada *pilha){
    if (pilha->Topo->prox == NULL){
        printf("Erro: Pilha Vazia!\n");
        exit(1);
    }
    Celula *tmp = pilha->Topo;
    pilha->Topo = pilha->Topo->prox;
    int elemento = pilha->Topo->elemento;

    tmp->prox = NULL;
    free(tmp);
    tmp = NULL;

    return elemento;
}

void mostrar (PilhaEncadeada *pilha){
    printf ("[ ");
    for (Celula *i = pilha->Topo; i!=NULL; i = i->prox){
        printf("%d ", i->elemento);
    }
    printf("]\n");
}

int main (){
    PilhaEncadeada pilha;

    start(&pilha);
    inserir(&pilha, 3);
    inserir(&pilha, 7);
    inserir(&pilha, 5);
    inserir(&pilha, 9);
    mostrar(&pilha); // [ 9 5 7 3 0 ]
    remover(&pilha);
    mostrar(&pilha);
}