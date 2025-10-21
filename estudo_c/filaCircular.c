#include <stdio.h>
#include <stdlib.h>
int const MAXTAM = 10;
int array[10];
int primeiro, ultimo;

void start(){
    primeiro = ultimo = 0;
}

void inserir (int x){
    if (((ultimo + 1) % MAXTAM) == primeiro) {
        printf ("Fila cheia\n");
        return;
    }
    array[ultimo] = x;
    ultimo = (ultimo + 1) % MAXTAM;
    printf ("inserido: '%d'\n",x);
}

void remover(){
    if (primeiro == ultimo){
        printf ("Fila vazia\n");
        return;
    }
    int resp = array[primeiro];
    primeiro = (primeiro + 1) % MAXTAM;
    printf ("removido: '%d'\n",resp);
}

void mostrar (){
    int i = primeiro;
    printf("[");
    while (i!=ultimo){
        printf("%d ", array[i]);
        i = ((i+1) % MAXTAM);
    }
    printf ("]\n");
}

int main (){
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
            case 2:
                remover();
                break;
            case 3:
                mostrar();
                break;
            case 4:
                return 0;
                break;
            default:
                printf ("opcao invalida\n");
                break;
        }
    }
}