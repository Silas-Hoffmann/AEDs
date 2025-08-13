// Lista precisa estar ordenada

#include <stdio.h>
#include <stdbool.h>

int main (){
    int array [10] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    int valor = 5; // Valor a ser pesquisado
    bool resp = false;
    int esquerda = 0, direita = 9, meio;
    while (esquerda <= direita) {
        meio = (esquerda + direita) / 2;
        if (array[meio] == valor) { // Operacao relevante
            resp = true;
            break;
        } else if (array[meio] < valor) {
            esquerda = meio + 1;
        } else {
            direita = meio - 1;
        }
    }
    if (resp) {
        printf("Valor %d encontrado no array.\n", valor);
    } else {
        printf("Valor %d nao encontrado no array.\n", valor);
    }
    return 0;
}