#include <stdbool.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define CAMINHO_CSV "/tmp/veiculos.csv"
#define LINHA 4096
#define CAMPO 256
#define COMBUSTIVEIS 16

typedef struct {
    int ano;
    int mes;
    int dia;
} Data;

typedef struct {
    int id;
    int ano;
    int cilindros;
    int quantidadeCombustiveis;
    char marca[CAMPO];
    char modelo[CAMPO];
    char categoria[CAMPO];
    char combustivel[COMBUSTIVEIS][CAMPO];
    double cilindrada;
    double consumoCidade;
    double consumoEstrada;
    double co2;
    char transmissao[CAMPO];
    char tracao[CAMPO];
    bool turbo;
    Data dataRegistro;
} Veiculo;

void copiarCampo(char *destino, int tamanho, const char *origem) {
    while (*origem == ' ' || *origem == '\t' || *origem == '\n' || *origem == '\r') {
        origem++;
    }
    
    snprintf(destino, tamanho, "%s", origem);
    int fim = (int)strlen(destino);
    
    while (fim > 0 && (destino[fim - 1] == ' ' || destino[fim - 1] == '\t' || destino[fim - 1] == '\n' || destino[fim - 1] == '\r')) {
        destino[--fim] = '\0';
    }
}

char *campoSeguinte(char **linha) {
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

int inteiro(const char *texto) {
    char campo[CAMPO];
    copiarCampo(campo, sizeof(campo), texto);
    return (int)strtol(campo, NULL, 10);
}

double decimal(const char *texto) {
    char campo[CAMPO];
    copiarCampo(campo, sizeof(campo), texto);
    return strtod(campo, NULL);
}

void minusculas(char *destino, const char *origem) {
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

void combustiveis(Veiculo *veiculo, const char *texto) {
    char copia[CAMPO];
    copiarCampo(copia, sizeof(copia), texto);
    veiculo->quantidadeCombustiveis = 0;
    
    char *inicio = copia;
    while (*inicio != '\0' && veiculo->quantidadeCombustiveis < COMBUSTIVEIS) {
        char *separador = strchr(inicio, ';');
        if (separador != NULL) {
            *separador = '\0';
        }
        
        copiarCampo(veiculo->combustivel[veiculo->quantidadeCombustiveis++], CAMPO, inicio);
        
        if (separador == NULL) {
            break;
        }
        inicio = separador + 1;
    }
}

void lerVeiculo(Veiculo *veiculo, char *linha) {
    char *cursor = linha;
    char *campos[15];
    
    for (int i = 0; i < 15; i++) {
        campos[i] = campoSeguinte(&cursor);
    }
    
    veiculo->id = inteiro(campos[0]);
    copiarCampo(veiculo->marca, CAMPO, campos[1]);
    copiarCampo(veiculo->modelo, CAMPO, campos[2]);
    veiculo->ano = inteiro(campos[3]);
    copiarCampo(veiculo->categoria, CAMPO, campos[4]);
    combustiveis(veiculo, campos[5]);
    veiculo->cilindros = inteiro(campos[6]);
    veiculo->cilindrada = decimal(campos[7]);
    copiarCampo(veiculo->transmissao, CAMPO, campos[8]);
    copiarCampo(veiculo->tracao, CAMPO, campos[9]);
    veiculo->consumoCidade = decimal(campos[10]);
    veiculo->consumoEstrada = decimal(campos[11]);
    veiculo->co2 = decimal(campos[12]);
    veiculo->turbo = strcmp(campos[13], "true") == 0;
    
    char data[CAMPO];
    copiarCampo(data, sizeof(data), campos[14]);
    sscanf(data, "%d-%d-%d", &veiculo->dataRegistro.ano, &veiculo->dataRegistro.mes, &veiculo->dataRegistro.dia);
}

int carregar(Veiculo **resultado) {
    FILE *arquivo = fopen(CAMINHO_CSV, "r");
    if (arquivo == NULL) {
        return 0;
    }
    
    int capacidade = 128;
    int quantidade = 0;
    Veiculo *veiculos = malloc(capacidade * sizeof(Veiculo));
    char linha[LINHA];
    
    if (veiculos == NULL) {
        fclose(arquivo);
        return 0;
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
                return 0;
            }
            veiculos = temporario;
        }
        lerVeiculo(&veiculos[quantidade++], linha);
    }
    
    fclose(arquivo);
    *resultado = veiculos;
    return quantidade;
}

Veiculo *porId(Veiculo *veiculos, int quantidade, int id) {
    for (int i = 0; i < quantidade; i++) {
        if (veiculos[i].id == id) {
            return &veiculos[i];
        }
    }
    return NULL;
}

int compararModelo(Veiculo *a, Veiculo *b) {
    char modeloA[CAMPO], modeloB[CAMPO];
    minusculas(modeloA, a->modelo);
    minusculas(modeloB, b->modelo);
    return strcmp(modeloA, modeloB);
}

void selectionSort(Veiculo *veiculos, int quantidade) {
    for (int i = 0; i + 1 < quantidade; i++) {
        int menor = i;
        for (int j = i + 1; j < quantidade; j++) {
            if (compararModelo(&veiculos[j], &veiculos[menor]) < 0) {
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

bool pesquisaBinaria(Veiculo *veiculos, int quantidade, char *texto) {
    char procurado[CAMPO];
    minusculas(procurado, texto);
    int esquerda = 0;
    int direita = quantidade - 1;
    
    while (esquerda <= direita) {
        int meio = esquerda + (direita - esquerda) / 2;
        char atual[CAMPO];
        minusculas(atual, veiculos[meio].modelo);
        
        int comparacao = strcmp(procurado, atual);
        if (comparacao == 0) {
            return true;
        }
        if (comparacao < 0) {
            direita = meio - 1;
        } else {
            esquerda = meio + 1;
        }
    }
    return false;
}

int main(void) {
    Veiculo *todos;
    int quantidadeTodos = carregar(&todos);
    
    if (quantidadeTodos == 0) {
        return 1;
    }
    
    int capacidade = 128;
    int quantidade = 0;
    Veiculo *selecionados = malloc(capacidade * sizeof(Veiculo));
    char linha[LINHA];
    
    while (fgets(linha, sizeof(linha), stdin) != NULL) {
        int id;
        if (sscanf(linha, "%d", &id) != 1 || id == -1) {
            break;
        }
        
        Veiculo *veiculo = porId(todos, quantidadeTodos, id);
        if (veiculo != NULL) {
            if (quantidade == capacidade) {
                capacidade *= 2;
                selecionados = realloc(selecionados, capacidade * sizeof(Veiculo));
            }
            selecionados[quantidade++] = *veiculo;
        }
    }
    
    selectionSort(selecionados, quantidade);
    
    while (fgets(linha, sizeof(linha), stdin) != NULL) {
        linha[strcspn(linha, "\r\n")] = '\0';
        if (strcmp(linha, "FIM") == 0) {
            break;
        }
        printf("%s\n", pesquisaBinaria(selecionados, quantidade, linha) ? "SIM" : "NAO");
    }
    
    free(selecionados);
    free(todos);
    
    return 0;
}