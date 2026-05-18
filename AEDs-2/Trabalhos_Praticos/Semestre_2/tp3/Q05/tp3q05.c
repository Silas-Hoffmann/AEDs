#include <stdio.h>
#include <stdlib.h>
#include <string.h>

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

typedef struct No {
	Restaurante *restaurante;
	struct No *prox;
} No;

typedef struct {
	No *primeiro;
	No *ultimo;
	int tamanho;
} ListaRestaurantes;

char *dupString(char *s) {
	size_t len = strlen(s) + 1;
	char *copia = (char *) malloc(len);
	if (copia != NULL) {
		memcpy(copia, s, len);
	}
	return copia;
}

void removerQuebraDeLinha(char *s) {
	size_t len = strlen(s);
	while (len > 0 && (s[len - 1] == '\n' || s[len - 1] == '\r')) {
		s[len - 1] = '\0';
		len--;
	}
}

Data parseData(char *s) {
	Data data;
	sscanf(s, "%d-%d-%d", &data.ano, &data.mes, &data.dia);
	return data;
}

Hora parseHora(char *s) {
	Hora hora;
	sscanf(s, "%d:%d", &hora.hora, &hora.minuto);
	return hora;
}

int contarTipos(char *s) {
	int quantidade = 1;
	for (int i = 0; s[i] != '\0'; i++) {
		if (s[i] == ';') {
			quantidade++;
		}
	}
	return quantidade;
}

char **parseTiposCozinha(char *s, int *qtdTipos) {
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
			if (backup == '\0') {
				break;
			}
			inicio = &copia[j + 1];
		}
	}

	free(copia);
	*qtdTipos = quantidade;
	return tipos;
}

char *trim(char *s) {
	while (*s && (*s == ' ' || *s == '\t')) s++;
	char *end = s + strlen(s) - 1;
	while (end > s && (*end == ' ' || *end == '\t' || *end == '\r' || *end == '\n')) {
		*end = '\0';
		end--;
	}
	return s;
}

void liberarRestaurante(Restaurante *r) {
	if (r->nome != NULL) free(r->nome);
	if (r->cidade != NULL) free(r->cidade);
	if (r->faixaPreco != NULL) free(r->faixaPreco);
	for (int i = 0; i < r->qtdTiposCozinha; i++) {
		free(r->tiposCozinha[i]);
	}
	free(r->tiposCozinha);
}

Restaurante parseRestaurante(char *linha) {
	Restaurante r;
	char *copia = dupString(linha);
	char *token = strtok(copia, ",");

	r.id = atoi(token);
	token = strtok(NULL, ",");
	token = trim(token);
	r.nome = dupString(token);
	token = strtok(NULL, ",");
	token = trim(token);
	r.cidade = dupString(token);
	token = strtok(NULL, ",");
	r.capacidade = atoi(token);
	token = strtok(NULL, ",");
	r.avaliacao = atof(token);
	token = strtok(NULL, ",");
	token = trim(token);
	r.tiposCozinha = parseTiposCozinha(token, &r.qtdTiposCozinha);
	token = strtok(NULL, ",");
	token = trim(token);
	r.faixaPreco = dupString(token);
	token = strtok(NULL, ",");

	char abertura[6];
	char fechamento[6];
	sscanf(token, "%5[^-]-%5s", abertura, fechamento);
	abertura[5] = '\0';
	fechamento[5] = '\0';
	r.horarioAbertura = parseHora(abertura);
	r.horarioFechamento = parseHora(fechamento);

	token = strtok(NULL, ",");
	token = trim(token);
	r.dataAbertura = parseData(token);
	token = strtok(NULL, ",");
	token = trim(token);
	r.aberto = (strcmp(token, "true") == 0);

	free(copia);
	return r;
}

void lerCsv(ColecaoRestaurantes *colecao, char *path) {
	FILE *arquivo = fopen(path, "r");
	if (arquivo == NULL) {
		return;
	}

	char linha[1024];
	int quantidade = 0;

	if (fgets(linha, sizeof(linha), arquivo) != NULL) {
		while (fgets(linha, sizeof(linha), arquivo) != NULL) {
			if (linha[0] != '\n' && linha[0] != '\r' && linha[0] != '\0') {
				quantidade++;
			}
		}
	}
	fclose(arquivo);

	colecao->restaurantes = (Restaurante *) malloc(sizeof(Restaurante) * quantidade);
	colecao->tamanho = quantidade;

	arquivo = fopen(path, "r");
	if (arquivo == NULL) {
		colecao->tamanho = 0;
		return;
	}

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

ColecaoRestaurantes lerCsvAutomatico() {
	char *caminhos[] = {
		"../restaurantes.csv",
		"../../restaurantes.csv",
		"AEDs-2/Trabalhos_Praticos/Semestre_2/tp3/restaurantes.csv",
		"../CSV/restaurantes.csv",
		"CSV/restaurantes.csv",
		"restaurantes.csv",
		"/tmp/restaurantes.csv"
	};
	int qtdCaminhos = (int) (sizeof(caminhos) / sizeof(caminhos[0]));

	ColecaoRestaurantes colecao;
	colecao.restaurantes = NULL;
	colecao.tamanho = 0;

	for (int i = 0; i < qtdCaminhos; i++) {
		FILE *arquivo = fopen(caminhos[i], "r");
		if (arquivo != NULL) {
			fclose(arquivo);
			lerCsv(&colecao, caminhos[i]);
			return colecao;
		}
	}

	return colecao;
}

Restaurante *buscarPorId(ColecaoRestaurantes *colecao, int id) {
	for (int i = 0; i < colecao->tamanho; i++) {
		if (colecao->restaurantes[i].id == id) {
			return &colecao->restaurantes[i];
		}
	}
	return NULL;
}

void formatarRestaurante(Restaurante *r) {
	printf("[%d ## %s ## %s ## %d ## %.1f ## [", r->id, r->nome, r->cidade, r->capacidade, r->avaliacao);

	for (int i = 0; i < r->qtdTiposCozinha; i++) {
		printf("%s", r->tiposCozinha[i]);
		if (i + 1 < r->qtdTiposCozinha) {
			printf(",");
		}
	}

	printf("] ## %s ## %02d:%02d-%02d:%02d ## %02d/%02d/%04d ## %s]\r\n",
		   r->faixaPreco,
		   r->horarioAbertura.hora, r->horarioAbertura.minuto,
		   r->horarioFechamento.hora, r->horarioFechamento.minuto,
		   r->dataAbertura.dia, r->dataAbertura.mes, r->dataAbertura.ano,
		   r->aberto ? "true" : "false");
}

void iniciarLista(ListaRestaurantes *lista) {
	lista->primeiro = NULL;
	lista->ultimo = NULL;
	lista->tamanho = 0;
}

void inserirFim(ListaRestaurantes *lista, Restaurante *restaurante) {
	No *novo = (No *) malloc(sizeof(No));
	novo->restaurante = restaurante;
	novo->prox = NULL;

	if (lista->primeiro == NULL) {
		lista->primeiro = novo;
		lista->ultimo = novo;
	} else {
		lista->ultimo->prox = novo;
		lista->ultimo = novo;
	}

	lista->tamanho++;
}

void inserirInicio(ListaRestaurantes *lista, Restaurante *restaurante) {
	No *novo = (No *) malloc(sizeof(No));
	novo->restaurante = restaurante;
	novo->prox = lista->primeiro;
	lista->primeiro = novo;
	if (lista->ultimo == NULL) {
		lista->ultimo = novo;
	}
	lista->tamanho++;
}

void inserir(ListaRestaurantes *lista, Restaurante *restaurante, int posicao) {
	if (posicao <= 0) {
		inserirInicio(lista, restaurante);
		return;
	}
	if (posicao >= lista->tamanho) {
		inserirFim(lista, restaurante);
		return;
	}

	No *anterior = lista->primeiro;
	for (int i = 0; i < posicao - 1; i++) {
		anterior = anterior->prox;
	}

	No *novo = (No *) malloc(sizeof(No));
	novo->restaurante = restaurante;
	novo->prox = anterior->prox;
	anterior->prox = novo;
	lista->tamanho++;
}

Restaurante *removerInicio(ListaRestaurantes *lista) {
	if (lista->primeiro == NULL) {
		return NULL;
	}

	No *removido = lista->primeiro;
	Restaurante *restaurante = removido->restaurante;
	lista->primeiro = removido->prox;
	if (lista->primeiro == NULL) {
		lista->ultimo = NULL;
	}
	free(removido);
	lista->tamanho--;
	return restaurante;
}

Restaurante *removerFim(ListaRestaurantes *lista) {
	if (lista->primeiro == NULL) {
		return NULL;
	}
	if (lista->primeiro == lista->ultimo) {
		Restaurante *restaurante = lista->primeiro->restaurante;
		free(lista->primeiro);
		lista->primeiro = NULL;
		lista->ultimo = NULL;
		lista->tamanho--;
		return restaurante;
	}

	No *anterior = lista->primeiro;
	while (anterior->prox != lista->ultimo) {
		anterior = anterior->prox;
	}

	Restaurante *restaurante = lista->ultimo->restaurante;
	free(lista->ultimo);
	lista->ultimo = anterior;
	lista->ultimo->prox = NULL;
	lista->tamanho--;
	return restaurante;
}

Restaurante *remover(ListaRestaurantes *lista, int posicao) {
	if (posicao <= 0) {
		return removerInicio(lista);
	}
	if (posicao >= lista->tamanho - 1) {
		return removerFim(lista);
	}

	No *anterior = lista->primeiro;
	for (int i = 0; i < posicao - 1; i++) {
		anterior = anterior->prox;
	}

	No *removido = anterior->prox;
	Restaurante *restaurante = removido->restaurante;
	anterior->prox = removido->prox;
	free(removido);
	lista->tamanho--;
	return restaurante;
}

void mostrar(ListaRestaurantes *lista) {
	for (No *atual = lista->primeiro; atual != NULL; atual = atual->prox) {
		formatarRestaurante(atual->restaurante);
	}
}

int main() {
	ColecaoRestaurantes colecao = lerCsvAutomatico();
	ListaRestaurantes lista;
	iniciarLista(&lista);

	int id;
	while (scanf("%d", &id) == 1 && id != -1) {
		Restaurante *restaurante = buscarPorId(&colecao, id);
		if (restaurante != NULL) {
			inserirFim(&lista, restaurante);
		}
	}

	int n;
	scanf("%d", &n);

	char comando[16];
	for (int i = 0; i < n; i++) {
		scanf(" %15s", comando);

		if (strcmp(comando, "II") == 0) {
			scanf("%d", &id);
			Restaurante *restaurante = buscarPorId(&colecao, id);
			if (restaurante != NULL) {
				inserirInicio(&lista, restaurante);
			}
		} else if (strcmp(comando, "IF") == 0) {
			scanf("%d", &id);
			Restaurante *restaurante = buscarPorId(&colecao, id);
			if (restaurante != NULL) {
				inserirFim(&lista, restaurante);
			}
		} else if (strcmp(comando, "I*") == 0 || strcmp(comando, "I") == 0) {
			int posicao;
			scanf("%d %d", &posicao, &id);
			Restaurante *restaurante = buscarPorId(&colecao, id);
			if (restaurante != NULL) {
				inserir(&lista, restaurante, posicao);
			}
		} else if (strcmp(comando, "RI") == 0 || strcmp(comando, "R") == 0) {
			Restaurante *removido = removerInicio(&lista);
			if (removido != NULL) {
				printf("(R)%s\r\n", removido->nome);
			}
		} else if (strcmp(comando, "RF") == 0) {
			Restaurante *removido = removerFim(&lista);
			if (removido != NULL) {
				printf("(R)%s\r\n", removido->nome);
			}
		} else if (strcmp(comando, "R*") == 0) {
			int posicao;
			scanf("%d", &posicao);
			Restaurante *removido = remover(&lista, posicao);
			if (removido != NULL) {
				printf("(R)%s\r\n", removido->nome);
			}
		}
	}

	mostrar(&lista);

	for (int i = 0; i < colecao.tamanho; i++) {
		liberarRestaurante(&colecao.restaurantes[i]);
	}
	free(colecao.restaurantes);

	No *atual = lista.primeiro;
	while (atual != NULL) {
		No *prox = atual->prox;
		free(atual);
		atual = prox;
	}

	return 0;
}
