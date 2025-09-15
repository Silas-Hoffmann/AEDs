#include <stdio.h>
#include <string.h>
#include <stdbool.h>

bool isVogal(char* texto, int tamanho, int i){
    if (i==tamanho){
        return true;
    }
    if (texto[i]!='a' && texto[i]!='e' && texto[i]!='i' && texto[i]!='o' && texto[i]!='u' && texto[i]!='A' && texto[i]!='E' && texto[i]!='I' && texto[i]!='O' && texto[i]!='U'){
        return false;
    }
    return isVogal(texto, tamanho, i+1);
}

bool isConsoante(char* texto, int tamanho, int i){
    if (i==tamanho){
        return true;
    }
    if (texto[i] < 65 || (texto[i] > 90 && texto[i] < 97) || texto[i] > 122){
        return false;
    }else if (texto[i]=='a' || texto[i]=='e' || texto[i]=='i' || texto[i]=='o' || texto[i]=='u' || texto[i]=='A' || texto[i]=='E' || texto[i]=='I' || texto[i]=='O' || texto[i]=='U'){
        return false;
    }
    return isConsoante(texto, tamanho, i+1);
}

bool isInt(char* texto, int tamanho, int i){
    if (i==tamanho){
        return true;
    }
    if (texto[i] < 48 || texto[i] > 57){
        return false;
    }
    return isInt(texto, tamanho, i+1);
}

bool isReal(char* texto, int tamanho, int i, int dotCount, int numberCount){
    if (i==tamanho){
        if (dotCount == 1 && numberCount >= 1){
            return true;
        }
        return false;
    }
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
    return isReal(texto, tamanho, i+1, dotCount, numberCount);
}

int main (){
    char texto[550];
    while (fgets(texto, 450, stdin) != NULL) {
        int tamanho = strlen(texto);
        if (tamanho > 0 && texto[tamanho - 1] == '\n') {
            texto[tamanho - 1] = '\0';
            tamanho--;
        }
        if (strcmp(texto, "FIM") == 0){
            break;
        }
        if (isVogal(texto, tamanho, 0)==true){
            printf("SIM ");
        } else {
            printf("NAO ");
        }
        if (isConsoante(texto, tamanho, 0)==true){
            printf("SIM ");
        } else {
            printf("NAO ");
        }
        if (isInt(texto, tamanho, 0)==true){
            printf("SIM ");
        } else {
            printf("NAO ");
        }
        if (isReal(texto, tamanho, 0, 0, 0)==true){
            printf("SIM\n");
        } else {
            printf("NAO\n");
        }
    }
    return 0;
}