#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

struct No {
    int elemento;
    bool cor;
    struct No* esq;
    struct No* dir;
};

struct arvore {
    struct No* raiz;
};

struct No* criarNoCor(int elemento, bool cor) {
    struct No* novo = (struct No*)malloc(sizeof(struct No));
    if (novo != NULL) {
        novo->elemento = elemento;
        novo->cor = cor;
        novo->esq = NULL;
        novo->dir = NULL;
    }
    return novo;
}

struct No* criarNo(int elemento) {
    return criarNoCor(elemento, false);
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
    if (arv == NULL) {
        fprintf(stderr, "Erro na chamada de liberarArvore: arvore nula!\n");
        return;
    }

    liberarArvore_rec(arv->raiz);
    arv->raiz = NULL;
}

static struct No* rotacaoDir(struct No* no) {
    if (no == NULL || no->esq == NULL) {
        fprintf(stderr, "Erro na chamada de rotacaoDir!\n");
        return no;
    }

    printf("Rotacao DIR(%d)\n", no->elemento);
    struct No* noEsq = no->esq;
    struct No* noEsqDir = noEsq->dir;

    noEsq->dir = no;
    no->esq = noEsqDir;

    return noEsq;
}

static struct No* rotacaoEsq(struct No* no) {
    if (no == NULL || no->dir == NULL) {
        fprintf(stderr, "Erro na chamada de rotacaoEsq!\n");
        return no;
    }

    printf("Rotacao ESQ(%d)\n", no->elemento);
    struct No* noDir = no->dir;
    struct No* noDirEsq = noDir->esq;

    noDir->esq = no;
    no->dir = noDirEsq;

    return noDir;
}

static struct No* rotacaoDirEsq(struct No* no) {
    if (no == NULL || no->dir == NULL) {
        fprintf(stderr, "Erro na chamada de rotacaoDirEsq!\n");
        return no;
    }

    no->dir = rotacaoDir(no->dir);
    return rotacaoEsq(no);
}

static struct No* rotacaoEsqDir(struct No* no) {
    if (no == NULL || no->esq == NULL) {
        fprintf(stderr, "Erro na chamada de rotacaoEsqDir!\n");
        return no;
    }

    no->esq = rotacaoEsq(no->esq);
    return rotacaoDir(no);
}

static void balancear(struct arvore* arv, struct No* bisavo, struct No* avo, struct No* pai, struct No* i) {
    if (arv == NULL || avo == NULL || pai == NULL || i == NULL) {
        fprintf(stderr, "Erro na chamada de balancear!\n");
        return;
    }

    if (pai->cor == true) {
        if (pai->elemento > avo->elemento) {
            if (i->elemento > pai->elemento) {
                avo = rotacaoEsq(avo);
            } else {
                avo = rotacaoDirEsq(avo);
            }
        } else {
            if (i->elemento < pai->elemento) {
                avo = rotacaoDir(avo);
            } else {
                avo = rotacaoEsqDir(avo);
            }
        }

        if (bisavo == NULL) {
            arv->raiz = avo;
        } else if (avo->elemento < bisavo->elemento) {
            bisavo->esq = avo;
        } else {
            bisavo->dir = avo;
        }

        avo->cor = false;
        if (avo->esq != NULL) {
            avo->esq->cor = true;
        }
        if (avo->dir != NULL) {
            avo->dir->cor = true;
        }

        printf("Reestabeler cores: avo(%d->branco) e avo.esq / avo.dir(", avo->elemento);
        if (avo->esq != NULL) {
            printf("%d", avo->esq->elemento);
        } else {
            printf("null");
        }
        printf(",");
        if (avo->dir != NULL) {
            printf("%d", avo->dir->elemento);
        } else {
            printf("null");
        }
        printf("-> pretos)\n");
    }
}

static void inserir_rec(struct arvore* arv, int elemento, struct No* bisavo, struct No* avo, struct No* pai, struct No* i) {
    if (arv == NULL) {
        fprintf(stderr, "Erro na chamada de inserir_rec: arvore nula!\n");
        return;
    }

    if (i == NULL) {
        if (pai == NULL) {
            arv->raiz = criarNo(elemento);
            return;
        }

        if (elemento < pai->elemento) {
            i = pai->esq = criarNoCor(elemento, true);
        } else if (elemento > pai->elemento) {
            i = pai->dir = criarNoCor(elemento, true);
        } else {
            fprintf(stderr, "Erro inserir (elemento repetido)!\n");
            return;
        }

        if (pai->cor == true) {
            balancear(arv, bisavo, avo, pai, i);
        }
        return;
    }

    if (i->esq != NULL && i->dir != NULL && i->esq->cor == true && i->dir->cor == true) {
        i->cor = true;
        i->esq->cor = false;
        i->dir->cor = false;

        if (i == arv->raiz) {
            i->cor = false;
        } else if (pai != NULL && pai->cor == true) {
            balancear(arv, bisavo, avo, pai, i);
        }
    }

    if (elemento < i->elemento) {
        inserir_rec(arv, elemento, avo, pai, i, i->esq);
    } else if (elemento > i->elemento) {
        inserir_rec(arv, elemento, avo, pai, i, i->dir);
    } else {
        fprintf(stderr, "Erro inserir (elemento repetido)!\n");
    }
}
void inserir(struct arvore* arv, int elemento) {
    if (arv == NULL) {
        fprintf(stderr, "Erro na chamada de inserir: arvore nula!\n");
        return;
    }

    if (arv->raiz == NULL) {
        arv->raiz = criarNo(elemento);
        if (arv->raiz != NULL) {
            printf("Antes, zero elementos. Agora, raiz(%d).\n", arv->raiz->elemento);
        }
    } else if (arv->raiz->esq == NULL && arv->raiz->dir == NULL) {
        if (elemento == arv->raiz->elemento) {
            fprintf(stderr, "Erro inserir (elemento repetido)!\n");
        } else if (elemento < arv->raiz->elemento) {
            arv->raiz->esq = criarNo(elemento);
            printf("Antes, um elemento. Agora, raiz(%d) e esq(%d).\n",
                   arv->raiz->elemento, arv->raiz->esq->elemento);
        } else {
            arv->raiz->dir = criarNo(elemento);
            printf("Antes, um elemento. Agora, raiz(%d) e dir(%d).\n",
                   arv->raiz->elemento, arv->raiz->dir->elemento);
        }
    } else if (arv->raiz->esq == NULL) {
        if (elemento == arv->raiz->elemento || (arv->raiz->dir != NULL && elemento == arv->raiz->dir->elemento)) {
            fprintf(stderr, "Erro inserir (elemento repetido)!\n");
        } else if (elemento < arv->raiz->elemento) {
            arv->raiz->esq = criarNo(elemento);
            printf("Antes, dois elementos(A). Agora, raiz(%d), esq(%d) e dir(%d).\n",
                   arv->raiz->elemento, arv->raiz->esq->elemento, arv->raiz->dir->elemento);
        } else if (arv->raiz->dir != NULL && elemento < arv->raiz->dir->elemento) {
            arv->raiz->esq = criarNo(arv->raiz->elemento);
            arv->raiz->elemento = elemento;
            printf("Antes, dois elementos(B). Agora, raiz(%d), esq(%d) e dir(%d).\n",
                   arv->raiz->elemento, arv->raiz->esq->elemento, arv->raiz->dir->elemento);
        } else {
            arv->raiz->esq = criarNo(arv->raiz->elemento);
            arv->raiz->elemento = arv->raiz->dir->elemento;
            arv->raiz->dir->elemento = elemento;
            printf("Antes, dois elementos(C). Agora, raiz(%d), esq(%d) e dir(%d).\n",
                   arv->raiz->elemento, arv->raiz->esq->elemento, arv->raiz->dir->elemento);
        }

        if (arv->raiz->esq != NULL) {
            arv->raiz->esq->cor = false;
        }
        if (arv->raiz->dir != NULL) {
            arv->raiz->dir->cor = false;
        }
    } else if (arv->raiz->dir == NULL) {
        if (elemento == arv->raiz->elemento || (arv->raiz->esq != NULL && elemento == arv->raiz->esq->elemento)) {
            fprintf(stderr, "Erro inserir (elemento repetido)!\n");
        } else if (elemento > arv->raiz->elemento) {
            arv->raiz->dir = criarNo(elemento);
            printf("Antes, dois elementos(D). Agora, raiz(%d), esq(%d) e dir(%d).\n",
                   arv->raiz->elemento, arv->raiz->esq->elemento, arv->raiz->dir->elemento);
        } else if (arv->raiz->esq != NULL && elemento > arv->raiz->esq->elemento) {
            arv->raiz->dir = criarNo(arv->raiz->elemento);
            arv->raiz->elemento = elemento;
            printf("Antes, dois elementos(E). Agora, raiz(%d), esq(%d) e dir(%d).\n",
                   arv->raiz->elemento, arv->raiz->esq->elemento, arv->raiz->dir->elemento);
        } else {
            arv->raiz->dir = criarNo(arv->raiz->elemento);
            arv->raiz->elemento = arv->raiz->esq->elemento;
            arv->raiz->esq->elemento = elemento;
            printf("Antes, dois elementos(F). Agora, raiz(%d), esq(%d) e dir(%d).\n",
                   arv->raiz->elemento, arv->raiz->esq->elemento, arv->raiz->dir->elemento);
        }

        if (arv->raiz->esq != NULL) {
            arv->raiz->esq->cor = false;
        }
        if (arv->raiz->dir != NULL) {
            arv->raiz->dir->cor = false;
        }
    } else {
        printf("Arvore com tres ou mais elementos...\n");
        inserir_rec(arv, elemento, NULL, NULL, NULL, arv->raiz);
    }

    if (arv->raiz != NULL) {
        arv->raiz->cor = false;
    }
}

static bool pesquisar_rec(int elemento, struct No* i) {
    if (i == NULL) {
        return false;
    } else if (elemento == i->elemento) {
        return true;
    } else if (elemento < i->elemento) {
        return pesquisar_rec(elemento, i->esq);
    }
    return pesquisar_rec(elemento, i->dir);
}
bool pesquisar(struct arvore* arv, int elemento) {
    if (arv == NULL) {
        fprintf(stderr, "Erro na chamada de pesquisar: arvore nula!\n");
        return false;
    }

    return pesquisar_rec(elemento, arv->raiz);
}

static void caminharCentral_rec(struct No* i) {
    if (i != NULL) {
        caminharCentral_rec(i->esq);
        printf("%d%s", i->elemento, i->cor ? "(p) " : "(b) ");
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
        printf("%d%s", i->elemento, i->cor ? "(p) " : "(b) ");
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
        printf("%d%s", i->elemento, i->cor ? "(p) " : "(b) ");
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