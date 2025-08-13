// Lista nao precisa estar ordenada
// Algoritmo de ordenacao da lista

#include <stdio.h>
#include <string.h>

int main() {
    char palavra[100];
    fgets(palavra, sizeof(palavra), stdin);
    palavra[strcspn(palavra, "\n")] = '\0'; // remove o '\n'
    int n = strlen(palavra);
    int aux;
    char aux2;
    // Ordenação por seleção
    for (int i = 0; i < n - 1; i++) {
        aux = i;
        for (int j = i + 1; j < n; j++) {
            if (palavra[aux] >= palavra[j]) { // operação relevante
                aux = j;
            }
        }
        aux2 = palavra[i];
        palavra[i] = palavra[aux];
        palavra[aux] = aux2;
    }
    for (int i = 0; i < n; i++) {
        printf("%c", palavra[i]);
    }
    printf("\n");
    /*
    Exemplo considerando palavra = "efbcda"
     __________________________________________________
    | i=0 | j=1 2 3 4 5 | aux=0 2 5 | palavra = afbcde |
    | i=1 | j=2 3 4 5   | aux=1 2   | palavra = abfcde |
    | i=2 | j=3 4 5     | aux=2 3   | palavra = abcfde |
    | i=3 | j=4 5       | aux=3 4   | palavra = abcdfe |
    | i=4 | j=5         | aux=4     | palavra = abcdef |
    numero de execucoes de ordenacao = 5 + 4 + 3 + 2 + 1 = 15
    numero de execucoes = n*(n-1)/2 sendo n o tamanho da string
    */
    return 0;
}
