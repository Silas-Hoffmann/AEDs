#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

#define TAM_MAX_STR 64

typedef struct {
    char **tabela;
    int tamanhoPrincipal;
    int capacidadeReserva;
    int quantidadeReserva;
} TabelaHashComReserva;

int str_len(char *s) {
    int i = 0;
    while (s[i] != '\0') {
        i++;
    }
    return i;
}

int str_cmp(char *s1, char *s2) {
    int i = 0;
    while (s1[i] != '\0' && s2[i] != '\0') {
        if (s1[i] != s2[i]) {
            return s1[i] - s2[i];
        }
        i++;
    }
    return s1[i] - s2[i];
}

char *clonarString(char *origem) {
    int tam = str_len(origem);
    char *copia = (char *) malloc(sizeof(char) * (tam + 1));
    for (int i = 0; i <= tam; i++) {
        copia[i] = origem[i];
    }
    return copia;
}

TabelaHashComReserva *criarTabelaHash(int tamanhoPrincipal, int capacidadeReserva) {
    TabelaHashComReserva *th = (TabelaHashComReserva *) malloc(sizeof(TabelaHashComReserva));
    th->tamanhoPrincipal = tamanhoPrincipal;
    th->capacidadeReserva = capacidadeReserva;
    th->quantidadeReserva = 0;
    th->tabela = (char **) malloc(sizeof(char *) * (tamanhoPrincipal + capacidadeReserva));
    for (int i = 0; i < tamanhoPrincipal + capacidadeReserva; i++) {
        th->tabela[i] = NULL;
    }
    return th;
}

int hash(TabelaHashComReserva *th, char *chave) {
    int soma = 0;
    for (int i = 0; chave[i] != '\0'; i++) {
        soma += (int) chave[i];
    }
    return soma % th->tamanhoPrincipal;
}

bool isPosicaoLivre(TabelaHashComReserva *th, int pos) {
    return th->tabela[pos] == NULL;
}

char *pesquisar(TabelaHashComReserva *th, char *chave) {
    int pos = hash(th, chave);
    if (th->tabela[pos] != NULL && str_cmp(th->tabela[pos], chave) == 0) {
        return th->tabela[pos];
    }
    for (int i = 0; i < th->quantidadeReserva; i++) {
        int posReserva = th->tamanhoPrincipal + i;
        if (th->tabela[posReserva] != NULL && str_cmp(th->tabela[posReserva], chave) == 0) {
            return th->tabela[posReserva];
        }
    }
    return NULL;
}

bool inserir(TabelaHashComReserva *th, char *chave) {
    if (pesquisar(th, chave) != NULL) {
        return false;
    }

    int pos = hash(th, chave);
    if (isPosicaoLivre(th, pos)) {
        th->tabela[pos] = clonarString(chave);
        return true;
    } else if (th->quantidadeReserva < th->capacidadeReserva) {
        th->tabela[th->tamanhoPrincipal + th->quantidadeReserva] = clonarString(chave);
        th->quantidadeReserva++;
        return true;
    }
    return false;
}

char *remover(TabelaHashComReserva *th, char *chave) {
    int pos = hash(th, chave);
    if (th->tabela[pos] != NULL && str_cmp(th->tabela[pos], chave) == 0) {
        char *removido = th->tabela[pos];
        th->tabela[pos] = NULL;
        return removido;
    }
    for (int i = 0; i < th->quantidadeReserva; i++) {
        int posReserva = th->tamanhoPrincipal + i;
        if (th->tabela[posReserva] != NULL && str_cmp(th->tabela[posReserva], chave) == 0) {
            char *removido = th->tabela[posReserva];
            for (int j = i; j < th->quantidadeReserva - 1; j++) {
                th->tabela[th->tamanhoPrincipal + j] = th->tabela[th->tamanhoPrincipal + j + 1];
            }
            th->tabela[th->tamanhoPrincipal + th->quantidadeReserva - 1] = NULL;
            th->quantidadeReserva--;
            return removido;
        }
    }
    return NULL;
}

void mostrar(TabelaHashComReserva *th) {
    for (int i = 0; i < th->tamanhoPrincipal; i++) {
        char *conteudo = (th->tabela[i] == NULL) ? "-" : th->tabela[i];
        printf("%d Principal %s\n", i, conteudo);
    }
    for (int i = 0; i < th->capacidadeReserva; i++) {
        int posReserva = th->tamanhoPrincipal + i;
        char *conteudo = (th->tabela[posReserva] == NULL) ? "-" : th->tabela[posReserva];
        printf("%d Reserva %s\n", posReserva, conteudo);
    }
}

void liberarTabela(TabelaHashComReserva *th) {
    for (int i = 0; i < th->tamanhoPrincipal + th->capacidadeReserva; i++) {
        if (th->tabela[i] != NULL) {
            free(th->tabela[i]);
        }
    }
    free(th->tabela);
    free(th);
}

int main(void) {
    TabelaHashComReserva *th = criarTabelaHash(11, 3);
    char op[16];

    while (scanf("%s", op) == 1) {
        if (str_cmp(op, "I") == 0) {
            char pais[TAM_MAX_STR];
            scanf("%s", pais);
            inserir(th, pais);
        } else if (str_cmp(op, "R") == 0) {
            char pais[TAM_MAX_STR];
            scanf("%s", pais);
            char *rem = remover(th, pais);
            if (rem != NULL) {
                free(rem);
            }
        } else if (str_cmp(op, "P") == 0) {
            char pais[TAM_MAX_STR];
            scanf("%s", pais);
            pesquisar(th, pais);
        } else if (str_cmp(op, "M") == 0) {
            mostrar(th);
        }
    }

    liberarTabela(th);
    return 0;
}
