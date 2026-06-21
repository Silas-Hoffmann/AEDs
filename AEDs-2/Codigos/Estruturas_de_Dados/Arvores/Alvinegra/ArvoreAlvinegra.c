#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

struct No {
    int elemento;
    struct No* esq;
    struct No* dir;
    bool cor; // true para vermelho, false para preto
};

struct arvore {
    struct No* raiz;
};

struct No* criarNo(int x) {
    struct No* novo = (struct No*)malloc(sizeof(struct No));
    if (novo != NULL) {
        novo->elemento = x;
        novo->esq = NULL;
        novo->dir = NULL;
        novo->cor = true; // Por padrão, novos nós são vermelhos
    }
    return novo;
}
