#include <stdio.h>

void swap (int *a, int *b) {
    int temp;
    temp = *a;
    *a = *b;
    *b = temp;
}

void bubbleSort(int vetor[], int tamanho) {
    int i, j;
    for (i = 0; i < tamanho - 1; i++) {
        int trocou = 0;
        for (j = 0; j < tamanho - i - 1; j++) {
            if (vetor[j] > vetor[j + 1]) {
                swap(&vetor[j], &vetor[j + 1]);
                trocou = 1;
            }
        }
        if (!trocou){
            break;
        }
    }
}

int main() {
    int vetor[] = {5, 3, 4, 1, 2};
    int tamanho = sizeof(vetor) / sizeof(vetor[0]);

    printf("Vetor antes: ");
    for (int i = 0; i < tamanho; i++){
        printf("%d ", vetor[i]);
    }

    bubbleSort(vetor, tamanho);

    printf("\nVetor depois: ");
    for (int i = 0; i < tamanho; i++){
        printf("%d ", vetor[i]);
    }

    return 0;
}
