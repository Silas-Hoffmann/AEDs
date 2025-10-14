#include <stdio.h>
#include <stdlib.h>
int const MAXTAM = 10;
int array[10];
int primeiro, ultimo;

void start(){
    primeiro = ultimo = 0;
}

void inserir (int x){
    if ((ultimo + 1) % MAXTAM == primeiro) {
        printf ("Fila cheia\n");
        exit (1);
    }
    array[ultimo] = x;
    ultimo = (ultimo + 1) % MAXTAM;
}

int remover(){
    if (primeiro == ultimo){
        printf ("Fila vazia\n");
        exit (1);
    }
    int resp = array[primeiro];
    primeiro = (primeiro + 1) % MAXTAM;
    return resp;
}

void mostrar (){
    int i = primeiro;
    printf("[");
    while (i!=ultimo){
        printf(array[i] + "");
        i = ((i+1) % MAXTAM);
    }
    printf ("]\n");
}

int main (){ // erro de loop infinito
    start();
    int opcao;
    while (1){
        printf ("-------------------------------\nescolha uma opcao:\n");
        printf("1 - inserir\n2 - remover\n3 - mostrar\n4 - sair\n");
        scanf("%d",&opcao);
        switch (opcao){
            case 1:
                int x;
                printf ("digite um valor: ");
                scanf("%d",&x);
                inserir(x);
                break;
            case 2: // esta retornando resp e precisa imprimir!!!
                remover();
                break;
            case 3:
                mostrar();
                break;
            case 4:
                return 0;
            default:
                printf ("opcao invalida\n");
                break;
        }
    }
}