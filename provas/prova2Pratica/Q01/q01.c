#include <stdio.h>
#include <string.h>

void beijuInicial(char*linha, int tamanho){
    char beiju[5]={'B','e','i','j','u'};
    char aux;
    for(int j=4;j>=0;j--){
        for (int i=0;i<tamanho-1;i++){
            aux=linha[i];
            linha[i] = beiju[j];
            beiju[j]=aux;
        }
        tamanho++;
    }
}

int beiju (int i, char*linha){
    char aux;
    while (linha[i+5]!='\n'){
        linha[i]=linha[i+5];
        i++;
    }
    linha[i]='\n';
    linha[i+1]='\0';
    return i;
}

int main (){
    char linha [100000];
    while (fgets(linha, sizeof(linha), stdin)!=NULL){ // leitura 
        // encontrar o Beiju
        for (int i=0;i!=sizeof(linha);i++){
            if (linha[i]=='B' && linha[i+1]=='e' && linha[i+2]=='i' && linha[i+3]=='j' && linha[i+4]=='u'){
                beiju(i, linha); // retirar o Beiju
                
                beijuInicial(linha, sizeof(linha));
                break;
            }
            if (linha[i]=='\n'){
                break;
            }
        }
        
        for (int i=0;i!=sizeof(linha);i++){ // exibicao formatada
            if (linha[i]!='['&&linha[i]!=']'){
                printf ("%c",linha[i]);
            }
            if (linha[i]=='\n'||linha[i]=='\0'){
                break;
            }
        }
    }
}

// This_is_a_[Beiju]_text