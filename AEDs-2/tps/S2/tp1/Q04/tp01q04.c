#include <stdio.h>

void inverte (char *linha){
    int tamanho=0;
    char aux;
    for (tamanho; linha[tamanho]!='\n'; tamanho++);
    for (int i=0; i<tamanho/2; i++){
        aux=linha[i];
        linha[i] = linha[tamanho-1-i];
        linha[tamanho-1-i]=aux;
    }
}

int main (){
    char linha[500];
    while (fgets(linha, sizeof(linha), stdin)){
        inverte(linha);
        printf ("%s\n",linha);
    }
    return 0;
}