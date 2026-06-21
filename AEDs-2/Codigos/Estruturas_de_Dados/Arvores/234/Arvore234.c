#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

struct No {
    int chaves[3]; // Máximo de 3 chaves em um nó (para ter até 4 filhos)
    struct No* filhos[4]; // Ponteiros para até 4 filhos
    int numChaves; // Quantidade atual de chaves no nó
    bool folha; // Verdadeiro se for um nó folha
};

struct arvore {
    struct No* raiz;
};

struct No* criarNo() {
    struct No* novo = (struct No*)malloc(sizeof(struct No));
    if (novo != NULL) {
        novo->numChaves = 0;
        novo->folha = true;
        for (int i = 0; i < 4; i++) {
            novo->filhos[i] = NULL;
        }
    }
    return novo;
}
