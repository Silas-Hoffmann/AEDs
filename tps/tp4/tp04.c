#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdlib.h>

char filepath[22] = "tps/tp4/tmp/games.csv";
typedef struct {
    int id;
    char name[500];
    char date [100];
    int owners;
    float price;
    char languages[500];
    char metacritic[10];
    char userScore[10];
    int achievements;
    char publishers[500];
    char developers[500];
    char categories[1000];
    char genres[1000];
    char tags[2000];
}games;

void formateDate(int index, games *game){
    int len = strlen(game[index].date);

    // formatacao do dia
    char dia[2]="00";
    char mes[2]="00";
    char ano[4]="0000";
    char novaData[15] = "00/00/0000";
    int i=4;
    while (game[index].date[i]!=','){
        dia[i-4] = game[index].date[i];
        i++;
    }

    // formatacao do mes
    if (game[index].date[0]=='J' || game[index].date[0]=='j'){
        if (game[index].date[1]=='a'){
            mes[0] = '0'; mes[1] = '1';
        } else if (game[index].date[2]=='n'){
             mes[0] = '0'; mes[1] = '6'; 
        } else if (game[index].date[2]=='l'){ 
            mes[0] = '0'; mes[1] = '7';
        } 
    }else if (game[index].date[0]=='F' || game[index].date[0]=='f'){ 
        mes[0] = '0'; mes[1] = '2'; 
    }else if (game[index].date[0]=='M' || game[index].date[0]=='m'){ 
        if (game[index].date[2]=='r'){ 
            mes[0] = '0'; mes[1] = '3'; 
        }else if (game[index].date[2]=='y'){ 
            mes[0] = '0'; mes[1] = '5'; } 
    }else if (game[index].date[0]=='A' || game[index].date[0]=='a'){ 
        if (game[index].date[1]=='p'){
            mes[0] = '0'; mes[1] = '4'; 
        }else if (game[index].date[1]=='u'){ 
            mes[0] = '0'; mes[1] = '8'; 
        } 
    }else if (game[index].date[0]=='S' || game[index].date[0]=='s'){ 
        mes[0] = '0'; mes[1] = '9'; 
    } 
    else if (game[index].date[0]=='O' || game[index].date[0]=='o'){ 
        mes[0] = '1'; mes[1] = '0';
    }
    else if (game[index].date[0]=='N' || game[index].date[0]=='n'){ 
        mes[0] = '1'; mes[1] = '1'; 
    }
    else if (game[index].date[0]=='D' || game[index].date[0]=='d'){ 
        mes[0] = '1'; mes[1] = '2'; 
    }

    // formatacao do ano
    i=0;
    for (i=0;i<4;i++){
        ano[3-i] = game[index].date[len-i-1];
    }

    // formatacao e atribuicao da data
    i=0;
    int j=0;
    for (i=0;i<2;i++,j++){
        novaData[i] = dia[j];
    }
    novaData[2] = '/';
    for (i=3,j=0;i<5;i++,j++){
        novaData[i] = mes[j];
    }
    novaData[5] = '/';
    for (i=6,j=0;i<10;i++,j++){
        novaData[i] = ano[j];
    }
    novaData[10] = '\0';
    strcpy(game[index].date, novaData);
}

void criarCsv(){

}

void Quicksort(int esquerda, int direita){

}

void pesquisaBinaria(int valor, int index){

}

int main(){
    games jogos[1];

    if(fgets(jogos[0].date, sizeof(jogos[0].date), stdin)=="NULL"){
        return -1;
    }

    for (int i=0; i < sizeof(jogos[0].date); i++){
        if (jogos[0].date[i] == '\n'){
            jogos[0].date[i] = '\0';
        }
    }

    printf ("antes: %s\n", jogos[0].date);
    formateDate(0,jogos);
    printf ("depois: %s", jogos[0].date);


    return 0;
}
