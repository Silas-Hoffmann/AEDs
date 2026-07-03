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
        for (int i = 0; i < 3; i++) {
            novo->chaves[i] = 0;
        }
        novo->numChaves = 0;
        novo->folha = true;
        for (int i = 0; i < 4; i++) {
            novo->filhos[i] = NULL;
        }
    }
    return novo;
}

struct arvore* criarArvore(void) {
    struct arvore* arv = (struct arvore*)malloc(sizeof(struct arvore));
    if (arv != NULL) {
        arv->raiz = NULL;
    }
    return arv;
}

static void liberarNo_rec(struct No* i) {
    if (i != NULL) {
        for (int j = 0; j <= i->numChaves; j++) {
            liberarNo_rec(i->filhos[j]);
        }
        free(i);
    }
}

void liberarArvore(struct arvore* arv) {
    if (arv == NULL) {
        fprintf(stderr, "Erro na chamada de liberarArvore: arvore nula!\n");
        return;
    }

    liberarNo_rec(arv->raiz);
    arv->raiz = NULL;
}

static int contarChaves_rec(struct No* i) {
    if (i == NULL) {
        return 0;
    }

    int total = i->numChaves;
    if (!i->folha) {
        for (int j = 0; j <= i->numChaves; j++) {
            total += contarChaves_rec(i->filhos[j]);
        }
    }
    return total;
}

static void armazenarCentral_rec(struct No* i, int* vetor, int* posicao) {
    if (i != NULL) {
        for (int j = 0; j < i->numChaves; j++) {
            armazenarCentral_rec(i->filhos[j], vetor, posicao);
            vetor[*posicao] = i->chaves[j];
            (*posicao)++;
        }
        armazenarCentral_rec(i->filhos[i->numChaves], vetor, posicao);
    }
}

static bool pesquisar_rec(int x, struct No* i) {
    if (i == NULL) {
        return false;
    }

    int pos = 0;
    while (pos < i->numChaves && x > i->chaves[pos]) {
        pos++;
    }

    if (pos < i->numChaves && x == i->chaves[pos]) {
        return true;
    }

    if (i->folha) {
        return false;
    }

    return pesquisar_rec(x, i->filhos[pos]);
}
bool pesquisar(struct arvore* arv, int x) {
    if (arv == NULL) {
        fprintf(stderr, "Erro na chamada de pesquisar: arvore nula!\n");
        return false;
    }

    return pesquisar_rec(x, arv->raiz);
}

static void dividirFilho(struct No* pai, int indiceFilho) {
    struct No* cheio = pai->filhos[indiceFilho];
    struct No* novo = criarNo();

    if (pai == NULL || cheio == NULL || novo == NULL || cheio->numChaves != 3) {
        fprintf(stderr, "Erro na chamada de dividirFilho!\n");
        if (novo != NULL) {
            free(novo);
        }
        return;
    }

    novo->folha = cheio->folha;
    novo->numChaves = 1;
    novo->chaves[0] = cheio->chaves[2];

    if (!cheio->folha) {
        novo->filhos[0] = cheio->filhos[2];
        novo->filhos[1] = cheio->filhos[3];
        cheio->filhos[2] = NULL;
        cheio->filhos[3] = NULL;
    }

    int chavePromovida = cheio->chaves[1];
    cheio->chaves[1] = 0;
    cheio->chaves[2] = 0;
    cheio->numChaves = 1;

    for (int j = pai->numChaves; j >= indiceFilho + 1; j--) {
        pai->filhos[j + 1] = pai->filhos[j];
    }
    pai->filhos[indiceFilho + 1] = novo;

    for (int j = pai->numChaves - 1; j >= indiceFilho; j--) {
        pai->chaves[j + 1] = pai->chaves[j];
    }
    pai->chaves[indiceFilho] = chavePromovida;
    pai->numChaves++;
    pai->folha = false;
}

static void inserirNaoCheio(struct No* i, int x) {
    if (i == NULL) {
        fprintf(stderr, "Erro na chamada de inserirNaoCheio!\n");
        return;
    }

    int pos = i->numChaves - 1;

    if (i->folha) {
        while (pos >= 0 && x < i->chaves[pos]) {
            i->chaves[pos + 1] = i->chaves[pos];
            pos--;
        }

        if (pos >= 0 && x == i->chaves[pos]) {
            fprintf(stderr, "Erro inserir (elemento repetido)!\n");
            return;
        }

        i->chaves[pos + 1] = x;
        i->numChaves++;
    } else {
        while (pos >= 0 && x < i->chaves[pos]) {
            pos--;
        }
        pos++;

        if (i->filhos[pos] != NULL && i->filhos[pos]->numChaves == 3) {
            dividirFilho(i, pos);

            if (x > i->chaves[pos]) {
                pos++;
            } else if (x == i->chaves[pos]) {
                fprintf(stderr, "Erro inserir (elemento repetido)!\n");
                return;
            }
        }

        inserirNaoCheio(i->filhos[pos], x);
    }
}

void inserir(struct arvore* arv, int x) {
    if (arv == NULL) {
        fprintf(stderr, "Erro na chamada de inserir: arvore nula!\n");
        return;
    }

    if (pesquisar(arv, x)) {
        fprintf(stderr, "Erro inserir (elemento repetido)!\n");
        return;
    }

    if (arv->raiz == NULL) {
        arv->raiz = criarNo();
        if (arv->raiz == NULL) {
            fprintf(stderr, "Erro ao inserir: falha de memoria!\n");
            return;
        }

        arv->raiz->chaves[0] = x;
        arv->raiz->numChaves = 1;
        return;
    }

    if (arv->raiz->numChaves == 3) {
        struct No* novaRaiz = criarNo();
        if (novaRaiz == NULL) {
            fprintf(stderr, "Erro ao inserir: falha de memoria!\n");
            return;
        }

        novaRaiz->folha = false;
        novaRaiz->filhos[0] = arv->raiz;
        dividirFilho(novaRaiz, 0);
        arv->raiz = novaRaiz;
    }

    inserirNaoCheio(arv->raiz, x);
}

void balancear(struct arvore* arv) {
    if (arv == NULL) {
        fprintf(stderr, "Erro na chamada de balancear: arvore nula!\n");
        return;
    }

    if (arv->raiz == NULL) {
        return;
    }

    int qtdChaves = contarChaves_rec(arv->raiz);
    if (qtdChaves <= 0) {
        return;
    }

    int* elementos = (int*)malloc(qtdChaves * sizeof(int));
    if (elementos == NULL) {
        fprintf(stderr, "Erro ao balancear: falha de memoria!\n");
        return;
    }

    int posicao = 0;
    armazenarCentral_rec(arv->raiz, elementos, &posicao);

    liberarNo_rec(arv->raiz);
    arv->raiz = NULL;

    for (int i = 0; i < qtdChaves; i++) {
        inserir(arv, elementos[i]);
    }

    free(elementos);
}

void remover(struct arvore* arv, int x) {
    if (arv == NULL) {
        fprintf(stderr, "Erro na chamada de remover: arvore nula!\n");
        return;
    }

    if (!pesquisar(arv, x)) {
        fprintf(stderr, "Erro! Elemento não encontrado para remoção.\n");
        return;
    }

    int qtdChaves = contarChaves_rec(arv->raiz);
    int* elementos = (int*)malloc((qtdChaves - 1) * sizeof(int));
    if (elementos == NULL && qtdChaves > 1) {
        fprintf(stderr, "Erro ao remover: falha de memoria!\n");
        return;
    }

    int posicao = 0;
    int* todos = (int*)malloc(qtdChaves * sizeof(int));
    if (todos == NULL) {
        fprintf(stderr, "Erro ao remover: falha de memoria!\n");
        free(elementos);
        return;
    }

    int posTodos = 0;
    armazenarCentral_rec(arv->raiz, todos, &posTodos);

    for (int i = 0; i < qtdChaves; i++) {
        if (todos[i] != x) {
            elementos[posicao++] = todos[i];
        }
    }

    liberarNo_rec(arv->raiz);
    arv->raiz = NULL;

    for (int i = 0; i < posicao; i++) {
        inserir(arv, elementos[i]);
    }

    free(todos);
    free(elementos);
}

void caminharCentral_rec(struct No* i) {
    if (i != NULL) {
        for (int j = 0; j < i->numChaves; j++) {
            caminharCentral_rec(i->filhos[j]);
            printf("%d ", i->chaves[j]);
        }
        caminharCentral_rec(i->filhos[i->numChaves]);
    }
}
void caminharCentral(struct arvore* arv) {
    printf("[ ");
    if (arv != NULL) {
        caminharCentral_rec(arv->raiz);
    }
    printf("]\n");
}

void caminharPre_rec(struct No* i) {
    if (i != NULL) {
        for (int j = 0; j < i->numChaves; j++) {
            printf("%d ", i->chaves[j]);
        }
        for (int j = 0; j <= i->numChaves; j++) {
            caminharPre_rec(i->filhos[j]);
        }
    }
}
void caminharPre(struct arvore* arv) {
    printf("[ ");
    if (arv != NULL) {
        caminharPre_rec(arv->raiz);
    }
    printf("]\n");
}

void caminharPos_rec(struct No* i) {
    if (i != NULL) {
        for (int j = 0; j <= i->numChaves; j++) {
            caminharPos_rec(i->filhos[j]);
        }
        for (int j = 0; j < i->numChaves; j++) {
            printf("%d ", i->chaves[j]);
        }
    }
}
void caminharPos(struct arvore* arv) {
    printf("[ ");
    if (arv != NULL) {
        caminharPos_rec(arv->raiz);
    }
    printf("]\n");
}
