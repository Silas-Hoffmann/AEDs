// Selection Sort duplo
// esse metodo faz o mesmo numero de comparacoes, mas com menos repeticoes
// confira no final do codigo, um exemplo explicado

#include <stdio.h>

void selection_sort_duplo(int array[], int n){
    for (int i = 0; i < n / 2; i++) {
        int menor = i;
        int maior = i;
        for (int j = i + 1; j < n - i; j++) {
            if (array[menor] > array[j]) menor = j;
            if (array[maior] < array[j]) maior = j;
        }
        int auxiliar = array[i];
        array[i] = array[menor];
        array[menor] = auxiliar;
        if (maior == i) maior = menor;
        auxiliar = array[n - i - 1];
        array[n - i - 1] = array[maior];
        array[maior] = auxiliar;
    }
}

int main (){

    // leitura do tamanho e do array
    int n;
    printf ("Tamanho do array: ");
    scanf ("%d",&n);
    int array[n];
    for (int i=0;i<n;i++){
        scanf ("%d", &array[i]);
    }

    selection_sort_duplo(array, n);

    // exibicao
    for (int i=0;i<n;i++){
        printf("%d ", array[i]);
    }
    return 0;
}
/*
exemplo
8
0 6 2 5 3 8 9 1 -> 7 comparacoes com menor + 7 comparacoes com maior
0 6 2 5 3 8 1 9 -> 5 comparacoes com menor + 5 comparacoes com maior
0 1 2 5 3 6 8 9 -> 2 comparacoes com menor + 2 comparacoes com maior
0 1 2 3 5 6 8 9 -> resultado com 28 comparacoes ao todo

comparacao com execucao padrao:
8
0 6 2 5 3 8 9 1 -> 7 comparacoes com menor
0 6 2 5 3 8 9 1 -> 6 comparacoes com menor
0 1 2 5 3 8 9 6 -> 5 comparacoes com menor
0 1 2 5 3 8 9 6 -> 4 comparacoes com menor
0 1 2 3 5 8 9 6 -> 3 comparacoes com menor
0 1 2 3 5 8 9 6 -> 2 comparacoes com menor
0 1 2 3 5 6 9 8 -> 1 comparacoes com menor
0 1 2 3 5 6 8 9 -> resultado com 28 comparacoes ao todo
*/
