#include <stdio.h>
#include <stdbool.h>

int main (){
    int a, b;
    scanf("%d",&a);
    scanf("%d",&b);
    int arrA[a];
    int arrB[b];

    for (int i=0;i<a;i++){
        scanf("%d",&arrA[i]);
    }
    for (int i=0;i<b;i++){
        scanf("%d",&arrB[i]);
    }

    bool subsequencia = false;

    for (int i=0;i<b;i++){
        for (int j=0;j<a;j++){
            if (arrA[j]==arrB[i]){
                subsequencia = true;
                break;
            }
        }
        if (subsequencia == false){
            printf("N\n");
            break;
        }
    }
    if (subsequencia == true){
        printf("S\n");
    }

    return 0;
}