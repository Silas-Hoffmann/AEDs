#include <stdio.h>
#include <string.h>

int contador(char texto[100], int quantidade) {
    for (int i=0;i<strlen(texto);i++){
        if (texto[i] >= 'A' && texto[i] <= 'Z') {
            quantidade++;
        }
    }
    return quantidade;
}

int main (){
    int quantidade=0;
    char texto[100];
    fgets(texto, sizeof(texto), stdin);
    texto[strcspn(texto, "\n")] = '\0';
    while (strcmp(texto, "FIM") != 0){
        quantidade = contador(texto, quantidade);
        fgets(texto, sizeof(texto), stdin);
        texto[strcspn(texto, "\n")] = '\0';
    }
    printf("%d", quantidade);
}