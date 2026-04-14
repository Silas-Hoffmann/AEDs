#include <stdio.h>

void removeQuebraLinha(char* texto) {
    for (int i = 0; texto[i] != '\0'; i++) {
        if (texto[i] == '\n') {
            texto[i] = '\0';
            return;
        }
    }
}

void inverte (char *linha){
    int tamanho=0;
    char aux;
    for (tamanho; linha[tamanho]!='\0'; tamanho++);
    for (int i=0; i<tamanho/2; i++){
        aux=linha[i];
        linha[i] = linha[tamanho-1-i];
        linha[tamanho-1-i]=aux;
    }
}

int main (){
    char linha[500];
    while (fgets(linha, sizeof(linha), stdin)){
        removeQuebraLinha(linha);
        if (linha[0] == 'F' && linha[1] == 'I' && linha[2] == 'M' && linha[3] == '\0') {
            break;
        }
        inverte(linha);
        printf ("%s\n",linha);
    }
    return 0;
}