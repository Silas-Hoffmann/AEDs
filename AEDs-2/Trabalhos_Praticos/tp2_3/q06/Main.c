#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define CAMINHO_CSV "/tmp/veiculos.csv"
#define TAMANHO_LINHA 4096
#define TAMANHO_CAMPO 256
#define TAMANHO_COMBUSTIVEL 16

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

static void copiarMinusculas(char *destino, const char *origem) {
    int i = 0;
    while (origem[i] != '\0') {
        char caractere = origem[i];
        if (caractere >= 'A' && caractere <= 'Z') {
            caractere = (char)(caractere - 'A' + 'a');
        }
        destino[i] = caractere;
        i++;
    }
    destino[i] = '\0';
}

static void copiarCampo(char *destino, int tamanho, const char *origem) {
    while (*origem == ' ' || *origem == '\t' || *origem == '\n' || *origem == '\r') {
        origem++;
    }

    snprintf(destino, tamanho, "%s", origem);
    int fim = (int)strlen(destino);
    while (fim > 0 && (destino[fim - 1] == ' ' || destino[fim - 1] == '\t'
            || destino[fim - 1] == '\n' || destino[fim - 1] == '\r')) {
        destino[--fim] = '\0';
    }
}

static char *proximoCampo(char **linha) {
    char *campo = *linha;
    char *separador = strchr(campo, ',');

    if (separador != NULL) {
        *separador = '\0';
        *linha = separador + 1;
    } else {
        *linha = campo + strlen(campo);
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
        char *separador = strchr(inicio, ';');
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
    veiculo->turbo = strcmp(campos[13], "true") == 0;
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

static void selectionSort(Veiculo *veiculos, int quantidade) {
    for (int i = 0; i + 1 < quantidade; i++) {
        int menor = i;

        for (int j = i + 1; j < quantidade; j++) {
            char modeloAtual[256];
            char modeloMenor[256];
            copiarMinusculas(modeloAtual, veiculos[j].modelo);
            copiarMinusculas(modeloMenor, veiculos[menor].modelo);
            if (strcmp(modeloAtual, modeloMenor) < 0) {
                menor = j;
            }
        }

        if (menor != i) {
            Veiculo auxiliar = veiculos[i];
            veiculos[i] = veiculos[menor];
            veiculos[menor] = auxiliar;
        }
    }
}

static void radixSort(Veiculo *veiculos, int quantidade) {
    if (quantidade == 0) {
        return;
    }

    Veiculo *auxiliar = malloc(quantidade * sizeof(Veiculo));
    if (auxiliar == NULL) {
        return;
    }

    for (unsigned int deslocamento = 0; deslocamento < 32; deslocamento += 8) {
        int contagem[256] = {0};

        for (int i = 0; i < quantidade; i++) {
            unsigned int chave = ((unsigned int)veiculos[i].ano ^ 0x80000000u)
                    >> deslocamento;
            contagem[chave & 0xFFu]++;
        }

        for (int i = 1; i < 256; i++) {
            contagem[i] += contagem[i - 1];
        }

        for (int i = quantidade; i > 0; i--) {
            int indice = i - 1;
            unsigned int chave = ((unsigned int)veiculos[indice].ano
                    ^ 0x80000000u) >> deslocamento;
            auxiliar[--contagem[chave & 0xFFu]] = veiculos[indice];
        }

        for (int i = 0; i < quantidade; i++) {
            veiculos[i] = auxiliar[i];
        }
    }

    free(auxiliar);
}

static void CountingSort(Veiculo *veiculos, int quantidade) {
    if (quantidade < 2) {
        return;
    }

    int menor = veiculos[0].ano;
    int maior = veiculos[0].ano;
    for (int i = 1; i < quantidade; i++) {
        if (veiculos[i].ano < menor) {
            menor = veiculos[i].ano;
        }
        if (veiculos[i].ano > maior) {
            maior = veiculos[i].ano;
        }
    }

    int intervalo = maior - menor + 1;
    int *contagem = calloc((unsigned int)intervalo, sizeof(int));
    Veiculo *auxiliar = malloc(quantidade * sizeof(Veiculo));
    if (contagem == NULL || auxiliar == NULL) {
        free(contagem);
        free(auxiliar);
        return;
    }

    for (int i = 0; i < quantidade; i++) {
        int indice = veiculos[i].ano - menor;
        contagem[indice]++;
    }

    for (int i = 1; i < intervalo; i++) {
        contagem[i] += contagem[i - 1];
    }

    for (int i = quantidade; i > 0; i--) {
        int indice = i - 1;
        int chave = veiculos[indice].ano - menor;
        auxiliar[--contagem[chave]] = veiculos[indice];
    }

    for (int i = 0; i < quantidade; i++) {
        veiculos[i] = auxiliar[i];
    }

    free(contagem);
    free(auxiliar);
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

    int capacidadeResposta = 128;
    int quantidadeResposta = 0;
    Veiculo *resposta = malloc(capacidadeResposta * sizeof(Veiculo));
    if (resposta == NULL) {
        free(veiculos);
        return 1;
    }

    int id;
    while (scanf("%d", &id) == 1 && id != -1) {
        Veiculo *encontrado = pesquisaSequencial(veiculos, quantidade, id);
        if (encontrado == NULL) {
            continue;
        }

        if (quantidadeResposta == capacidadeResposta) {
            capacidadeResposta *= 2;
            Veiculo *temporario = realloc(resposta,
                    capacidadeResposta * sizeof(Veiculo));
            if (temporario == NULL) {
                free(resposta);
                free(veiculos);
                return 1;
            }
            resposta = temporario;
        }

        resposta[quantidadeResposta++] = *encontrado;
    }

    radixSort(resposta, quantidadeResposta);
    for (int i = 0; i < quantidadeResposta; i++) {
        imprimirVeiculo(&resposta[i]);
    }

    free(resposta);
    free(veiculos);
    return 0;
}
