#include <stdio.h>
#include <stdlib.h>

typedef struct CelulaDupla {
    int elemento;
    struct CelulaDupla *prox;
    struct CelulaDupla *ant;
} CelulaDupla;

CelulaDupla *novaCelulaDupla(int elemento) {
    CelulaDupla *nova = (CelulaDupla *)malloc(sizeof(CelulaDupla));
    nova->elemento = elemento;
    nova->ant = nova->prox = NULL;
    return nova;
}

CelulaDupla * primeiro = NULL;

void inserirFim(int x) {
    CelulaDupla *nova = novaCelulaDupla(x);
    if (primeiro == NULL) {
        // lista vazia -> novo elemento vira primeiro
        primeiro = nova;
        primeiro->prox = NULL;
        primeiro->ant = NULL;
        return;
    }

    CelulaDupla *ultimo = primeiro;
    while (ultimo->prox != NULL) {
        ultimo = ultimo->prox;
    }
    ultimo->prox = nova;
    nova->ant = ultimo;
    nova->prox = NULL;
}

int main (){
    int x;
    while (printf("Digite o valor: ") && scanf("%d",&x) && x>0){
        inserirFim(x);
    }
    return 0;
}