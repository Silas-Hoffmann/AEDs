#include <stdio.h>
#include <stdlib.h>

void radix_sort(int array[], int tamanho) {
	int *auxiliar = malloc(tamanho * sizeof(int));
	for (int deslocamento = 0; deslocamento < 32; deslocamento += 8) {
		int contagem[256] = {0};
		for (int i = 0; i < tamanho; i++) {
			unsigned int chave = ((unsigned int) array[i] ^ 0x80000000u) >> deslocamento;
			contagem[chave & 0xFFu]++;
		}
		for (int i = 1; i < 256; i++) contagem[i] += contagem[i - 1];
		for (int i = tamanho - 1; i >= 0; i--) {
			unsigned int chave = ((unsigned int) array[i] ^ 0x80000000u) >> deslocamento;
			auxiliar[--contagem[chave & 0xFFu]] = array[i];
		}
		for (int i = 0; i < tamanho; i++) array[i] = auxiliar[i];
	}
	free(auxiliar);
}

int main(void) {
	int tamanho;
	scanf("%d", &tamanho);
	int *array = malloc(tamanho * sizeof(int));
	for (int i = 0; i < tamanho; i++) scanf("%d", &array[i]);

	radix_sort(array, tamanho);
	for (int i = 0; i < tamanho; i++) printf("%d ", array[i]);
	printf("\n");
	free(array);
	return 0;
}
