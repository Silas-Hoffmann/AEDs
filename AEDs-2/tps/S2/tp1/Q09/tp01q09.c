#include <stdio.h>

void cifraCesar(char* linha){
    if (*linha=='\0'){
        return;
    }
    *linha = *linha+3;
    cifraCesar(linha+1);
}

int main (){
    char linha [500];
    while (fgets(linha, sizeof(linha), stdin)){
        if (linha[0]=='F' && linha[1]=='I' && linha[2]=='M'){
            break;
        }
        cifraCesar(linha);
        printf ("%s\n",linha);
    }
}