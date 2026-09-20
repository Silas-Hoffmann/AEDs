#include <stdio.h>
#include <stdlib.h>

void counting_sort(int array[], int tamanho) {
	if (tamanho < 2) return;

	int menor = array[0], maior = array[0];
	for (int i = 1; i < tamanho; i++) {
		if (array[i] < menor) menor = array[i];
		if (array[i] > maior) maior = array[i];
	}

	long long intervalo = (long long) maior - menor + 1;
	int *contagem = calloc((size_t) intervalo, sizeof(int));
	for (int i = 0; i < tamanho; i++) {
		contagem[(size_t)((long long) array[i] - menor)]++;
	}

	int posicao = 0;
	for (long long i = 0; i < intervalo; i++) {
		while (contagem[i]-- > 0) array[posicao++] = (int)i + menor;
	}
	free(contagem);
}

int main(void) {
	int tamanho;
	scanf("%d", &tamanho);
	int *array = malloc(tamanho * sizeof(int));
	for (int i = 0; i < tamanho; i++) scanf("%d", &array[i]);

	counting_sort(array, tamanho);
	for (int i = 0; i < tamanho; i++) printf("%d ", array[i]);
	printf("\n");
	free(array);
	return 0;
}
