#include <stdio.h>

void parouImpar(int n){
    if (n & 1){
        printf("Impar\n");
    } else {
        printf("Par\n");
    }
}

int main (){
    int n;
    for (int i = 0; i < 5; i++){
        printf("Digite um numero: ");
        scanf("%d", &n);
        parouImpar(n);
    }
    return 0;
}