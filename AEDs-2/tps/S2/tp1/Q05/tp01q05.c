#include <stdio.h>

int somaDigitos (int numero){
    if (numero==0){
        return 0;
    }
    return numero % 10 + somaDigitos(numero/10);
}

int main (){
    int numero, soma=0;    
    while (scanf("%d",&numero) == 1){
        soma = somaDigitos(numero);
        printf ("%d\n",soma);
    }
    return 0;
}