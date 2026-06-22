#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include <stdbool.h>

#define RED true
#define BLACK false

typedef struct {
    int ano;
    int mes;
    int dia;
} Data;

typedef struct {
    int hora;
    int minuto;
} Hora;

typedef struct {
    int id;
    char *nome;
    char *cidade;
    int capacidade;
    double avaliacao;
    char **tiposCozinha;
    int qtdTiposCozinha;
    char *faixaPreco;
    Hora horarioAbertura;
    Hora horarioFechamento;
    Data dataAbertura;
    int aberto;
} Restaurante;

typedef struct {
    Restaurante *restaurantes;
    int tamanho;
} ColecaoRestaurantes;

typedef struct NoArv {
    Restaurante *elemento;
    struct NoArv *esq;
    struct NoArv *dir;
    bool cor;
} NoArv;

static char *dupString(char *s) {
    size_t len = strlen(s) + 1;
    char *copia = (char *) malloc(len);
    if (copia != NULL) {
        memcpy(copia, s, len);
    }
    return copia;
}

static void removerQuebraDeLinha(char *s) {
    size_t len = strlen(s);
    while (len > 0 && (s[len - 1] == '\n' || s[len - 1] == '\r')) {
        s[len - 1] = '\0';
        len--;
    }
}

static Data parseData(char *s) {
    Data data;
    sscanf(s, "%d-%d-%d", &data.ano, &data.mes, &data.dia);
    return data;
}

static Hora parseHora(char *s) {
    Hora hora;
    sscanf(s, "%d:%d", &hora.hora, &hora.minuto);
    return hora;
}

static int contarTipos(char *s) {
    int quantidade = 1;
    for (int i = 0; s[i] != '\0'; i++) {
        if (s[i] == ';') quantidade++;
    }
    return quantidade;
}

static char **parseTiposCozinha(char *s, int *qtdTipos) {
    char *copia = dupString(s);
    int quantidade = contarTipos(s);
    char **tipos = (char **) malloc(sizeof(char *) * quantidade);
    int i = 0;
    char *inicio = copia;

    for (int j = 0;; j++) {
        if (copia[j] == ';' || copia[j] == '\0') {
            char backup = copia[j];
            copia[j] = '\0';
            tipos[i++] = dupString(inicio);
            if (backup == '\0') break;
            inicio = &copia[j + 1];
        }
    }

    free(copia);
    *qtdTipos = quantidade;
    return tipos;
}

static void liberarRestaurante(Restaurante *r) {
    if (r->nome) free(r->nome);
    if (r->cidade) free(r->cidade);
    if (r->faixaPreco) free(r->faixaPreco);
    for (int i = 0; i < r->qtdTiposCozinha; i++) free(r->tiposCozinha[i]);
    free(r->tiposCozinha);
}

static Restaurante parseRestaurante(char *linha) {
    Restaurante r;
    char *copia = dupString(linha);
    char *token = strtok(copia, ",");

    r.id = atoi(token);
    token = strtok(NULL, ",");
    r.nome = dupString(token);
    token = strtok(NULL, ",");
    r.cidade = dupString(token);
    token = strtok(NULL, ",");
    r.capacidade = atoi(token);
    token = strtok(NULL, ",");
    r.avaliacao = atof(token);
    token = strtok(NULL, ",");
    r.tiposCozinha = parseTiposCozinha(token, &r.qtdTiposCozinha);
    token = strtok(NULL, ",");
    r.faixaPreco = dupString(token);
    token = strtok(NULL, ",");
    char abertura[6], fechamento[6];
    sscanf(token, "%5[^-]-%5s", abertura, fechamento);
    abertura[5] = '\0';
    fechamento[5] = '\0';
    r.horarioAbertura = parseHora(abertura);
    r.horarioFechamento = parseHora(fechamento);
    token = strtok(NULL, ",");
    r.dataAbertura = parseData(token);
    token = strtok(NULL, ",");
    r.aberto = (strcmp(token, "true") == 0);

    free(copia);
    return r;
}

static void lerCsv(ColecaoRestaurantes *colecao, char *path) {
    FILE *arquivo = fopen(path, "r");
    if (arquivo == NULL) return;

    char linha[1024];
    int quantidade = 0;

    if (fgets(linha, sizeof(linha), arquivo) != NULL) {
        while (fgets(linha, sizeof(linha), arquivo) != NULL) {
            if (linha[0] != '\n' && linha[0] != '\r' && linha[0] != '\0') quantidade++;
        }
    }
    fclose(arquivo);

    colecao->restaurantes = (Restaurante *) malloc(sizeof(Restaurante) * quantidade);
    colecao->tamanho = quantidade;

    arquivo = fopen(path, "r");
    if (arquivo == NULL) { colecao->tamanho = 0; return; }

    fgets(linha, sizeof(linha), arquivo);
    int i = 0;
    while (fgets(linha, sizeof(linha), arquivo) != NULL) {
        removerQuebraDeLinha(linha);
        if (linha[0] != '\0') {
            colecao->restaurantes[i++] = parseRestaurante(linha);
        }
    }
    fclose(arquivo);
}

static ColecaoRestaurantes lerCsvAutomatico() {
    ColecaoRestaurantes colecao;
    colecao.restaurantes = NULL;
    colecao.tamanho = 0;

    FILE *arquivo = fopen("../tmp/restaurantes.csv", "r");
    if (arquivo != NULL) { 
        fclose(arquivo); 
        lerCsv(&colecao, "../tmp/restaurantes.csv"); 
    }

    return colecao;
}

static Restaurante *buscarPorId(ColecaoRestaurantes *colecao, int id) {
    for (int i = 0; i < colecao->tamanho; i++) {
        if (colecao->restaurantes[i].id == id) return &colecao->restaurantes[i];
    }
    return NULL;
}

static void formatarRestaurante(Restaurante *r) {
    printf("[%d ## %s ## %s ## %d ## %.1f ## [", r->id, r->nome, r->cidade, r->capacidade, r->avaliacao);
    for (int i = 0; i < r->qtdTiposCozinha; i++) {
        printf("%s", r->tiposCozinha[i]);
        if (i + 1 < r->qtdTiposCozinha) printf(",");
    }
    printf("] ## %s ## %02d:%02d-%02d:%02d ## %02d/%02d/%04d ## %s]\r\n",
           r->faixaPreco,
           r->horarioAbertura.hora, r->horarioAbertura.minuto,
           r->horarioFechamento.hora, r->horarioFechamento.minuto,
           r->dataAbertura.dia, r->dataAbertura.mes, r->dataAbertura.ano,
           r->aberto ? "true" : "false");
}

static NoArv *criarNo(Restaurante *r) {
    NoArv *n = (NoArv *) malloc(sizeof(NoArv));
    n->elemento = r;
    n->esq = n->dir = NULL;
    n->cor = RED;
    return n;
}

static NoArv* rotacionarEsq(NoArv *no) {
    NoArv *noDir = no->dir;
    NoArv *noDirEsq = noDir->esq;
    noDir->esq = no;
    no->dir = noDirEsq;
    return noDir;
}

static NoArv* rotacionarDir(NoArv *no) {
    NoArv *noEsq = no->esq;
    NoArv *noEsqDir = noEsq->dir;
    noEsq->dir = no;
    no->esq = noEsqDir;
    return noEsq;
}

static NoArv* rotacionarDirEsq(NoArv *no) {
    no->dir = rotacionarDir(no->dir);
    return rotacionarEsq(no);
}

static NoArv* rotacionarEsqDir(NoArv *no) {
    no->esq = rotacionarEsq(no->esq);
    return rotacionarDir(no);
}

static void balancear(NoArv **raiz, NoArv *bisavo, NoArv *avo, NoArv *pai, NoArv *i) {
    if (pai->cor == RED) {
        if (strcmp(pai->elemento->nome, avo->elemento->nome) > 0) {
            if (strcmp(i->elemento->nome, pai->elemento->nome) > 0) {
                avo = rotacionarEsq(avo);
            } else {
                avo = rotacionarDirEsq(avo);
            }
        } else {
            if (strcmp(i->elemento->nome, pai->elemento->nome) < 0) {
                avo = rotacionarDir(avo);
            } else {
                avo = rotacionarEsqDir(avo);
            }
        }

        if (bisavo == NULL) {
            *raiz = avo;
        } else if (strcmp(avo->elemento->nome, bisavo->elemento->nome) < 0) {
            bisavo->esq = avo;
        } else {
            bisavo->dir = avo;
        }

        avo->cor = BLACK;
        avo->esq->cor = avo->dir->cor = RED;
    }
}

static void inserirRec(NoArv **raiz, Restaurante *r, NoArv *bisavo, NoArv *avo, NoArv *pai, NoArv *i) {
    if (i == NULL) {
        if (strcmp(r->nome, pai->elemento->nome) < 0) {
            pai->esq = criarNo(r);
        } else {
            pai->dir = criarNo(r);
        }
        if (pai->cor == RED) {
            balancear(raiz, bisavo, avo, pai, strcmp(r->nome, pai->elemento->nome) > 0 ? pai->dir : pai->esq);
        }
    } else {
        if (i->esq != NULL && i->dir != NULL && i->esq->cor == RED && i->dir->cor == RED) {
            i->cor = RED;
            i->esq->cor = i->dir->cor = BLACK;
            if (i == *raiz) {
                i->cor = BLACK;
            } else if (pai->cor == RED) {
                balancear(raiz, bisavo, avo, pai, i);
            }
        }

        int cmp = strcmp(r->nome, i->elemento->nome);
        if (cmp < 0) {
            inserirRec(raiz, r, avo, pai, i, i->esq);
        } else if (cmp > 0) {
            inserirRec(raiz, r, avo, pai, i, i->dir);
        }
    }
}

static void inserirArvore(NoArv **raiz, Restaurante *r) {
    if (*raiz == NULL) {
        *raiz = criarNo(r);
        (*raiz)->cor = BLACK;
    } else if ((*raiz)->esq == NULL && (*raiz)->dir == NULL) {
        if (strcmp(r->nome, (*raiz)->elemento->nome) < 0) {
            (*raiz)->esq = criarNo(r);
        } else if (strcmp(r->nome, (*raiz)->elemento->nome) > 0) {
            (*raiz)->dir = criarNo(r);
        }
    } else if ((*raiz)->esq == NULL) {
        if (strcmp(r->nome, (*raiz)->elemento->nome) < 0) {
            (*raiz)->esq = criarNo(r);
        } else if (strcmp(r->nome, (*raiz)->dir->elemento->nome) < 0) {
            (*raiz)->esq = criarNo((*raiz)->elemento);
            (*raiz)->elemento = r;
        } else if (strcmp(r->nome, (*raiz)->dir->elemento->nome) > 0) {
            (*raiz)->esq = criarNo((*raiz)->elemento);
            (*raiz)->elemento = (*raiz)->dir->elemento;
            (*raiz)->dir->elemento = r;
        }
        (*raiz)->esq->cor = (*raiz)->dir->cor = BLACK;
    } else if ((*raiz)->dir == NULL) {
        if (strcmp(r->nome, (*raiz)->elemento->nome) > 0) {
            (*raiz)->dir = criarNo(r);
        } else if (strcmp(r->nome, (*raiz)->esq->elemento->nome) > 0) {
            (*raiz)->dir = criarNo((*raiz)->elemento);
            (*raiz)->elemento = r;
        } else if (strcmp(r->nome, (*raiz)->esq->elemento->nome) < 0) {
            (*raiz)->dir = criarNo((*raiz)->elemento);
            (*raiz)->elemento = (*raiz)->esq->elemento;
            (*raiz)->esq->elemento = r;
        }
        (*raiz)->esq->cor = (*raiz)->dir->cor = BLACK;
    } else {
        inserirRec(raiz, r, NULL, NULL, NULL, *raiz);
    }
    (*raiz)->cor = BLACK;
}

static void imprimirEmOrdem(NoArv *raiz) {
    if (raiz == NULL) return;
    imprimirEmOrdem(raiz->esq);
    formatarRestaurante(raiz->elemento);
    imprimirEmOrdem(raiz->dir);
}

static void liberarArvore(NoArv *raiz) {
    if (raiz == NULL) return;
    liberarArvore(raiz->esq);
    liberarArvore(raiz->dir);
    free(raiz);
}

static long pesquisarComCaminho(NoArv *raiz, char *chave) {
    char caminho[1024] = "";
    int pos = 0;
    long comparacoes = 0;
    NoArv *atual = raiz;

    if (atual == NULL) {
        printf("raiz NAO\r\n");
        return 1;
    }

    pos += sprintf(caminho + pos, "raiz");
    while (atual != NULL) {
        comparacoes++;
        int cmp = strcmp(chave, atual->elemento->nome);
        if (cmp == 0) {
            printf("%s SIM\r\n", caminho);
            return comparacoes;
        } else if (cmp < 0) {
            pos += sprintf(caminho + pos, " esq");
            atual = atual->esq;
        } else {
            pos += sprintf(caminho + pos, " dir");
            atual = atual->dir;
        }
    }

    printf("%s NAO\r\n", caminho);
    return comparacoes;
}

static void escreverLog(long comparacoes, double tempoSegundos) {
    FILE *arq = fopen("843283_arvore_bicolor.txt", "w");
    if (arq != NULL) {
        fprintf(arq, "843283\t%ld\t%.6f\n", comparacoes, tempoSegundos);
        fclose(arq);
    }
}

int main() {
    ColecaoRestaurantes colecao = lerCsvAutomatico();
    NoArv *raiz = NULL;
    int id;

    while (scanf("%d", &id) == 1 && id != -1) {
        Restaurante *r = buscarPorId(&colecao, id);
        if (r != NULL) inserirArvore(&raiz, r);
    }


    int ch;
    while ((ch = getchar()) != '\n' && ch != EOF) { }

    char linha[256];
    long comparacoes = 0;
    clock_t inicio = clock();

    while (fgets(linha, sizeof(linha), stdin) != NULL) {
        removerQuebraDeLinha(linha);
        if (strcmp(linha, "FIM") == 0) break;
        comparacoes += pesquisarComCaminho(raiz, linha);
    }

    clock_t fim = clock();
    double tempoSegundos = (double) (fim - inicio) / CLOCKS_PER_SEC;

    imprimirEmOrdem(raiz);
    escreverLog(comparacoes, tempoSegundos);

    liberarArvore(raiz);
    for (int i = 0; i < colecao.tamanho; i++) liberarRestaurante(&colecao.restaurantes[i]);
    free(colecao.restaurantes);
    return 0;
}
