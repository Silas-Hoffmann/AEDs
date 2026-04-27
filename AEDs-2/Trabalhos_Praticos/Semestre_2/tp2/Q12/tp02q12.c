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

typedef struct {
    Restaurante **elementos;
    int topo;
    int capacidade;
} Pilha;

static Pilha *criarPilha() {
    Pilha *pilha = (Pilha *) malloc(sizeof(Pilha));
    pilha->capacidade = 10;
    pilha->topo = -1;
    pilha->elementos = (Restaurante **) malloc(sizeof(Restaurante *) * pilha->capacidade);
    return pilha;
}

static void redimensionarPilha(Pilha *pilha) {
    if (pilha->topo + 1 == pilha->capacidade) {
        pilha->capacidade *= 2;
        pilha->elementos = (Restaurante **) realloc(pilha->elementos, sizeof(Restaurante *) * pilha->capacidade);
    }
}

static void empilhar(Pilha *pilha, Restaurante *restaurante) {
    redimensionarPilha(pilha);
    pilha->elementos[++pilha->topo] = restaurante;
}

static Restaurante *desempilhar(Pilha *pilha) {
    if (pilha->topo < 0) {
        return NULL;
    }
    return pilha->elementos[pilha->topo--];
}

static void mostrarPilha(Pilha *pilha) {
    for (int i = pilha->topo; i >= 0; i--) {
        formatarRestaurante(pilha->elementos[i]);
    }
}

static void liberarPilha(Pilha *pilha) {
    free(pilha->elementos);
    free(pilha);
}

static void limparRecursos(Pilha *pilha, ColecaoRestaurantes *colecao) {
    liberarPilha(pilha);
    for (int i = 0; i < colecao->tamanho; i++) {
        liberarRestaurante(&colecao->restaurantes[i]);
    }
    free(colecao->restaurantes);
}

int main() {
    ColecaoRestaurantes colecao = lerCsvAutomatico();
    Pilha *pilha = criarPilha();
    int id;
    char linha[1024];

    while (scanf("%d", &id) == 1 && id != -1) {
        Restaurante *r = buscarPorId(&colecao, id);
        if (r != NULL) {
            empilhar(pilha, r);
        }
    }

    // Limpar a entrada
    if (fgets(linha, sizeof(linha), stdin) != NULL) {
        if (fgets(linha, sizeof(linha), stdin) != NULL) {
            removerQuebraDeLinha(linha);
            int n = atoi(linha);

            for (int i = 0; i < n; i++) {
                if (fgets(linha, sizeof(linha), stdin) == NULL) {
                    break;
                }
                removerQuebraDeLinha(linha);

                if (strlen(linha) == 0) continue;

                char comando = linha[0];

                if (comando == 'I') {
                    // Inserir (empilhar)
                    int idRestaurante = atoi(&linha[2]);
                    Restaurante *r = buscarPorId(&colecao, idRestaurante);
                    if (r != NULL) {
                        empilhar(pilha, r);
                    }
                } else if (comando == 'R') {
                    // Remover (desempilhar)
                    Restaurante *removido = desempilhar(pilha);
                    if (removido != NULL) {
                        printf("(R)%s\n", removido->nome);
                    }
                }
            }
        }
    }

    // Mostrar pilha
    mostrarPilha(pilha);

    limparRecursos(pilha, &colecao);
    return 0;
}
