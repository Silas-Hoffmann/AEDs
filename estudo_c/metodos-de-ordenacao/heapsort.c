#include <stdio.h>
#include <stdbool.h>

// --------------------------------------
// funcoes auxiliares (nomes descritivos)
void swap (int *a, int *b){
    int tmp = *a;
    *a = *b;
    *b = tmp;
}

bool hasFilhos(int i, int tam){
    return (2*i + 1 < tam);
} 

int getMaiorFilho(int arranjo[], int tam, int i){
    int esq = 2*i + 1;
    int dir = 2*i + 2;
    if (dir >= tam || arranjo[esq] > arranjo[dir])
        return esq;
    else
        return dir;
}
// --------------------------------------

// funcao que organiza o heap
void construir(int arranjo[], int i){
    while (i >= 1 && arranjo[i] > arranjo[(i-1)/2]){
        swap(&arranjo[i], &arranjo[(i-1)/2]);
        i = (i-1)/2;
    }
}

// ordena o heap
void reconstruir (int arranjo[], int tam){
    int i = 0;
    while (hasFilhos(i, tam)) {
        int filho = getMaiorFilho(arranjo, tam, i);
        if (arranjo[i] < arranjo[filho]) {
            swap(&arranjo[i], &arranjo[filho]);
            i = filho;
        } else break;
    }
}

// organiza o heap e depois ordena
void heapsort(int arranjo[], int n){
    // construção do heap
    for (int i = 1; i < n; i++){
        construir(arranjo, i);
    }

    // ordenação
    for (int tam = n; tam > 1; tam--){
        swap(&arranjo[0], &arranjo[tam - 1]);
        reconstruir(arranjo, tam - 1);
    }
}

// exibe os ancestrais de um numero
void ancestrais(int arranjo[], int n, int i){
    for (i; i>=1; i/=2){
        printf("%d ", arranjo[i-1]);
    }
}

int main (){
    int arranjo[] = {9, 8, 3, 7, 6, 1, 2, 5, 4, 0, 31};
    int n = 10;
    
    printf ("arranjo: ");
    for (int i=0; i<n; i++){
        printf("%d ", arranjo[i]);
    }
    while (1){
        printf("\n\noque deseja realizar?\n0-sair\n1-ordenar\n2-mostrar ancestrais de um no\n3-inserir um numero\n4-mostrar arranjo\n");
        int opcao;
        scanf("%d",&opcao);

        if (opcao == 1){
            heapsort(arranjo, n);
            printf ("ordenado: ");
            for (int i=0; i<n; i++){
                printf("%d ", arranjo[i]);
            }
            printf("\n");
            break;
        } else if (opcao == 2){
            int no, k=0;
            printf("digite o no: ");
            scanf("%d",&no);
            while (arranjo[k] != no){
                k++;
            }
            ancestrais(arranjo, n, k+1);
        }else if (opcao == 3){
            int no;
            printf("digite o no: ");
            scanf("%d",&no);

            if (n >= 11) {      // limite do array
                printf("erro: heap cheio!\n");
                continue;
            }

            arranjo[n] = no;    // insere no final
            construir(arranjo, n); // sobe o elemento (posição n)
            n++;
        } else if (opcao == 4){
            printf ("arranjo: ");
            for (int i=0; i<n; i++){
                printf("%d ", arranjo[i]);
            }
        }
        
        else if (opcao == 0){
            break;
        }
    }
    return 0;
}
