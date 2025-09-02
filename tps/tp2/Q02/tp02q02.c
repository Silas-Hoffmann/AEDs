#include <stdio.h>
#include <string.h>
#include <stdbool.h>

bool isVogal(char* texto, int tamanho){
    for(int i=0;i<=tamanho;i++){
        if (texto[i]!='a' && texto[i]!='e' && texto[i]!='i' && texto[i]!='o' && texto[i]!='u' && texto[i]!='A' && texto[i]!='E' && texto[i]!='I' && texto[i]!='O' && texto[i]!='U'){
            return false;
        }
    }
    return true;
}
bool isConsoante(char* texto, int tamanho){
    for(int i=0;i<=tamanho;i++){
        if (texto[i] < 65 || (texto[i] > 90 && texto[i] < 97) || texto[i] > 122){
            return false;
        }else if (texto[i]=='a' || texto[i]=='e' || texto[i]=='i' || texto[i]=='o' || texto[i]=='u' || texto[i]=='A' || texto[i]=='E' || texto[i]=='I' || texto[i]=='O' || texto[i]=='U'){
            return false;
        }
    }
    return true;
}
bool isInt(char* texto, int tamanho){
    for(int i=0;i<=tamanho;i++){
        if (texto[i] < 48 || texto[i] > 57){
            return false;
        }
    }
    return true;
}
bool isReal(char* texto, int tamanho){
    int dotCount = 0, numberCount = 0;
    for(int i=0;i<=tamanho;i++){
        if (texto[i] < 48 || texto[i] > 57){
            if (texto[i] == '.' || texto[i] == ','){
                dotCount++;
                if (dotCount > 1){
                    return false;
                }
            } else {
                return false;
            }
        } else {
            numberCount++;
        }
    }
    if (dotCount == 1 && numberCount >= 1){
        return true;
    }
    return false;
}

int main (){
    char texto[550];
    while (fgets(texto, 450, stdin) != NULL && strcmp(texto, "FIM\n") != 0){
        int tamanho = strlen(texto) - 1;
        if (tamanho > 0 && texto[tamanho] == '\n') {
            texto[tamanho] = '\0';
            tamanho--;
        }
        if (isVogal(texto, tamanho)==true){
            printf("SIM ");
        } else {
            printf("NAO ");
        }
        if (isConsoante(texto, tamanho)==true){
            printf("SIM ");
        } else {
            printf("NAO ");
        }
        if (isInt(texto, tamanho)==true){
            printf("SIM ");
        } else {
            printf("NAO ");
        }
        if (isReal(texto, tamanho)==true){
            printf("SIM\n");
        } else {
            printf("NAO\n");
        }
    }
    return 0;
}