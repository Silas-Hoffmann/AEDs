#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>

#define CAMINHO_CSV "/tmp/veiculos.csv"
#define TAMANHO_LINHA 4096
#define TAMANHO_CAMPO 256
#define TAMANHO_COMBUSTIVEL 16

static int str_len(const char *s) {
    int i = 0;
    while (s[i] != '\0') {
        i++;
    }
    return i;
}

static int str_cmp(const char *s1, const char *s2) {
    int i = 0;
    while (s1[i] != '\0' && s2[i] != '\0') {
        if (s1[i] != s2[i]) {
            return (unsigned char)s1[i] - (unsigned char)s2[i];
        }
        i++;
    }
    return (unsigned char)s1[i] - (unsigned char)s2[i];
}

static char *str_chr(char *s, char c) {
    while (*s != '\0') {
        if (*s == c) {
            return s;
        }
        s++;
    }
    if (c == '\0') {
        return s;
    }
    return NULL;
}

typedef struct {
    int ano;
    int mes;
    int dia;
} Data;

typedef struct {
    int id;
    char marca[TAMANHO_CAMPO];
    char modelo[TAMANHO_CAMPO];
    int ano;
    char categoria[TAMANHO_CAMPO];
    char combustivel[TAMANHO_COMBUSTIVEL][TAMANHO_CAMPO];
    int quantidadeCombustiveis;
    int cilindros;
    double cilindrada;
    char transmissao[TAMANHO_CAMPO];
    char tracao[TAMANHO_CAMPO];
    double consumoCidade;
    double consumoEstrada;
    double co2;
    bool turbo;
    Data dataRegistro;
} Veiculo;

typedef struct NoArv {
    Veiculo *elemento;
    struct NoArv *esq;
    struct NoArv *dir;
} NoArv;

static void copiarCampo(char *destino, int tamanho, const char *origem) {
    while (*origem == ' ' || *origem == '\t' || *origem == '\n' || *origem == '\r') {
        origem++;
    }

    snprintf(destino, tamanho, "%s", origem);
    int fim = str_len(destino);
    while (fim > 0 && (destino[fim - 1] == ' ' || destino[fim - 1] == '\t'
            || destino[fim - 1] == '\n' || destino[fim - 1] == '\r')) {
        destino[--fim] = '\0';
    }
}

static void removerQuebraDeLinha(char *s) {
    int len = str_len(s);
    while (len > 0 && (s[len - 1] == '\n' || s[len - 1] == '\r')) {
        s[len - 1] = '\0';
        len--;
    }
}

static char *proximoCampo(char **linha) {
    char *campo = *linha;
    char *separador = str_chr(campo, ',');

    if (separador != NULL) {
        *separador = '\0';
        *linha = separador + 1;
    } else {
        *linha = campo + str_len(campo);
    }

    return campo;
}

static int converterInteiro(const char *texto) {
    char campo[TAMANHO_CAMPO];
    copiarCampo(campo, sizeof(campo), texto);
    return (int)strtol(campo, NULL, 10);
}

static double converterDecimal(const char *texto) {
    char campo[TAMANHO_CAMPO];
    copiarCampo(campo, sizeof(campo), texto);
    return strtod(campo, NULL);
}

static Data parseData(const char *texto) {
    Data data = {0, 0, 0};
    char campo[TAMANHO_CAMPO];
    copiarCampo(campo, sizeof(campo), texto);

    if (sscanf(campo, "%d-%d-%d", &data.ano, &data.mes, &data.dia) != 3) {
        data.ano = 0;
        data.mes = 0;
        data.dia = 0;
    }

    return data;
}

static void parseCombustiveis(Veiculo *veiculo, const char *texto) {
    char copia[TAMANHO_CAMPO];
    copiarCampo(copia, sizeof(copia), texto);
    veiculo->quantidadeCombustiveis = 0;

    if (copia[0] == '\0') {
        return;
    }

    char *inicio = copia;
    while (*inicio != '\0' && veiculo->quantidadeCombustiveis < TAMANHO_COMBUSTIVEL) {
        char *separador = str_chr(inicio, ';');
        if (separador != NULL) {
            *separador = '\0';
        }

        copiarCampo(veiculo->combustivel[veiculo->quantidadeCombustiveis],
                TAMANHO_CAMPO, inicio);
        veiculo->quantidadeCombustiveis++;

        if (separador == NULL) {
            break;
        }
        inicio = separador + 1;
    }
}

static int parseVeiculo(Veiculo *veiculo, char *linha) {
    char *cursor = linha;
    char *campos[15];

    for (int i = 0; i < 15; i++) {
        campos[i] = proximoCampo(&cursor);
    }

    veiculo->id = converterInteiro(campos[0]);
    copiarCampo(veiculo->marca, sizeof(veiculo->marca), campos[1]);
    copiarCampo(veiculo->modelo, sizeof(veiculo->modelo), campos[2]);
    veiculo->ano = converterInteiro(campos[3]);
    copiarCampo(veiculo->categoria, sizeof(veiculo->categoria), campos[4]);
    parseCombustiveis(veiculo, campos[5]);
    veiculo->cilindros = converterInteiro(campos[6]);
    veiculo->cilindrada = converterDecimal(campos[7]);
    copiarCampo(veiculo->transmissao, sizeof(veiculo->transmissao), campos[8]);
    copiarCampo(veiculo->tracao, sizeof(veiculo->tracao), campos[9]);
    veiculo->consumoCidade = converterDecimal(campos[10]);
    veiculo->consumoEstrada = converterDecimal(campos[11]);
    veiculo->co2 = converterDecimal(campos[12]);
    veiculo->turbo = str_cmp(campos[13], "true") == 0;
    veiculo->dataRegistro = parseData(campos[14]);

    return 1;
}

static void imprimirVeiculo(const Veiculo *veiculo) {
    printf("[%d ## %s ## %s ## %d ## %s ## [", veiculo->id, veiculo->marca,
            veiculo->modelo, veiculo->ano, veiculo->categoria);

    for (int i = 0; i < veiculo->quantidadeCombustiveis; i++) {
        if (i > 0) {
            printf(",");
        }
        printf("%s", veiculo->combustivel[i]);
    }

    printf("] ## %d ## %.1f ## %s ## %s ## %.2f ## %.2f ## %.1f ## %s ## %02d/%02d/%04d]\n",
            veiculo->cilindros, veiculo->cilindrada, veiculo->transmissao,
            veiculo->tracao, veiculo->consumoCidade, veiculo->consumoEstrada,
            veiculo->co2, veiculo->turbo ? "true" : "false",
            veiculo->dataRegistro.dia, veiculo->dataRegistro.mes,
            veiculo->dataRegistro.ano);
}

static Veiculo *pesquisaSequencial(Veiculo *veiculos, int quantidade, int id) {
    for (int i = 0; i < quantidade; i++) {
        if (veiculos[i].id == id) {
            return &veiculos[i];
        }
    }
    return NULL;
}

static NoArv *criarNo(Veiculo *v) {
    NoArv *n = (NoArv *) malloc(sizeof(NoArv));
    n->elemento = v;
    n->esq = n->dir = NULL;
    return n;
}

static void inserirArvore(NoArv **raiz, Veiculo *v) {
    if (*raiz == NULL) {
        *raiz = criarNo(v);
        return;
    }
    int cmp = str_cmp(v->modelo, (*raiz)->elemento->modelo);
    if (cmp < 0) {
        inserirArvore(&(*raiz)->esq, v);
    } else if (cmp > 0) {
        inserirArvore(&(*raiz)->dir, v);
    }
}

static void pesquisarComCaminho(NoArv *raiz, const char *chave) {
    char caminho[2048] = "";
    int pos = 0;
    NoArv *atual = raiz;

    if (atual == NULL) {
        printf("raiz NAO\n");
        return;
    }

    pos += snprintf(caminho + pos, sizeof(caminho) - pos, "raiz");
    while (atual != NULL) {
        int cmp = str_cmp(chave, atual->elemento->modelo);
        if (cmp == 0) {
            printf("%s SIM\n", caminho);
            return;
        } else if (cmp < 0) {
            pos += snprintf(caminho + pos, sizeof(caminho) - pos, " esq");
            atual = atual->esq;
        } else {
            pos += snprintf(caminho + pos, sizeof(caminho) - pos, " dir");
            atual = atual->dir;
        }
    }

    printf("%s NAO\n", caminho);
}

static void imprimirEmOrdem(NoArv *raiz) {
    if (raiz == NULL) {
        return;
    }
    imprimirEmOrdem(raiz->esq);
    imprimirVeiculo(raiz->elemento);
    imprimirEmOrdem(raiz->dir);
}

static void liberarArvore(NoArv *raiz) {
    if (raiz == NULL) {
        return;
    }
    liberarArvore(raiz->esq);
    liberarArvore(raiz->dir);
    free(raiz);
}

int main(void) {
    FILE *arquivo = fopen(CAMINHO_CSV, "r");
    if (arquivo == NULL) {
        return 1;
    }

    int capacidade = 128;
    int quantidade = 0;
    Veiculo *veiculos = malloc(capacidade * sizeof(Veiculo));
    char linha[TAMANHO_LINHA];

    if (veiculos == NULL) {
        fclose(arquivo);
        return 1;
    }

    fgets(linha, sizeof(linha), arquivo);
    while (fgets(linha, sizeof(linha), arquivo) != NULL) {
        if (linha[0] == '\n' || linha[0] == '\r' || linha[0] == '\0') {
            continue;
        }

        if (quantidade == capacidade) {
            capacidade *= 2;
            Veiculo *temporario = realloc(veiculos, capacidade * sizeof(Veiculo));
            if (temporario == NULL) {
                free(veiculos);
                fclose(arquivo);
                return 1;
            }
            veiculos = temporario;
        }

        if (parseVeiculo(&veiculos[quantidade], linha)) {
            quantidade++;
        }
    }
    fclose(arquivo);

    NoArv *raiz = NULL;
    int id;

    while (scanf("%d", &id) == 1 && id != -1) {
        Veiculo *encontrado = pesquisaSequencial(veiculos, quantidade, id);
        if (encontrado != NULL) {
            inserirArvore(&raiz, encontrado);
        }
    }

    int ch;
    while ((ch = getchar()) != '\n' && ch != EOF) { }

    char chave[TAMANHO_CAMPO];
    while (fgets(chave, sizeof(chave), stdin) != NULL) {
        removerQuebraDeLinha(chave);
        if (str_cmp(chave, "FIM") == 0) {
            break;
        }
        pesquisarComCaminho(raiz, chave);
    }

    imprimirEmOrdem(raiz);

    liberarArvore(raiz);
    free(veiculos);
    return 0;
}
