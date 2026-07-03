#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

struct No {
    int elemento;
    struct No* esq;
    struct No* dir;
    int nivel;
};

struct arvore {
    struct No* raiz;
};

static int max(int a, int b) {
    return (a > b) ? a : b;
}

struct No* criarNo(int x) {
    struct No* novo = (struct No*)malloc(sizeof(struct No));
    if (novo != NULL) {
        novo->elemento = x;
        novo->esq = NULL;
        novo->dir = NULL;
        novo->nivel = 1;
    }
    return novo;
}

static int getNivel(struct No* no) {
    return (no == NULL) ? 0 : no->nivel;
}

static void atualizarNivel(struct No* no) {
    if (no != NULL) {
        no->nivel = 1 + max(getNivel(no->esq), getNivel(no->dir));
    }
}

struct arvore* criarArvore(void) {
    struct arvore* arv = (struct arvore*)malloc(sizeof(struct arvore));
    if (arv != NULL) {
        arv->raiz = NULL;
    }
    return arv;
}

void liberarArvore_rec(struct No* i) {
    if (i != NULL) {
        liberarArvore_rec(i->esq);
        liberarArvore_rec(i->dir);
        free(i);
    }
}
void liberarArvore(struct arvore* arv) {
    if (arv != NULL) {
        liberarArvore_rec(arv->raiz);
        arv->raiz = NULL;
    }
}

static struct No* rotacionarDir(struct No* no) {
    if (no == NULL || no->esq == NULL) {
        fprintf(stderr, "Erro na chamada de rotacionarDir!\n");
        return no;
    }

    struct No* noEsq = no->esq;
    struct No* noEsqDir = noEsq->dir;

    noEsq->dir = no;
    no->esq = noEsqDir;

    atualizarNivel(no);
    atualizarNivel(noEsq);

    return noEsq;
}

static struct No* rotacionarEsq(struct No* no) {
    if (no == NULL || no->dir == NULL) {
        fprintf(stderr, "Erro na chamada de rotacionarEsq!\n");
        return no;
    }

    struct No* noDir = no->dir;
    struct No* noDirEsq = noDir->esq;

    noDir->esq = no;
    no->dir = noDirEsq;

    atualizarNivel(no);
    atualizarNivel(noDir);

    return noDir;
}

static struct No* balancear(struct No* no) {
    if (no != NULL) {
        int fator = getNivel(no->dir) - getNivel(no->esq);

        if (abs(fator) <= 1) {
            atualizarNivel(no);
        } else if (fator == 2) {
            int fatorFilhoDir = getNivel(no->dir->dir) - getNivel(no->dir->esq);
            if (fatorFilhoDir == -1) {
                no->dir = rotacionarDir(no->dir);
            }
            no = rotacionarEsq(no);
        } else if (fator == -2) {
            int fatorFilhoEsq = getNivel(no->esq->dir) - getNivel(no->esq->esq);
            if (fatorFilhoEsq == 1) {
                no->esq = rotacionarEsq(no->esq);
            }
            no = rotacionarDir(no);
        } else {
            fprintf(stderr,
                    "Erro no No(%d) com fator de balanceamento (%d) invalido!\n",
                    no->elemento, fator);
        }
    }
    return no;
}

static struct No* inserir_rec(int x, struct No* i) {
    if (i == NULL) {
        i = criarNo(x);
    } else if (x < i->elemento) {
        i->esq = inserir_rec(x, i->esq);
    } else if (x > i->elemento) {
        i->dir = inserir_rec(x, i->dir);
    } else {
        fprintf(stderr, "Erro ao inserir!\n");
    }
    return balancear(i);
}
void inserir(struct arvore* arv, int x) {
    if (arv == NULL) {
        fprintf(stderr, "Erro na chamada de inserir: arvore nula!\n");
        return;
    }

    arv->raiz = inserir_rec(x, arv->raiz);
}

static struct No* maiorEsq(struct No* i, struct No* j) {
    if (j->dir == NULL) {
        i->elemento = j->elemento;
        struct No* filhoEsq = j->esq;
        free(j);
        return filhoEsq;
    }
    j->dir = maiorEsq(i, j->dir);
    return j;
}

static struct No* remover_rec(int x, struct No* i) {
    if (i == NULL) {
        fprintf(stderr, "Erro ao remover!\n");
    } else if (x < i->elemento) {
        i->esq = remover_rec(x, i->esq);
    } else if (x > i->elemento) {
        i->dir = remover_rec(x, i->dir);
    } else if (i->dir == NULL) {
        struct No* filhoEsq = i->esq;
        free(i);
        i = filhoEsq;
    } else if (i->esq == NULL) {
        struct No* filhoDir = i->dir;
        free(i);
        i = filhoDir;
    } else {
        i->esq = maiorEsq(i, i->esq);
    }
    return balancear(i);
}
void remover(struct arvore* arv, int x) {
    if (arv == NULL) {
        fprintf(stderr, "Erro na chamada de remover: arvore nula!\n");
        return;
    }

    arv->raiz = remover_rec(x, arv->raiz);
}

static bool pesquisar_rec(int x, struct No* i) {
    if (i == NULL) {
        return false;
    } else if (x == i->elemento) {
        return true;
    } else if (x < i->elemento) {
        return pesquisar_rec(x, i->esq);
    }
    return pesquisar_rec(x, i->dir);
}
bool pesquisar(struct arvore* arv, int x) {
    if (arv == NULL) {
        fprintf(stderr, "Erro na chamada de pesquisar: arvore nula!\n");
        return false;
    }
    return pesquisar_rec(x, arv->raiz);
}

static void caminharCentral_rec(struct No* i) {
    if (i != NULL) {
        caminharCentral_rec(i->esq);
        printf("%d ", i->elemento);
        caminharCentral_rec(i->dir);
    }
}
void caminharCentral(struct arvore* arv) {
    printf("[ ");
    if (arv != NULL) {
        caminharCentral_rec(arv->raiz);
    } else {
        fprintf(stderr, "Erro na chamada de caminharCentral: arvore nula!\n");
    }
    printf("]\n");
}

static void caminharPre_rec(struct No* i) {
    if (i != NULL) {
        printf("%d(fator %d) ", i->elemento, getNivel(i->dir) - getNivel(i->esq));
        caminharPre_rec(i->esq);
        caminharPre_rec(i->dir);
    }
}
void caminharPre(struct arvore* arv) {
    printf("[ ");
    if (arv != NULL) {
        caminharPre_rec(arv->raiz);
    } else {
        fprintf(stderr, "Erro na chamada de caminharPre: arvore nula!\n");
    }
    printf("]\n");
}

static void caminharPos_rec(struct No* i) {
    if (i != NULL) {
        caminharPos_rec(i->esq);
        caminharPos_rec(i->dir);
        printf("%d ", i->elemento);
    }
}
void caminharPos(struct arvore* arv) {
    printf("[ ");
    if (arv != NULL) {
        caminharPos_rec(arv->raiz);
    } else {
        fprintf(stderr, "Erro na chamada de caminharPos: arvore nula!\n");
    }
    printf("]\n");
}
