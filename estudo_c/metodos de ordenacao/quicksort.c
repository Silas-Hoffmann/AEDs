#include <stdio.h>

int arranjo[] = {37, 4, 22, 48, 9, 31, 15, 2, 44, 28};

void swap(int i, int j){
    int aux = arranjo[i];
    arranjo[i] = arranjo[j];
    arranjo[j] = aux;
}

void quicksort(int esquerda, int direita){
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
            swap(i,j);
            i++;
            j--;
        }
    }
    if (esquerda < j){
        quicksort(esquerda, j);
    }
    if (i < direita){
        quicksort(i, direita);
    }
}

int main (){
    printf ("antes: ");
    for (int i=0; i<10; i++){
        printf("%d ", arranjo[i]);
    }
    quicksort(0,9);
    printf ("\ndepois: ");
    for (int i=0; i<10; i++){
        printf("%d ", arranjo[i]);
    }
    return 0;
}