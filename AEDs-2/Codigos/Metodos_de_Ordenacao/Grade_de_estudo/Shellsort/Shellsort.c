#include <stdio.h>

 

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

void insercaoPorCor(int array[], int n, int cor, int h){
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

void shellsort(int array[], int n){
    int h = 1;
    do {
        h = (h*3) + 1;
    } while (h < n);
    do {
        h/=3;
        for (int cor=0; cor<h; cor++){
            insercaoPorCor(array, n, cor, h);
        }
    } while (h!=1);
}

int main (){
    int array[] = {12, 4, 8, 2, 14, 17, 6, 18, 10, 16, 15, 5, 13, 9, 1, 11, 7, 3};
    int n = sizeof(array) / sizeof(array[0]);
    printf ("antes: [");
    for (int i=0; i<n; i++){
        printf("%d ", array[i]);
    }
    printf("]\n");

    shellsort(array, n); // ordenacao

    printf ("apos:  [");
    for (int i=0; i<n; i++){
        printf("%d ", array[i]);
    }
    printf("]\n");
}