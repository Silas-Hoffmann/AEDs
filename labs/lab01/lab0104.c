#include <stdio.h>
#include <string.h>

int contador(char texto[100], int i) {
    if (texto[i] == '\0') {
        return 0;
    }
    if (texto[i] >= 'A' && texto[i] <= 'Z') {
        return 1 + contador(texto, i + 1);
    }
    return contador(texto, i + 1);
}

int main (){
    int quantidade=0;
    char texto[100];
    fgets(texto, sizeof(texto), stdin);
    texto[strcspn(texto, "\n")] = '\0';
    while (strcmp(texto, "FIM") != 0){
        quantidade += contador(texto, 0);
        fgets(texto, sizeof(texto), stdin);
        texto[strcspn(texto, "\n")] = '\0';
    }
    printf("%d", quantidade);
}