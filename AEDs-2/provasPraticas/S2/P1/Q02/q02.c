#include <stdio.h>

int main (){
    char linha [50];
    while (fgets(linha, sizeof(linha), stdin)){
        for (int i=0; linha[i]!='\0'; i++){
            if (linha[i]=='&'){
                linha[i]='E';
            } else if (linha[i]=='#'){
                linha[i]='A';
            } else if (linha[i]=='*'){
                linha[i]='U';
            }
            printf("%c",linha[i]);
        }
    }
    return 0;
}