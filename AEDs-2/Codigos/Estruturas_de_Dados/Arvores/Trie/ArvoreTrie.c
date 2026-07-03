#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

#define TAMANHO_ALFABETO 255

struct No {
	char elemento;
	struct No** prox;
	bool folha;
};

struct arvore {
	struct No* raiz;
};

static int hash(char x) {
	return (int)x;
}

static struct No* criarNoComElemento(char elemento) {
	struct No* novo = (struct No*)malloc(sizeof(struct No));
	if (novo != NULL) {
		novo->elemento = elemento;
		novo->prox = (struct No**)malloc(TAMANHO_ALFABETO * sizeof(struct No*));
		novo->folha = false;

		if (novo->prox != NULL) {
			for (int i = 0; i < TAMANHO_ALFABETO; i++) {
				novo->prox[i] = NULL;
			}
		} else {
			free(novo);
			novo = NULL;
		}
	}
	return novo;
}

struct No* criarNo(void) {
	return criarNoComElemento(' ');
}

struct arvore* criarArvore(void) {
	struct arvore* arv = (struct arvore*)malloc(sizeof(struct arvore));
	if (arv != NULL) {
		arv->raiz = criarNo();
		if (arv->raiz == NULL) {
			free(arv);
			arv = NULL;
		}
	}
	return arv;
}

void liberarNo_rec(struct No* no) {
	if (no != NULL) {
		if (no->prox != NULL) {
			for (int i = 0; i < 255; i++) {
				if (no->prox[i] != NULL) {
					liberarNo_rec(no->prox[i]);
				}
			}
			free(no->prox);
		}
		free(no);
	}
}

void liberarArvore(struct arvore* arv) {
	if (arv == NULL) {
		fprintf(stderr, "Erro na chamada de liberarArvore: arvore nula!\n");
		return;
	}

	liberarNo_rec(arv->raiz);
	arv->raiz = NULL;
}

static bool pesquisar_rec(const char* s, struct No* no, int i) {
	if (s == NULL || no == NULL) {
		fprintf(stderr, "Erro na chamada de pesquisar!\n");
		return false;
	}

	if (s[i] == '\0') {
		fprintf(stderr, "Erro ao pesquisar!\n");
		return false;
	}

	int indice = hash(s[i]);
	if (indice < 0 || indice >= TAMANHO_ALFABETO) {
		fprintf(stderr, "Erro ao pesquisar: caractere fora da faixa!\n");
		return false;
	}

	if (no->prox[indice] == NULL) {
		return false;
	} else if (s[i + 1] == '\0') {
		return no->prox[indice]->folha == true;
	} else {
		return pesquisar_rec(s, no->prox[indice], i + 1);
	}
}
bool pesquisar(struct arvore* arv, const char* s) {
	if (arv == NULL || arv->raiz == NULL) {
		fprintf(stderr, "Erro na chamada de pesquisar: arvore nula!\n");
		return false;
	}

	if (s == NULL || s[0] == '\0') {
		fprintf(stderr, "Erro na chamada de pesquisar: string invalida!\n");
		return false;
	}

	return pesquisar_rec(s, arv->raiz, 0);
}

static void inserir_rec(const char* s, struct No* no, int i) {
	if (s == NULL || no == NULL) {
		fprintf(stderr, "Erro na chamada de inserir!\n");
		return;
	}

	if (s[i] == '\0') {
		fprintf(stderr, "Erro ao inserir: string vazia!\n");
		return;
	}

	int indice = hash(s[i]);
	if (indice < 0 || indice >= TAMANHO_ALFABETO) {
		fprintf(stderr, "Erro ao inserir: caractere fora da faixa!\n");
		return;
	}

	printf("\nEM NO(%c) (%d)", no->elemento, i);

	if (no->prox[indice] == NULL) {
		printf("--> criando filho(%c)", s[i]);
		no->prox[indice] = criarNoComElemento(s[i]);

		if (no->prox[indice] == NULL) {
			fprintf(stderr, "Erro ao inserir: falha de memoria!\n");
			return;
		}

		if (s[i + 1] == '\0') {
			printf("(folha)");
			no->prox[indice]->folha = true;
		} else {
			inserir_rec(s, no->prox[indice], i + 1);
		}
	} else if (no->prox[indice]->folha == false && s[i + 1] != '\0') {
		inserir_rec(s, no->prox[indice], i + 1);
	} else if (no->prox[indice]->folha == true && s[i + 1] == '\0') {
		fprintf(stderr, "Erro ao inserir: palavra ja existente!\n");
	} else {
		fprintf(stderr, "Erro ao inserir!\n");
	}
}
void inserir(struct arvore* arv, const char* s) {
	if (arv == NULL || arv->raiz == NULL) {
		fprintf(stderr, "Erro na chamada de inserir: arvore nula!\n");
		return;
	}

	if (s == NULL || s[0] == '\0') {
		fprintf(stderr, "Erro na chamada de inserir: string invalida!\n");
		return;
	}

	inserir_rec(s, arv->raiz, 0);
}

static void mostrar_rec(const char* prefixo, struct No* no) {
	if (prefixo == NULL || no == NULL) {
		return;
	}

	if (no->folha == true) {
		printf("Palavra: %s%c\n", prefixo, no->elemento);
	} else {
		for (int i = 0; i < TAMANHO_ALFABETO; i++) {
			if (no->prox[i] != NULL) {
				printf("ESTOU EM (%c) E VOU PARA (%c)\n", no->elemento, no->prox[i]->elemento);

				char* novoPrefixo = (char*)malloc((size_t)1024);
				if (novoPrefixo == NULL) {
					fprintf(stderr, "Erro ao mostrar: falha de memoria!\n");
					return;
				}

				snprintf(novoPrefixo, 1024, "%s%c", prefixo, no->elemento);
				mostrar_rec(novoPrefixo, no->prox[i]);
				free(novoPrefixo);
			}
		}
	}
}
void mostrar(struct arvore* arv) {
	if (arv == NULL || arv->raiz == NULL) {
		fprintf(stderr, "Erro na chamada de mostrar: arvore nula!\n");
		return;
	}

	mostrar_rec("", arv->raiz);
}

static int contarAs_rec(struct No* no) {
	if (no == NULL) {
		return 0;
	}

	int resp = (no->elemento == 'A') ? 1 : 0;

	if (no->folha == false && no->prox != NULL) {
		for (int i = 0; i < TAMANHO_ALFABETO; i++) {
			if (no->prox[i] != NULL) {
				resp += contarAs_rec(no->prox[i]);
			}
		}
	}

	return resp;
}
int contarAs(struct arvore* arv) {
	if (arv == NULL || arv->raiz == NULL) {
		return 0;
	}

	return contarAs_rec(arv->raiz);
}
