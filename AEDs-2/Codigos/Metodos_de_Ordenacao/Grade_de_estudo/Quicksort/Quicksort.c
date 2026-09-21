#include <stdio.h>

void swap(int arranjo[], int i, int j){
    int aux = arranjo[i];
    arranjo[i] = arranjo[j];
    arranjo[j] = aux;
}

void quicksort(int arranjo[], int esquerda, int direita){
    int i = esquerda, j = direita;
    int pivo = arranjo[(esquerda + direita) / 2];
    while (i<=j){
        while (arranjo[i]< pivo){
            i++;
        }
        while (arranjo[j]> pivo){
            j--;
        }
        if (i<=j){
            swap(arranjo, i,j);
            i++;
            j--;
        }
    }
    if (esquerda < j){
        quicksort(arranjo, esquerda, j);
    }
    if (i < direita){
        quicksort(arranjo, i, direita);
    }
}

int main (){
    int arranjo[] = {37, 4, 22, 48, 9, 31, 15, 2, 44, 28};
    int tamanho = sizeof(arranjo) / sizeof(arranjo[0]);
    printf ("antes: ");
    for (int i=0; i<tamanho; i++){
        printf("%d ", arranjo[i]);
    }
    quicksort(arranjo, 0, tamanho - 1);
    printf ("\ndepois: ");
    for (int i=0; i<tamanho; i++){
        printf("%d ", arranjo[i]);
    }
    return 0;
}