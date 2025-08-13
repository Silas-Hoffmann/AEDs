// Tambem conhecido como pesquisa sequencial
// Lista nao precisa estar ordenada

#include <stdio.h>
#include <stdbool.h>

int main (){
    int array [10] = {1, 3, 8, 4, 6, 5, 10, 7, 9, 2};
    int valor = 5; // Valor a ser pesquisado
    bool resp = false;
    for (int i=0; i<10; i++){
        if (array[i] == valor){ // Operacao relevante
            resp = true;
            break;
        }
    }
    if (resp){
        printf("Valor encontrado!\n");
    } else {
        printf("Valor nao encontrado!\n");
    }
    return 0;
}