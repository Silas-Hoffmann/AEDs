#include <stdio.h>

int somadigitos (int numero, int soma){
    if (numero ==0){
        return soma;
    }
    return somadigitos(numero/10, numero%10 + soma);
}

int main (){
    int numero;
    while (scanf("%d", &numero) != 0){
        printf ("%d\n",somadigitos(numero, 0));
    }
    return 0;
}