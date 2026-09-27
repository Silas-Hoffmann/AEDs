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

typedef struct No {
    Veiculo veiculo;
    struct No *proximo;
} No;

typedef struct {
    No *inicio;
    int quantidade;
} Lista;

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

char *proximoCampo(char **linha) {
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

int converterInteiro(const char *texto) {
    char campo[TAMANHO_CAMPO];
    copiarCampo(campo, sizeof(campo), texto);
    return (int)strtol(campo, NULL, 10);
}

double converterDecimal(const char *texto) {
    char campo[TAMANHO_CAMPO];
    copiarCampo(campo, sizeof(campo), texto);
    return strtod(campo, NULL);
}

Data parseData(const char *texto) {
    Data data = {0, 0, 0};
    char campo[TAMANHO_CAMPO];
    copiarCampo(campo, sizeof(campo), texto);
    sscanf(campo, "%d-%d-%d", &data.ano, &data.mes, &data.dia);
    return data;
}

void parseCombustiveis(Veiculo *veiculo, const char *texto) {
    char copia[TAMANHO_CAMPO];
    copiarCampo(copia, sizeof(copia), texto);
    veiculo->quantidadeCombustiveis = 0;
    char *inicio = copia;
    
    while (*inicio != '\0' && veiculo->quantidadeCombustiveis < TAMANHO_COMBUSTIVEL) {
        char *separador = strchr(inicio, ';');
        if (separador != NULL) {
            *separador = '\0';
        }
        
        copiarCampo(veiculo->combustivel[veiculo->quantidadeCombustiveis++], TAMANHO_CAMPO, inicio);
        
        if (separador == NULL) {
            break;
        }
        
        inicio = separador + 1;
    }
}

void parseVeiculo(Veiculo *veiculo, char *linha) {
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
}

void imprimirVeiculo(const Veiculo *veiculo) {
    printf("[%d ## %s ## %s ## %d ## %s ## [", veiculo->id, veiculo->marca, veiculo->modelo, veiculo->ano, veiculo->categoria);
    
    for (int i = 0; i < veiculo->quantidadeCombustiveis; i++) {
        if (i > 0) {
            printf(",");
        }
        printf("%s", veiculo->combustivel[i]);
    }
    
    printf("] ## %d ## %.1f ## %s ## %s ## %.2f ## %.2f ## %.1f ## %s ## %02d/%02d/%04d]\n", 
           veiculo->cilindros, veiculo->cilindrada, veiculo->transmissao, veiculo->tracao, 
           veiculo->consumoCidade, veiculo->consumoEstrada, veiculo->co2, 
           veiculo->turbo ? "true" : "false", veiculo->dataRegistro.dia, 
           veiculo->dataRegistro.mes, veiculo->dataRegistro.ano);
}

Veiculo *pesquisaId(Veiculo *veiculos, int quantidade, int id) {
    for (int i = 0; i < quantidade; i++) {
        if (veiculos[i].id == id) {
            return &veiculos[i];
        }
    }
    return NULL;
}

int carregarVeiculos(Veiculo **resultado) {
    FILE *arquivo = fopen(CAMINHO_CSV, "r");
    if (arquivo == NULL) {
        return 0;
    }
    
    int capacidade = 128;
    int quantidade = 0;
    Veiculo *veiculos = malloc(capacidade * sizeof(Veiculo));
    char linha[TAMANHO_LINHA];
    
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
        
        parseVeiculo(&veiculos[quantidade++], linha);
    }
    
    fclose(arquivo);
    *resultado = veiculos;
    return quantidade;
}

void imprimirRemovido(Veiculo veiculo) {
    printf("(R)%s %s\n", veiculo.marca, veiculo.modelo);
}

void inserirInicio(Lista *lista, Veiculo veiculo) {
    No *novo = malloc(sizeof(No));
    novo->veiculo = veiculo;
    novo->proximo = lista->inicio;
    lista->inicio = novo;
    lista->quantidade++;
}

void inserirFim(Lista *lista, Veiculo veiculo) {
    No *novo = malloc(sizeof(No));
    novo->veiculo = veiculo;
    novo->proximo = NULL;
    
    if (lista->inicio == NULL) {
        lista->inicio = novo;
    } else {
        No *atual = lista->inicio;
        while (atual->proximo != NULL) {
            atual = atual->proximo;
        }
        atual->proximo = novo;
    }
    
    lista->quantidade++;
}

void inserir(Lista *lista, Veiculo veiculo, int posicao) {
    if (posicao <= 0) {
        inserirInicio(lista, veiculo);
        return;
    }
    
    if (posicao >= lista->quantidade) {
        inserirFim(lista, veiculo);
        return;
    }
    
    No *anterior = lista->inicio;
    for (int i = 1; i < posicao; i++) {
        anterior = anterior->proximo;
    }
    
    No *novo = malloc(sizeof(No));
    novo->veiculo = veiculo;
    novo->proximo = anterior->proximo;
    anterior->proximo = novo;
    lista->quantidade++;
}

Veiculo removerInicio(Lista *lista) {
    No *removido = lista->inicio;
    Veiculo veiculo = removido->veiculo;
    lista->inicio = removido->proximo;
    free(removido);
    lista->quantidade--;
    return veiculo;
}

Veiculo removerFim(Lista *lista) {
    if (lista->inicio->proximo == NULL) {
        return removerInicio(lista);
    }
    
    No *anterior = lista->inicio;
    while (anterior->proximo->proximo != NULL) {
        anterior = anterior->proximo;
    }
    
    No *removido = anterior->proximo;
    Veiculo veiculo = removido->veiculo;
    anterior->proximo = NULL;
    free(removido);
    lista->quantidade--;
    return veiculo;
}

Veiculo remover(Lista *lista, int posicao) {
    if (posicao <= 0) {
        return removerInicio(lista);
    }
    
    if (posicao >= lista->quantidade - 1) {
        return removerFim(lista);
    }
    
    No *anterior = lista->inicio;
    for (int i = 1; i < posicao; i++) {
        anterior = anterior->proximo;
    }
    
    No *removido = anterior->proximo;
    Veiculo veiculo = removido->veiculo;
    anterior->proximo = removido->proximo;
    free(removido);
    lista->quantidade--;
    return veiculo;
}

int main(void) {
    Veiculo *todos;
    int quantidadeTodos = carregarVeiculos(&todos);
    
    if (quantidadeTodos == 0) {
        return 1;
    }
    
    Lista lista = {NULL, 0};
    char linha[TAMANHO_LINHA];
    
    while (fgets(linha, sizeof(linha), stdin) != NULL) {
        int id;
        
        if (sscanf(linha, "%d", &id) != 1) {
            break;
        }
        
        if (id == -1) {
            break;
        }
        
        Veiculo *veiculo = pesquisaId(todos, quantidadeTodos, id);
        
        if (veiculo != NULL) {
            inserirFim(&lista, *veiculo);
        }
    }
    
    if (fgets(linha, sizeof(linha), stdin) != NULL) {
        int comandos = atoi(linha);
        
        for (int i = 0; i < comandos && fgets(linha, sizeof(linha), stdin) != NULL; i++) {
            int id, posicao;
            
            if (strncmp(linha, "II", 2) == 0) {
                sscanf(linha + 2, "%d", &id);
                Veiculo *veiculo = pesquisaId(todos, quantidadeTodos, id);
                if (veiculo != NULL) {
                    inserirInicio(&lista, *veiculo);
                }
            } else if (strncmp(linha, "IF", 2) == 0) {
                sscanf(linha + 2, "%d", &id);
                Veiculo *veiculo = pesquisaId(todos, quantidadeTodos, id);
                if (veiculo != NULL) {
                    inserirFim(&lista, *veiculo);
                }
            } else if (strncmp(linha, "I*", 2) == 0) {
                sscanf(linha + 2, "%d %d", &posicao, &id);
                Veiculo *veiculo = pesquisaId(todos, quantidadeTodos, id);
                if (veiculo != NULL) {
                    inserir(&lista, *veiculo, posicao);
                }
            } else if (strncmp(linha, "RI", 2) == 0 && lista.quantidade > 0) {
                imprimirRemovido(removerInicio(&lista));
            } else if (strncmp(linha, "RF", 2) == 0 && lista.quantidade > 0) {
                imprimirRemovido(removerFim(&lista));
            } else if (strncmp(linha, "R*", 2) == 0 && lista.quantidade > 0) {
                sscanf(linha + 2, "%d", &posicao);
                imprimirRemovido(remover(&lista, posicao));
            }
        }
    }
    
    No *atual = lista.inicio;
    while (atual != NULL) {
        imprimirVeiculo(&atual->veiculo);
        No *proximo = atual->proximo;
        free(atual);
        atual = proximo;
    }
    
    free(todos);
    return 0;
}