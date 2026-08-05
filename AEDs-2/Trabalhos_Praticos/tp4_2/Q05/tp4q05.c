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

typedef struct Celula {
    Restaurante *elemento;
    struct Celula *prox;
} Celula;

typedef struct {
    Celula *tabela[31];
    int tamTab;
} TabelaHashIndireta;

static Celula* criarCelula(Restaurante *r) {
    Celula *nova = (Celula*) malloc(sizeof(Celula));
    nova->elemento = r;
    nova->prox = NULL;
    return nova;
}

static void initHash(TabelaHashIndireta *th) {
    th->tamTab = 31;
    for (int i = 0; i < 31; i++) {
        th->tabela[i] = NULL;
    }
}

static int calcularHash(char *nome) {
    int soma = 0;
    for (int i = 0; nome[i] != '\0'; i++) {
        soma += (unsigned char)nome[i];
    }
    return soma % 31;
}

static void inserirHash(TabelaHashIndireta *th, Restaurante *r) {
    int pos = calcularHash(r->nome);
    Celula *nova = criarCelula(r);
    if (th->tabela[pos] == NULL) {
        th->tabela[pos] = nova;
    } else {
        Celula *atual = th->tabela[pos];
        while (atual->prox != NULL) {
            atual = atual->prox;
        }
        atual->prox = nova;
    }
}

static long pesquisarHash(TabelaHashIndireta *th, char *nome) {
    int pos = calcularHash(nome);
    long comparacoes = 0;
    
    Celula *atual = th->tabela[pos];
    Restaurante *encontrado = NULL;
    
    while (atual != NULL) {
        comparacoes++;
        if (strcmp(atual->elemento->nome, nome) == 0) {
            encontrado = atual->elemento;
            break;
        }
        atual = atual->prox;
    }
    
    if (encontrado != NULL) {
        printf("%d ", pos);
        formatarRestaurante(encontrado);
    } else {
        printf("-1\r\n");
    }
    return comparacoes;
}

static void escreverLog(long comparacoes, double tempoSegundos) {
    FILE *arq = fopen("843283_hash_indireta.txt", "w");
    if (arq != NULL) {
        fprintf(arq, "843283\t%ld\t%.6f\n", comparacoes, tempoSegundos);
        fclose(arq);
    }
}

static void liberarHash(TabelaHashIndireta *th) {
    for (int i = 0; i < 31; i++) {
        Celula *atual = th->tabela[i];
        while (atual != NULL) {
            Celula *temp = atual;
            atual = atual->prox;
            free(temp);
        }
    }
}

int main() {
    ColecaoRestaurantes colecao = lerCsvAutomatico();
    TabelaHashIndireta th;
    initHash(&th);
    
    int id;
    while (scanf("%d", &id) == 1 && id != -1) {
        Restaurante *r = buscarPorId(&colecao, id);
        if (r != NULL) inserirHash(&th, r);
    }

    int ch;
    while ((ch = getchar()) != '\n' && ch != EOF) { }

    char linha[256];
    long comparacoes = 0;
    clock_t inicio = clock();

    while (fgets(linha, sizeof(linha), stdin) != NULL) {
        removerQuebraDeLinha(linha);
        if (strcmp(linha, "FIM") == 0) break;
        comparacoes += pesquisarHash(&th, linha);
    }

    clock_t fim = clock();
    double tempoSegundos = (double) (fim - inicio) / CLOCKS_PER_SEC;

    escreverLog(comparacoes, tempoSegundos);

    liberarHash(&th);
    for (int i = 0; i < colecao.tamanho; i++) liberarRestaurante(&colecao.restaurantes[i]);
    free(colecao.restaurantes);
    return 0;
}
