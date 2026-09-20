#include <stdio.h>
#include <stdlib.h>

typedef struct {
	int *valores;
	int tamanho;
	int capacidade;
} Balde;

static void inserir_ordenado(Balde *balde, int valor) {
	if (balde->tamanho == balde->capacidade) {
		balde->capacidade = balde->capacidade == 0 ? 4 : balde->capacidade * 2;
		balde->valores = realloc(balde->valores, balde->capacidade * sizeof(int));
	}

	int posicao = balde->tamanho++;
	while (posicao > 0 && balde->valores[posicao - 1] > valor) {
		balde->valores[posicao] = balde->valores[posicao - 1];
		posicao--;
	}
	balde->valores[posicao] = valor;
}

void bucket_sort(int array[], int tamanho) {
	if (tamanho < 2) {
		return;
	}

	int menor = array[0], maior = array[0];
	for (int i = 1; i < tamanho; i++) {
		if (array[i] < menor) menor = array[i];
		if (array[i] > maior) maior = array[i];
	}

	long long intervalo = (long long) maior - menor + 1;
	Balde *baldes = calloc(tamanho, sizeof(Balde));
	for (int i = 0; i < tamanho; i++) {
		int indice = (int)(((long long) array[i] - menor) * tamanho / intervalo);
		inserir_ordenado(&baldes[indice], array[i]);
	}

	int posicao = 0;
	for (int i = 0; i < tamanho; i++) {
		for (int j = 0; j < baldes[i].tamanho; j++) {
			array[posicao++] = baldes[i].valores[j];
		}
		free(baldes[i].valores);
	}
	free(baldes);
}

int main(void) {
	int tamanho;
	scanf("%d", &tamanho);
	int *array = malloc(tamanho * sizeof(int));
	for (int i = 0; i < tamanho; i++) scanf("%d", &array[i]);

	bucket_sort(array, tamanho);
	for (int i = 0; i < tamanho; i++) printf("%d ", array[i]);
	printf("\n");
	free(array);
	return 0;
}
