#include <stdio.h>
#include <stdlib.h>

typedef struct CelulaDupla {
    int elemento;
    struct CelulaDupla *prox;
    struct CelulaDupla *ant;
} CelulaDupla;

typedef struct ListaDuplaEncadeada {
    CelulaDupla *primeiro;
    CelulaDupla *ultimo;
} ListaDuplaEncadeada;

CelulaDupla *nova_celula (int elemento){
    CelulaDupla *nova = (CelulaDupla*) malloc(sizeof(CelulaDupla));
    nova->elemento = elemento;
    nova->prox = NULL;
    nova->ant = NULL;
    return nova; 
}

void start (ListaDuplaEncadeada *lista){
    lista->primeiro = nova_celula(0);
    lista->ultimo = lista->primeiro;
}

void inserirFim (ListaDuplaEncadeada *lista, int x){
    lista->ultimo->prox = nova_celula(x);
    lista->ultimo->prox->ant = lista->ultimo;
    lista->ultimo = lista->ultimo->prox;
}

void inserirInicio (ListaDuplaEncadeada *lista, int x){
    CelulaDupla *nova = nova_celula(x);
    nova->prox = lista->primeiro->prox;
    if (nova->prox!=NULL){
        nova->prox->ant = nova;
    }
    lista->primeiro->prox = nova;
    nova->ant = lista->primeiro;
    if (lista->primeiro == lista->ultimo){
        lista->ultimo = lista->primeiro->prox;
    }
}

void inserir (ListaDuplaEncadeada *lista, int x, int pos){
    CelulaDupla *nova = nova_celula(x);
    CelulaDupla *ele = lista->primeiro->prox;
    for (int i=1; i<pos && ele->prox!=NULL; i++, ele = ele->prox);
    nova->prox = ele->prox;
    if (nova->prox!=NULL){
        ele->prox->ant = nova;
    }
    ele->prox = nova;
    nova->ant = ele;
}

int removerFim (ListaDuplaEncadeada *lista){
    if (lista->ultimo == lista->primeiro){
        printf ("Lista vazia!");
        exit(1);
    }
    CelulaDupla *aux = lista->ultimo;
    lista->ultimo = lista->ultimo->ant;
    int elemento = aux->elemento;
    lista->ultimo->prox = NULL;
    aux->ant = NULL;
    free(aux);
    aux = NULL;
    return elemento;
}

int removerInicio(ListaDuplaEncadeada *lista){
    if (lista->ultimo == lista->primeiro){
        printf ("Lista vazia!");
        exit(1);
    }
    CelulaDupla *aux = lista->primeiro->prox;
    int elemento = aux->elemento;
    lista->primeiro->prox = aux->prox;
    aux->prox->ant = lista->primeiro;
    aux->prox = NULL;
    aux->ant = NULL;
    free(aux);
    aux = NULL;
    return elemento;
}

int remover(ListaDuplaEncadeada *lista, int pos){
    CelulaDupla *ele = lista->primeiro->prox;
    for (int i=0; i<pos && ele->prox!=NULL; i++, ele = ele->prox);
    int elemento = ele->elemento;
    ele->ant->prox = ele->prox;
    if (ele->prox!=NULL){
        ele->prox->ant = ele->ant;
    }
    ele->prox = NULL;
    ele->ant = NULL;
    free(ele);
    ele = NULL;
    return elemento;
}

void mostrar(ListaDuplaEncadeada *lista){
    printf ("[ ");
    for (CelulaDupla *ele = lista->primeiro; ele!=NULL; ele=ele->prox){
        printf ("%d ", ele->elemento);
    }
    printf ("]\n");
}

int main (){
    ListaDuplaEncadeada lista;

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