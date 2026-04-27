#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>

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
    if (copia != NULL){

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
        if (s[i] == ';'){
            quantidade++;
        }
    }
    return quantidade;
}

static char **parseTiposCozinha(char *s, int *qtdTipos) {
    char *copia = dupString(s);
    int quantidade = contarTipos(s);
    char **tipos = (char **) malloc(sizeof(char *) * quantidade);
    int i = 0;
    char *inicio = copia;

    for (int j = 0; ; j++) {
        if (copia[j] == ';' || copia[j] == '\0'){
            char backup = copia[j];
            copia[j] = '\0';
            tipos[i++] = dupString(inicio);
            if (backup == '\0'){
                break;
            }
            inicio = &copia[j + 1];
        }
    }

    free(copia);
    *qtdTipos = quantidade;
    return tipos;
}

static void liberarRestaurante(Restaurante *r) {
    if (r->nome != NULL){
        free(r->nome);
    }
    if (r->cidade != NULL){
        free(r->cidade);
    }
    if (r->faixaPreco != NULL){
        free(r->faixaPreco);
    }
    for (int i = 0; i < r->qtdTiposCozinha; i++) {
        free(r->tiposCozinha[i]);
    }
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
    char abertura[6];
    char fechamento[6];
    sscanf(token, "%5[^-]-%5s", abertura, fechamento);
    abertura[5] = '\0';
    fechamento[5] = '\0';
    char *hIni = abertura;
    char *hFim = fechamento;
    r.horarioAbertura = parseHora(hIni);
    r.horarioFechamento = parseHora(hFim);

    token = strtok(NULL, ",");
    r.dataAbertura = parseData(token);
    token = strtok(NULL, ",");
    r.aberto = (strcmp(token, "true") == 0);

    free(copia);
    return r;
}

static void lerCsv(ColecaoRestaurantes *colecao, char *path) {
    FILE *arquivo = fopen(path, "r");
    if (arquivo == NULL){
        return;
    }

    char linha[1024];
    int quantidade = 0;

    if (fgets(linha, sizeof(linha), arquivo) != NULL){
        while (fgets(linha, sizeof(linha), arquivo) != NULL) {
            if (linha[0] != '\n' && linha[0] != '\r' && linha[0] != '\0'){
                quantidade++;
            }
        }
    }
    fclose(arquivo);

    colecao->restaurantes = (Restaurante *) malloc(sizeof(Restaurante) * quantidade);
    colecao->tamanho = quantidade;

    arquivo = fopen(path, "r");
    if (arquivo == NULL){
        colecao->tamanho = 0;
        return;
    }

    fgets(linha, sizeof(linha), arquivo);
    int i = 0;
    while (fgets(linha, sizeof(linha), arquivo) != NULL) {
        removerQuebraDeLinha(linha);
        if (linha[0] != '\0'){
            colecao->restaurantes[i++] = parseRestaurante(linha);
        }
    }
    fclose(arquivo);
}

static ColecaoRestaurantes lerCsvAutomatico() {
    char *caminhos[] = {
        "../../CSV/restaurantes.csv",
        "../CSV/restaurantes.csv",
        "CSV/restaurantes.csv",
        "restaurantes.csv",
        "/tmp/restaurantes.csv"
    };
    int qtdCaminhos = sizeof(caminhos) / sizeof(caminhos[0]);

    ColecaoRestaurantes colecao;
    colecao.restaurantes = NULL;
    colecao.tamanho = 0;

    for (int i = 0; i < qtdCaminhos; i++) {
        FILE *arquivo = fopen(caminhos[i], "r");
        if (arquivo != NULL){
            fclose(arquivo);
            lerCsv(&colecao, caminhos[i]);
            return colecao;
        }
    }

    return colecao;
}

static Restaurante *buscarPorId(ColecaoRestaurantes *colecao, int id) {
    for (int i = 0; i < colecao->tamanho; i++) {
        if (colecao->restaurantes[i].id == id){
            return &colecao->restaurantes[i];
        }
    }
    return NULL;
}

static void formatarRestaurante(Restaurante *r) {
    printf("[%d ## %s ## %s ## %d ## %.1f ## [", r->id, r->nome, r->cidade, r->capacidade, r->avaliacao);

    for (int i = 0; i < r->qtdTiposCozinha; i++) {
        printf("%s", r->tiposCozinha[i]);
        if (i + 1 < r->qtdTiposCozinha){
            printf(",");
        }
    }

    printf("] ## %s ## %02d:%02d-%02d:%02d ## %02d/%02d/%04d ## %s]\n",
           r->faixaPreco,
           r->horarioAbertura.hora, r->horarioAbertura.minuto,
           r->horarioFechamento.hora, r->horarioFechamento.minuto,
           r->dataAbertura.dia, r->dataAbertura.mes, r->dataAbertura.ano,
           r->aberto ? "true" : "false");
}

static int compararRestaurantes(Restaurante *a, Restaurante *b) {
    if (a->avaliacao < b->avaliacao) return -1;
    if (a->avaliacao > b->avaliacao) return 1;
    return strcmp(a->nome, b->nome);
}

static int particao(Restaurante **vet, int esq, int dir, long *comparacoes, long *movimentacoes) {
    Restaurante *pivo = vet[esq];
    int i = esq;
    int j = dir + 1;

    while (1) {
        do {
            i++;
            (*comparacoes)++;
        } while (i <= dir && compararRestaurantes(vet[i], pivo) < 0);

        do {
            j--;
            (*comparacoes)++;
        } while (j >= esq && compararRestaurantes(vet[j], pivo) > 0);

        if (i >= j) break;

        Restaurante *tmp = vet[i];
        vet[i] = vet[j];
        vet[j] = tmp;
        *movimentacoes += 3;
    }

    Restaurante *tmp = vet[esq];
    vet[esq] = vet[j];
    vet[j] = tmp;
    *movimentacoes += 3;

    return j;
}

static void quicksort(Restaurante **vet, int esq, int dir, long *comparacoes, long *movimentacoes) {
    if (esq < dir) {
        int p = particao(vet, esq, dir, comparacoes, movimentacoes);
        quicksort(vet, esq, p - 1, comparacoes, movimentacoes);
        quicksort(vet, p + 1, dir, comparacoes, movimentacoes);
    }
}

static void ordenarQuicksortPorAvaliacao(Restaurante **vet, int n, long *comparacoes, long *movimentacoes) {
    if (n > 1) {
        quicksort(vet, 0, n - 1, comparacoes, movimentacoes);
    }
}

static void escreverLogQuicksort(char *nomeArquivo, long comparacoes, long movimentacoes, double tempoSegundos) {
    FILE *arq = fopen(nomeArquivo, "w");
    if (arq != NULL){
        fprintf(arq, "843283\t%.6f\t%ld\t%ld\n", tempoSegundos, comparacoes, movimentacoes);
        fclose(arq);
    }
}

int main() {
    ColecaoRestaurantes colecao = lerCsvAutomatico();
    int id;
    int capacidadeSelecionados = 16;
    int qtdSelecionados = 0;
    Restaurante **selecionados = (Restaurante **) malloc(sizeof(Restaurante *) * capacidadeSelecionados);
    long comparacoes = 0;
    long movimentacoes = 0;
    clock_t inicio = clock();

    while (scanf("%d", &id) == 1 && id != -1) {
        Restaurante *r = buscarPorId(&colecao, id);
        if (r != NULL){
            if (qtdSelecionados == capacidadeSelecionados){
                capacidadeSelecionados *= 2;
                selecionados = (Restaurante **) realloc(selecionados, sizeof(Restaurante *) * capacidadeSelecionados);
            }
            selecionados[qtdSelecionados++] = r;
        }
    }

    ordenarQuicksortPorAvaliacao(selecionados, qtdSelecionados, &comparacoes, &movimentacoes);

    for (int i = 0; i < qtdSelecionados; i++) {
        formatarRestaurante(selecionados[i]);
    }

    clock_t fim = clock();
    double tempoSegundos = (double) (fim - inicio) / CLOCKS_PER_SEC;
    escreverLogQuicksort("843283_quicksort.txt", comparacoes, movimentacoes, tempoSegundos);

    free(selecionados);

    for (int i = 0; i < colecao.tamanho; i++) {
        liberarRestaurante(&colecao.restaurantes[i]);
    }
    free(colecao.restaurantes);
    return 0;
}
