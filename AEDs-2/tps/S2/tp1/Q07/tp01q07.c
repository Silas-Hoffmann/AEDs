#include <stdio.h>
#include <stdbool.h>

void removeQuebraLinha(char* texto) {
    for (int i = 0; texto[i] != '\0'; i++) {
        if (texto[i] == '\n') {
            texto[i] = '\0';
            return;
        }
    }
}

int subString(char* texto) {
    int tamanho = 0;
    while (texto[tamanho] != '\n' && texto[tamanho] != '\0') {
        tamanho++;
    }
    
    int maxLen = 0;
    int esq = 0;
    int ultimaPosicao[256];
    
    for (int i = 0; i < 256; i++) {
        ultimaPosicao[i] = -1;
    }
    
    for (int dir = 0; dir < tamanho; dir++) {
        unsigned char c = (unsigned char)texto[dir];
        
        if (ultimaPosicao[c] >= esq) {
            esq = ultimaPosicao[c] + 1;
        }
        
        ultimaPosicao[c] = dir;
        
        int comprimento = dir - esq + 1;
        if (comprimento > maxLen) {
            maxLen = comprimento;
        }
    }
    
    return maxLen;
}

int main() {
    char texto[500];
    while (fgets(texto, sizeof(texto), stdin)) {
        removeQuebraLinha(texto);
        if (texto[0] == 'F' && texto[1] == 'I' && texto[2] == 'M' && texto[3] == '\0') {
            break;
        }
        int resultado = subString(texto);
        printf("%d\n", resultado);
    }
    return 0;
}