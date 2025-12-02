#include <stdio.h>

int main() {
    FILE *arq = fopen("pub.in", "r");
    if (arq == NULL) {
        printf("Erro ao abrir o arquivo.\n");
        return 1;
    }

    char linha[256];

    while (fgets(linha, sizeof(linha), arq) != NULL) {  // lê até EOF
        printf("%s", linha);
    }

    fclose(arq);
    return 0;
}