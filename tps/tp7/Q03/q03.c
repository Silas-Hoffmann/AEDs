#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>
#include <time.h>
#include <math.h>

#define FILE_PATH "/tmp/games.csv"
#define MAX_LINE_SIZE 2048
#define MAX_GAMES 5000

// Struct Game
typedef struct {
    int app_id;
    char name[150];
    char release_date[50];
    int owners;
    float price;
    char languages[500];
    int metacritic;
    int user_score;
    int achievements;
    char publishers[150];
    char developers[150];
    char categories[300];
    char genres[150];
    char tags[300];
} Game;

Game todosJogos[MAX_GAMES];
int totalJogos = 0;
int comparacoes_pesquisa = 0;

void limpar_string(char *str) {
    char *src = str, *dst = str;
    while (*src) {
        if (*src != '\"') {
            *dst++ = *src;
        }
        src++;
    }
    *dst = '\0';
}

void ler_game(char *linha, Game *g) {
    int campo = 0;
    int i = 0, k = 0;
    bool entre_aspas = false;
    char buffer[1024];

    while (linha[i] != '\0' && linha[i] != '\n') {
        if (linha[i] == '\"') {
            entre_aspas = !entre_aspas;
        } else if (linha[i] == ',' && !entre_aspas) {
            buffer[k] = '\0';
            switch (campo) {
                case 0: g->app_id = atoi(buffer); break;
                case 1: strcpy(g->name, buffer); break;
                case 2: limpar_string(buffer); strcpy(g->release_date, buffer); break;
                case 3: g->owners = atoi(buffer); break;
                case 4: g->price = atof(buffer); break;
                case 5: limpar_string(buffer); strcpy(g->languages, buffer); break;
                case 6: g->metacritic = atoi(buffer); break;
                case 7: g->user_score = atoi(buffer); break;
                case 8: g->achievements = atoi(buffer); break;
                case 9: limpar_string(buffer); strcpy(g->publishers, buffer); break;
                case 10: limpar_string(buffer); strcpy(g->developers, buffer); break;
                case 11: limpar_string(buffer); strcpy(g->categories, buffer); break;
                case 12: limpar_string(buffer); strcpy(g->genres, buffer); break;
                case 13: limpar_string(buffer); strcpy(g->tags, buffer); break;
            }
            
            campo++;
            k = 0;
        } else {
            buffer[k++] = linha[i];
        }
        i++;
    }
    buffer[k] = '\0';
    limpar_string(buffer);
    strcpy(g->tags, buffer);
}

void carregar_csv() {
    FILE *file = fopen(FILE_PATH, "r");
    if (!file) {
        printf("Erro ao abrir arquivo %s\n", FILE_PATH);
        exit(1);
    }

    char linha[MAX_LINE_SIZE];
    fgets(linha, MAX_LINE_SIZE, file);

    while (fgets(linha, MAX_LINE_SIZE, file) && totalJogos < MAX_GAMES) {
        ler_game(linha, &todosJogos[totalJogos]);
        totalJogos++;
    }
    fclose(file);
}

Game* buscar_por_id(int id) {
    for (int i = 0; i < totalJogos; i++) {
        if (todosJogos[i].app_id == id) {
            return &todosJogos[i];
        }
    }
    return NULL;
}

// Estrutura AVL
typedef struct No {
    Game elemento;
    struct No *esq, *dir;
    int altura;
} No;

int get_altura(No* no) {
    return (no == NULL) ? 0 : no->altura;
}

int max(int a, int b) {
    return (a > b) ? a : b;
}

int get_fator_balanceamento(No* no) {
    if (no == NULL) return 0;
    return get_altura(no->esq) - get_altura(no->dir);
}

No* novo_no(Game x) {
    No* novo = (No*)malloc(sizeof(No));
    novo->elemento = x;
    novo->esq = NULL;
    novo->dir = NULL;
    novo->altura = 1;
    return novo;
}

No* rotacionar_direita(No* y) {
    No* x = y->esq;
    No* T2 = x->dir;

    x->dir = y;
    y->esq = T2;

    y->altura = max(get_altura(y->esq), get_altura(y->dir)) + 1;
    x->altura = max(get_altura(x->esq), get_altura(x->dir)) + 1;

    return x;
}

No* rotacionar_esquerda(No* x) {
    No* y = x->dir;
    No* T2 = y->esq;

    y->esq = x;
    x->dir = T2;

    x->altura = max(get_altura(x->esq), get_altura(x->dir)) + 1;
    y->altura = max(get_altura(y->esq), get_altura(y->dir)) + 1;

    return y;
}

No* inserir(No* no, Game x) {
    if (no == NULL){
        return novo_no(x);
    }
    int cmp = strcmp(x.name, no->elemento.name);

    if (cmp < 0) {
        no->esq = inserir(no->esq, x);
    } else if (cmp > 0) {
        no->dir = inserir(no->dir, x);
    } else {
        return no;
    }

    no->altura = 1 + max(get_altura(no->esq), get_altura(no->dir));
    int balance = get_fator_balanceamento(no);

    // Esquerda-Esquerda
    if (balance > 1 && strcmp(x.name, no->esq->elemento.name) < 0)
        return rotacionar_direita(no);

    // Direita-Direita
    if (balance < -1 && strcmp(x.name, no->dir->elemento.name) > 0)
        return rotacionar_esquerda(no);

    // Caso Esquerda-Direita
    if (balance > 1 && strcmp(x.name, no->esq->elemento.name) > 0) {
        no->esq = rotacionar_esquerda(no->esq);
        return rotacionar_direita(no);
    }

    // Direita-Esquerda
    if (balance < -1 && strcmp(x.name, no->dir->elemento.name) < 0) {
        no->dir = rotacionar_direita(no->dir);
        return rotacionar_esquerda(no);
    }
    return no;
}

bool pesquisar(No* no, char* nome) {
    if (no == NULL) {
        printf(" NAO\n");
        return false;
    }

    int cmp = strcmp(nome, no->elemento.name);
    comparacoes_pesquisa++;

    if (cmp == 0) {
        printf(" SIM\n");
        return true;
    } else if (cmp < 0) {
        printf(" esq");
        return pesquisar(no->esq, nome);
    } else {
        printf(" dir");
        return pesquisar(no->dir, nome);
    }
}

void criar_log(double tempo) {
    FILE *arq = fopen("881336_avl.txt", "w");
    if (arq) {
        fprintf(arq, "881336\t%.4lf\t%d\n", tempo, comparacoes_pesquisa);
        fclose(arq);
    }
}

int main() {
    clock_t inicio = clock();
    carregar_csv();
    No* raiz = NULL;
    char buffer[300];

    while (fgets(buffer, sizeof(buffer), stdin) != NULL) {
        buffer[strcspn(buffer, "\n")] = 0;
        if (strcmp(buffer, "FIM") == 0) break;

        int id = atoi(buffer);
        Game* g = buscar_por_id(id);
        if (g != NULL) {
            raiz = inserir(raiz, *g);
        }
    }

    while (fgets(buffer, sizeof(buffer), stdin) != NULL) {
        buffer[strcspn(buffer, "\n")] = 0;
        if (strcmp(buffer, "FIM") == 0) break;

        printf("%s: raiz", buffer);
        pesquisar(raiz, buffer);
    }

    clock_t fim = clock();
    double tempo = (double)(fim - inicio) / CLOCKS_PER_SEC;
    criar_log(tempo);
    return 0;
}