#include <stdio.h>
#include <stdbool.h>

void ordenacao (char* texto){
    for (int i=0; texto[i+1]!='\0'; i++){
        int menor=i;
        for (int j=i+1; texto[j]!='\0'; j++){
            if (texto[j]<texto[menor]){
                menor = j;
            }
        }
        if (menor!=i){
            char tmp = texto[i];
            texto[i] = texto[menor];
            texto[menor] = tmp;
        }
    }
}

void removeQuebraLinha(char* texto) {
    for (int i = 0; texto[i] != '\0'; i++) {
        if (texto[i] == '\n') {
            texto[i] = '\0';
            return;
        }
    }
}

bool comparar (char* texto1, char* texto2){
    int i = 0;
    for (; texto1[i]!='\0' && texto2[i]!='\0'; i++){
        if (texto1[i]!=texto2[i]){
            return false;
        }
    }
    return texto1[i] == '\0' && texto2[i] == '\0';
}

void maiParaMin(char* texto) {
    for (int i = 0; texto[i] != '\0'; i++) {
        if (texto[i] >= 'A' && texto[i] <= 'Z') {
            texto[i] = texto[i] + ('a' - 'A');
        }
    }
}

int main (){
    char linha[1005];
    char texto1[500];
    char texto2[500];

    while (fgets(linha, sizeof(linha), stdin)) {
        removeQuebraLinha(linha);
        if (linha[0] == 'F' && linha[1] == 'I' && linha[2] == 'M' && linha[3] == '\0') {
            break;
        }
        if (sscanf(linha, "%s %s", texto1, texto2) != 2) {
            continue;
        }

        maiParaMin(texto1);
        maiParaMin(texto2);

        ordenacao(texto1);
        ordenacao(texto2);
        if (comparar(texto1, texto2)){
            printf("SIM\n");
        } else {
            printf("NAO\n");
        }
    }
    return 0;
}