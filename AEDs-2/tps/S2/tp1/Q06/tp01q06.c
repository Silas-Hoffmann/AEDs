#include <stdio.h>
#include <stdbool.h>

void ordenacao (char* texto){
    for (int i=0; texto[i+1]!='\0'; i++){
        char menor=i;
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

bool comparar (char* texto1, char* texto2){
    for (int i=0; texto1[i]!='\0' && texto2[i]!='\0'; i++){
        if (texto1[i]!=texto2[i]){
            return false;
        }
    }
    return true;
}

int main (){
    char texto1[500];
    char texto2[500];
    while (fgets(texto1, sizeof(texto1), stdin) && fgets(texto2, sizeof(texto2), stdin)){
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