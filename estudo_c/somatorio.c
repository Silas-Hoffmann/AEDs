#include <stdio.h>

int recursividade(int n){
    if (n == 0) {
        return 0;
    } 
    return n + recursividade(n - 1);
}

int gauss(){
    int n;
    printf("Digite o numero que deseja fazer o somatorio por Gauss: ");
    scanf("%d", &n);
    return n * (n + 1) / 2;
}

int padrao (){
    int n, somatorio = 0;
    printf ("Digite o numero que deseja fazer o somatorio padrao : ");
    scanf("%d", &n);
    for (int i=1; i <= n; i++){
        somatorio += i;
    }
    printf("O somatorio de 0 ate %d e: %d\n", n, somatorio);
}

int main (){
    padrao (); // calcular por padrao
    gauss (); // calcular por Gauss

    // calcular por recursividade
    int n;
    printf ("Digite o numero que deseja fazer o somatorio recursivo: ");
    scanf("%d", &n);
    recursividade(5);
}

