#include <stdio.h>
#include <stdlib.h>
#include <limits.h>  // para usar INT_MAX como sentinela

#define MAX 1000
int array[MAX];  // vetor global para simplificar

void intercalar(int esq, int meio, int dir) {
    int nEsq = (meio + 1) - esq;
    int nDir = dir - meio;

    // Alocação dinâmica dos subarrays
    int *arrayEsq = (int *)malloc((nEsq + 1) * sizeof(int));
    int *arrayDir = (int *)malloc((nDir + 1) * sizeof(int));

    int iEsq, iDir, i;

    // Copiar elementos para o subarray esquerdo
    for (iEsq = 0; iEsq < nEsq; iEsq++) {
        arrayEsq[iEsq] = array[esq + iEsq];
    }

    // Copiar elementos para o subarray direito
    for (iDir = 0; iDir < nDir; iDir++) {
        arrayDir[iDir] = array[(meio + 1) + iDir];
    }

    // Colocar sentinelas
    arrayEsq[nEsq] = INT_MAX;
    arrayDir[nDir] = INT_MAX;

    // Intercalação
    for (iEsq = iDir = 0, i = esq; i <= dir; i++) {
        if (arrayEsq[iEsq] <= arrayDir[iDir]) {
            array[i] = arrayEsq[iEsq++];
        } else {
            array[i] = arrayDir[iDir++];
        }
    }

    // Liberar memória
    free(arrayEsq);
    free(arrayDir);
}

void mergesort(int esq, int dir) {
    if (esq < dir) {
        int meio = (esq + dir) / 2;
        mergesort(esq, meio);
        mergesort(meio + 1, dir);
        intercalar(esq, meio, dir);
    }
}

int main() {
    int n, i;
    printf("Digite o tamanho do vetor: ");
    scanf("%d", &n);

    printf("Digite os elementos:\n");
    for (i = 0; i < n; i++) {
        scanf("%d", &array[i]);
    }

    mergesort(0, n - 1);

    printf("Vetor ordenado:\n");
    for (i = 0; i < n; i++) {
        printf("%d ", array[i]);
    }
    printf("\n");

    return 0;
}
