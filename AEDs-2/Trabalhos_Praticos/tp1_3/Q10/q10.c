#include <stdio.h>
#include <stdbool.h>


bool EhVogal(char c){
    return c=='a' || c=='A' || c=='e' || c=='E' || c=='i' || c=='I' || c=='o' || c=='O' || c=='u' || c=='U';
}

bool EhLetraAscii(char c){
    return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
}

int soVogal (char* linha){
    int flag = 0;
    if (*linha == '\0' || *linha == '\n'){
        return flag;
    }
    if (!EhVogal(*linha)){
        return 1;
    }
    return flag + soVogal(linha + 1);
}

int soConsoante (char* linha){
    int flag = 0;
    if (*linha == '\0' || *linha == '\n'){
        return flag;
    }
    if (!EhLetraAscii(*linha) || EhVogal(*linha)){
        return 1;
    }
    return flag + soConsoante(linha + 1);
}

int Inteiro (char* linha){
    int flag = 0;
    if (*linha == '\0' || *linha == '\n'){
        return flag;
    }
    if (*linha < '0' || *linha > '9'){
        return 1;
    }
    return flag + Inteiro(linha + 1);
}

int Real (char* linha, int descimal){
    if (*linha == '\0' || *linha == '\n'){
        return 0;
    }
    if (*linha >= '0' && *linha <= '9'){
        return Real(linha + 1, descimal);
    }
    if ((*linha == '.' || *linha == ',') && descimal == 0){
        return Real(linha + 1, 1);
    }
    return 1;
}

int main (){
    char linha[500];
    while (fgets(linha, sizeof(linha), stdin) != NULL){
        if (linha[0]=='F' && linha[1]=='I' && linha[2]=='M'){
            break;
        }
        int flag = soVogal(linha);
        if (flag == 0){
            printf("SIM ");
        } else {
            printf("NAO ");
        }

        flag = soConsoante(linha);
        if (flag == 0){
            printf("SIM ");
        } else {
            printf("NAO ");
        }

        flag = Inteiro(linha);
        if (flag == 0){
            printf("SIM ");
        } else {
            printf("NAO ");
        }
        
        flag = Real(linha, 0);
        if (flag == 0){
            printf("SIM\n");
        } else {
            printf("NAO\n");
        }
    }
    return 0;
}