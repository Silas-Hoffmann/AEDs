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
} FilaRestaurantes;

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

char *trim(char *s) {
	while (*s == ' ' || *s == '\t') {
		s++;
	}
	char *fim = s + strlen(s);
	while (fim > s && (fim[-1] == ' ' || fim[-1] == '\t' || fim[-1] == '\r' || fim[-1] == '\n')) {
		fim--;
		*fim = '\0';
	}
	return s;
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
	int indice = 0;
	char *inicio = copia;

	for (int i = 0;; i++) {
		if (copia[i] == ';' || copia[i] == '\0') {
			char backup = copia[i];
			copia[i] = '\0';
			tipos[indice++] = dupString(inicio);
			if (backup == '\0') {
				break;
			}
			inicio = &copia[i + 1];
		}
	}

	free(copia);
	*qtdTipos = quantidade;
	return tipos;
}

void liberarRestaurante(Restaurante *r) {
	if (r->nome != NULL) {
		free(r->nome);
	}
	if (r->cidade != NULL) {
		free(r->cidade);
	}
	if (r->faixaPreco != NULL) {
		free(r->faixaPreco);
	}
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
	r.nome = dupString(trim(token));
	token = strtok(NULL, ",");
	r.cidade = dupString(trim(token));
	token = strtok(NULL, ",");
	r.capacidade = atoi(token);
	token = strtok(NULL, ",");
	r.avaliacao = atof(token);
	token = strtok(NULL, ",");
	r.tiposCozinha = parseTiposCozinha(trim(token), &r.qtdTiposCozinha);
	token = strtok(NULL, ",");
	r.faixaPreco = dupString(trim(token));
	token = strtok(NULL, ",");

	char abertura[6];
	char fechamento[6];
	sscanf(token, "%5[^-]-%5s", abertura, fechamento);
	abertura[5] = '\0';
	fechamento[5] = '\0';
	r.horarioAbertura = parseHora(abertura);
	r.horarioFechamento = parseHora(fechamento);
	token = strtok(NULL, ",");
	r.dataAbertura = parseData(trim(token));
	token = strtok(NULL, ",");
	r.aberto = (strcmp(trim(token), "true") == 0);

	free(copia);
	return r;
}

void lerCsv(ColecaoRestaurantes *colecao, char *path) {
	FILE *arquivo = fopen(path, "r");
	if (arquivo == NULL) {
		colecao->restaurantes = NULL;
		colecao->tamanho = 0;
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
		"../../CSV/restaurantes.csv",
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

void iniciarFila(FilaRestaurantes *fila) {
	fila->primeiro = NULL;
	fila->ultimo = NULL;
	fila->tamanho = 0;
}

void enfileirar(FilaRestaurantes *fila, Restaurante *restaurante) {
	No *novo = (No *) malloc(sizeof(No));
	novo->restaurante = restaurante;
	novo->prox = NULL;

	if (fila->ultimo == NULL) {
		fila->primeiro = novo;
		fila->ultimo = novo;
	} else {
		fila->ultimo->prox = novo;
		fila->ultimo = novo;
	}

	fila->tamanho++;
}

Restaurante *desenfileirar(FilaRestaurantes *fila) {
	if (fila->primeiro == NULL) {
		return NULL;
	}

	No *removido = fila->primeiro;
	Restaurante *restaurante = removido->restaurante;
	fila->primeiro = removido->prox;
	if (fila->primeiro == NULL) {
		fila->ultimo = NULL;
	}
	free(removido);
	fila->tamanho--;
	return restaurante;
}

void mostrarFila(FilaRestaurantes *fila) {
	for (No *atual = fila->primeiro; atual != NULL; atual = atual->prox) {
		formatarRestaurante(atual->restaurante);
	}
}

void liberarFila(FilaRestaurantes *fila) {
	No *atual = fila->primeiro;
	while (atual != NULL) {
		No *prox = atual->prox;
		free(atual);
		atual = prox;
	}
	free(fila);
}

int main() {
	ColecaoRestaurantes colecao = lerCsvAutomatico();
	FilaRestaurantes *fila = (FilaRestaurantes *) malloc(sizeof(FilaRestaurantes));
	iniciarFila(fila);

	int id;
	while (scanf("%d", &id) == 1 && id != -1) {
		Restaurante *restaurante = buscarPorId(&colecao, id);
		if (restaurante != NULL) {
			enfileirar(fila, restaurante);
		}
	}

	int n;
	scanf("%d", &n);

	char comando[16];
	for (int i = 0; i < n; i++) {
		scanf(" %15s", comando);
		if (strcmp(comando, "I") == 0) {
			scanf("%d", &id);
			Restaurante *restaurante = buscarPorId(&colecao, id);
			if (restaurante != NULL) {
				enfileirar(fila, restaurante);
			}
		} else if (strcmp(comando, "R") == 0) {
			Restaurante *removido = desenfileirar(fila);
			if (removido != NULL) {
				printf("(R)%s\r\n", removido->nome);
			}
		}
	}

	mostrarFila(fila);

	free(fila);
	for (int i = 0; i < colecao.tamanho; i++) {
		liberarRestaurante(&colecao.restaurantes[i]);
	}
	free(colecao.restaurantes);

	return 0;
}