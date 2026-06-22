#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include <stdbool.h>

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


struct NoTrie;

typedef struct CelulaTrie {
    char letra;
    struct NoTrie *filho;
    struct CelulaTrie *prox;
} CelulaTrie;

typedef struct NoTrie {
    char elemento;
    bool fim;
    Restaurante *restaurante;
    CelulaTrie *primeiro;
    CelulaTrie *ultimo;
} NoTrie;

typedef struct {
    NoTrie *raiz;
} ArvoreTrie;

static NoTrie* criarNoTrie(char c) {
    NoTrie *novo = (NoTrie*) malloc(sizeof(NoTrie));
    novo->elemento = c;
    novo->fim = false;
    novo->restaurante = NULL;
    novo->primeiro = NULL;
    novo->ultimo = NULL;
    return novo;
}

static void initTrie(ArvoreTrie *trie) {
    trie->raiz = criarNoTrie(' ');
}

static NoTrie* buscarFilho(NoTrie *no, char c, long *comparacoes) {
    CelulaTrie *atual = no->primeiro;
    while (atual != NULL) {
        if (comparacoes) (*comparacoes)++;
        if (atual->letra == c) return atual->filho;
        atual = atual->prox;
    }
    return NULL;
}

static void inserirFilho(NoTrie *no, char c, NoTrie *filho) {
    CelulaTrie *nova = (CelulaTrie*) malloc(sizeof(CelulaTrie));
    nova->letra = c;
    nova->filho = filho;
    nova->prox = NULL;
    if (no->primeiro == NULL) {
        no->primeiro = no->ultimo = nova;
    } else {
        no->ultimo->prox = nova;
        no->ultimo = nova;
    }
}

static void inserirTrieRec(NoTrie *no, char *s, int i, Restaurante *r) {
    if (i == strlen(s)) {
        no->fim = true;
        no->restaurante = r;
    } else {
        char c = s[i];
        NoTrie *filho = buscarFilho(no, c, NULL);
        if (filho == NULL) {
            filho = criarNoTrie(c);
            inserirFilho(no, c, filho);
        }
        inserirTrieRec(filho, s, i + 1, r);
    }
}

static void inserirTrie(ArvoreTrie *trie, Restaurante *r) {
    inserirTrieRec(trie->raiz, r->nome, 0, r);
}

static bool pesquisarTrieRec(NoTrie *no, char *s, int i, long *comparacoes) {
    if (i == strlen(s)) {
        if (no->fim) {
            printf("SIM ");
            formatarRestaurante(no->restaurante);
            return true;
        } else {
            printf("NAO\r\n");
            return false;
        }
    }
    
    char c = s[i];
    NoTrie *filho = buscarFilho(no, c, comparacoes);
    if (filho != NULL) {
        printf("%c ", c);
        return pesquisarTrieRec(filho, s, i + 1, comparacoes);
    } else {
        printf("NAO\r\n");
        return false;
    }
}

static void pesquisarTrie(ArvoreTrie *trie, char *s, long *comparacoes) {
    pesquisarTrieRec(trie->raiz, s, 0, comparacoes);
}

static void escreverLog(long comparacoes, double tempoSegundos) {
    FILE *arq = fopen("843283_trie.txt", "w");
    if (arq != NULL) {
        fprintf(arq, "843283\t%ld\t%.6f\n", comparacoes, tempoSegundos);
        fclose(arq);
    }
}

static void liberarTrieRec(NoTrie *no) {
    if (no != NULL) {
        CelulaTrie *atual = no->primeiro;
        while (atual != NULL) {
            CelulaTrie *temp = atual;
            liberarTrieRec(atual->filho);
            atual = atual->prox;
            free(temp);
        }
        free(no);
    }
}

static void liberarTrie(ArvoreTrie *trie) {
    liberarTrieRec(trie->raiz);
    trie->raiz = NULL;
}

int main() {
    ColecaoRestaurantes colecao = lerCsvAutomatico();
    ArvoreTrie trie;
    initTrie(&trie);
    
    int id;
    while (scanf("%d", &id) == 1 && id != -1) {
        Restaurante *r = buscarPorId(&colecao, id);
        if (r != NULL) inserirTrie(&trie, r);
    }

    int ch;
    while ((ch = getchar()) != '\n' && ch != EOF) { }

    char linha[256];
    long comparacoes = 0;
    clock_t inicio = clock();

    while (fgets(linha, sizeof(linha), stdin) != NULL) {
        removerQuebraDeLinha(linha);
        if (strcmp(linha, "FIM") == 0) break;
        pesquisarTrie(&trie, linha, &comparacoes);
    }

    clock_t fim = clock();
    double tempoSegundos = (double) (fim - inicio) / CLOCKS_PER_SEC;

    escreverLog(comparacoes, tempoSegundos);

    liberarTrie(&trie);
    for (int i = 0; i < colecao.tamanho; i++) liberarRestaurante(&colecao.restaurantes[i]);
    free(colecao.restaurantes);
    return 0;
}
