#include <stdio.h>

void insertionSort(int arranjo[], int tam){
    for (int i=1; i<tam; i++){
        int tmp = arranjo[i];
        int j = i-1;
        while ((j>=0) && (arranjo[j]>tmp)){ // quando o primeiro for falsa, não executa o segundo
            arranjo[j+1] = arranjo[j];
            j--;
        }
        arranjo[j+1] = tmp;
    }
}

int main (){
    int arranjo[] = {101, 115, 30, 63, 47, 20};

    printf ("antes: ");
    for (int i=0; i<6; i++){
        printf("%d ", arranjo[i]);
    }

    insertionSort(arranjo, 6);

    printf ("\ndepois: ");
    for (int i=0; i<6; i++){
        printf("%d ", arranjo[i]);
    }

    return 0;
}