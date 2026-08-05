#include <stdio.h>

int main (){
    
    int quantcartelas, quantnumeros, quantsorteios;
    scanf("%d", &quantcartelas);
    scanf("%d", &quantnumeros);
    scanf("%d", &quantsorteios);
    int cartelas[quantcartelas][quantnumeros+1], sorteado;
    for (int i=0; i<quantcartelas; i++){
        for (int j=0; j<quantnumeros; j++){
            scanf("%d", &cartelas[i][j]);
        }
        cartelas[i][quantnumeros] = 0;
    }
    int flag=0;
    for (int i=0;i<quantsorteios && flag==0; i++){
        scanf ("%d",&sorteado);
        for (int i=0; i<quantcartelas; i++){
            for (int j=0; j<quantnumeros; j++){
                if (cartelas[i][j] == sorteado){
                    cartelas[i][quantnumeros]+=1;
                }
            }
            if (cartelas[i][quantnumeros] >= quantnumeros){
                printf("%d\n", i+1);
                flag=1;
            }
        }
    }
    return 0;
}