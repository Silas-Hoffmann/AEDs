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


int compararRestaurantes(Restaurante *a, Restaurante *b, long *comparacoes) {
	(*comparacoes)++;
	if (a->dataAbertura.ano != b->dataAbertura.ano) {
		return a->dataAbertura.ano - b->dataAbertura.ano;
	}
	if (a->dataAbertura.mes != b->dataAbertura.mes) {
		return a->dataAbertura.mes - b->dataAbertura.mes;
	}
	if (a->dataAbertura.dia != b->dataAbertura.dia) {
		return a->dataAbertura.dia - b->dataAbertura.dia;
	}
	return strcmp(a->nome, b->nome);
}

void ordenarHeapsortParcialPorDataAbertura(Restaurante **vet, int n, int k, long *comparacoes, long *movimentacoes) {
	int limite = k < n ? k : n;

	if (limite <= 1) {
		return;
	}

	Restaurante **heap = (Restaurante **) malloc(sizeof(Restaurante *) * n);
	Restaurante **resultado = (Restaurante **) malloc(sizeof(Restaurante *) * n);
	if (heap == NULL || resultado == NULL) {
		free(heap);
		free(resultado);
		return;
	}

	for (int i = 0; i < n; i++) {
		heap[i] = vet[i];
	}

	for (int i = 1; i < n; i++) {
		int atual = i;
		while (atual > 0) {
			int pai = (atual - 1) / 2;
			if (compararRestaurantes(heap[atual], heap[pai], comparacoes) < 0) {
				Restaurante *tmp = heap[atual];
				heap[atual] = heap[pai];
				heap[pai] = tmp;
				(*movimentacoes) += 3;
				atual = pai;
			} else {
				break;
			}
		}
	}

	int tamanhoHeap = n;
	for (int i = 0; i < limite; i++) {
		resultado[i] = heap[0];
		Restaurante *tmp = heap[0];
		heap[0] = heap[tamanhoHeap - 1];
		heap[tamanhoHeap - 1] = tmp;
		(*movimentacoes) += 3;
		tamanhoHeap--;

		int atual = 0;
		while (2 * atual + 1 < tamanhoHeap) {
			int esquerda = 2 * atual + 1;
			int direita = 2 * atual + 2;
			int menor = esquerda;

			if (direita < tamanhoHeap && compararRestaurantes(heap[direita], heap[esquerda], comparacoes) < 0) {
				menor = direita;
			}

			if (compararRestaurantes(heap[menor], heap[atual], comparacoes) < 0) {
				Restaurante *troca = heap[atual];
				heap[atual] = heap[menor];
				heap[menor] = troca;
				(*movimentacoes) += 3;
				atual = menor;
			} else {
				break;
			}
		}
	}

	for (int i = 0; i < tamanhoHeap; i++) {
		resultado[limite + i] = heap[i];
	}

	for (int i = 0; i < n; i++) {
		vet[i] = resultado[i];
	}

	free(heap);
	free(resultado);
}

void escreverLog(char *nomeArquivo, long comparacoes, long movimentacoes, double tempoSegundos) {
	FILE *arq = fopen(nomeArquivo, "w");
	if (arq != NULL) {
		fprintf(arq, "843283\t%.6f\t%ld\t%ld\n", tempoSegundos, comparacoes, movimentacoes);
		fclose(arq);
	}
}

int main() {
	ColecaoRestaurantes colecao = lerCsvAutomatico();
	int id;
	int capacidadeSelecionados = 16;
	int qtdSelecionados = 0;
	Restaurante **selecionados = (Restaurante **) malloc(sizeof(Restaurante *) * capacidadeSelecionados);
	long comparacoes = 0;
	long movimentacoes = 0;
	clock_t inicio = clock();

	while (scanf("%d", &id) == 1 && id != -1) {
		Restaurante *r = buscarPorId(&colecao, id);
		if (r != NULL) {
			if (qtdSelecionados == capacidadeSelecionados) {
				capacidadeSelecionados *= 2;
				selecionados = (Restaurante **) realloc(selecionados, sizeof(Restaurante *) * capacidadeSelecionados);
			}
			selecionados[qtdSelecionados++] = r;
		}
	}

	ordenarHeapsortParcialPorDataAbertura(selecionados, qtdSelecionados, 10, &comparacoes, &movimentacoes);

	for (int i = 0; i < qtdSelecionados; i++) {
		formatarRestaurante(selecionados[i]);
	}

	clock_t fim = clock();
	double tempoSegundos = (double) (fim - inicio) / CLOCKS_PER_SEC;
	escreverLog("843283_heapsort_parcial.txt", comparacoes, movimentacoes, tempoSegundos);

	free(selecionados);

	for (int i = 0; i < colecao.tamanho; i++) {
		liberarRestaurante(&colecao.restaurantes[i]);
	}
	free(colecao.restaurantes);
	return 0;
}
