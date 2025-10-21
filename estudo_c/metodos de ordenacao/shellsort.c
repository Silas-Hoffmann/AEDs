#include <stdio.h>

int array[18] = {12, 4, 8, 2, 14, 17, 6, 18, 10, 16, 15, 5, 13, 9, 1, 11, 7, 3};
int n = 18;

/*
void insercao(){
    for (int i=1; i<n; i+=1){
        int tmp = array[i];
        int j = i-1;
        while ((j>=0) && (array[j]>tmp)) {
            array[j-1] = array[j];
            j-=1;
        }
        array[j+1]=tmp;
    }
}
*/

void insercaoPorCor(int cor, int h){
    for (int i = (h + cor); i<n; i+=h){
        int tmp = array[i];
        int j = i-h;
        while ((j>=0) && (array[j]>tmp)) {
            array[j + h] = array[j];
            j-=h;
        }
        array[j+h]=tmp;
    }
}

void shellsort(){
    int cont = 1;
    int h = 1;
    do {
        h = (h*3) + 1;
    } while (h < n);
    do {
        h/=3;
        for (int cor=0; cor<h; cor++){
            insercaoPorCor(cor,h);
            printf ("ord %d: [", cont);
            for (int k=0; k<n;k++){
                printf("%d ", array[k]);
            }
            printf("]\n");
            cont++;
        }
    } while (h!=1);
}

int main (){
    printf ("antes: [");
    for (int i=0; i<n; i++){
        printf("%d ", array[i]);
    }
    printf("]\n");

    shellsort(); // ordenacao

    printf ("apos:  [");
    for (int i=0; i<n; i++){
        printf("%d ", array[i]);
    }
    printf("]\n");
}