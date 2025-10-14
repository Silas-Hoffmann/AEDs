#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdlib.h>

typedef struct {
    int id;
    char name[500];
    char date [100];
    int owners;
    float price;
    char languages[500];
    int metacritic;
    int userScore;
    int achievements;
    char publishers[500];
    char developers[500];
    char categories[1000];
    char genres[1000];
    char tags[2000];
}games;

void exibirValor(int valor){
    if (valor == 0){
        printf("0.0 ## ");
    }
    else{
        printf("%d ## ", valor);
    }
}

void formatacoes(games *game){
    char novaString[2000];
    int j=0;

    // languages
    int len = strlen(game->languages);
    for (int i=0; i<len; i++,j++){
        if (game->languages[i]==',' && game->languages[i+1]!=' '){
            novaString[j] = ',';
            novaString[j+1] = ' ';
            j++;
        }if (game->languages[i]=='\''){
            j--;
        } else {
            novaString[j] = game->languages[i];
        }
    }
    novaString[j] = '\0';
    strcpy(game->languages, novaString);

    // categories
    len = strlen(game->categories);
    j=0;
    for (int i=0; i<len; i++,j++){
        if (game->categories[i]==',' && game->categories[i+1]!=' '){
            novaString[j] = ',';
            novaString[j+1] = ' ';
            j++;
        } else {
            novaString[j] = game->categories[i];
        }
    }
    novaString[j] = '\0';
    strcpy(game->categories, novaString);

    // genres
    len = strlen(game->genres);
    j=0;
    for (int i=0; i<len; i++,j++){
        if (game->genres[i]==',' && game->genres[i+1]!=' '){
            novaString[j] = ',';
            novaString[j+1] = ' ';
            j++;
        } else {
            novaString[j] = game->genres[i];
        }
    }
    novaString[j] = '\0';
    strcpy(game->genres, novaString);

    // tags
    len = strlen(game->tags);
    j=0;
    for (int i=0; i<len; i++,j++){
        if (game->tags[i]==',' && game->tags[i+1]!=' '){
            novaString[j] = ',';
            novaString[j+1] = ' ';
            j++;
        } else {
            novaString[j] = game->tags[i];
        }
    }
    novaString[j] = '\0';
    strcpy(game->tags, novaString);

    // publishers
    len = strlen(game->publishers);
    j=0;
    for (int i=0; i<len; i++,j++){
        if (game->publishers[i]==',' && game->publishers[i+1]!=' '){
            novaString[j] = ',';
            novaString[j+1] = ' ';
            j++;
        } else {
            novaString[j] = game->publishers[i];
        }
    }
    novaString[j] = '\0';
    strcpy(game->publishers, novaString);

    // developers
    len = strlen(game->developers);
    j=0;
    for (int i=0; i<len; i++,j++){
        if (game->developers[i]==',' && game->developers[i+1]!=' '){
            novaString[j] = ',';
            novaString[j+1] = ' ';
            j++;
        } else {
            novaString[j] = game->developers[i];
        }
    }
    novaString[j] = '\0';
    strcpy(game->developers, novaString);
}

void formateDate(games *game){
    int len = strlen(game->date);

    // formatacao do dia
    char dia[2]="00";
    char mes[2]="00";
    char ano[4]="0000";
    char novaData[15] = "00/00/0000";
    int i=4;
    while (game->date[i]!=','){
        dia[i-4] = game->date[i];
        i++;
    }

    // formatacao do mes
    if (game->date[0]=='J' || game->date[0]=='j'){
        if (game->date[1]=='a'){
            mes[0] = '0'; mes[1] = '1';
        } else if (game->date[2]=='n'){
             mes[0] = '0'; mes[1] = '6'; 
        } else if (game->date[2]=='l'){ 
            mes[0] = '0'; mes[1] = '7';
        } 
    }else if (game->date[0]=='F' || game->date[0]=='f'){ 
        mes[0] = '0'; mes[1] = '2'; 
    }else if (game->date[0]=='M' || game->date[0]=='m'){ 
        if (game->date[2]=='r'){ 
            mes[0] = '0'; mes[1] = '3'; 
        }else if (game->date[2]=='y'){ 
            mes[0] = '0'; mes[1] = '5'; } 
    }else if (game->date[0]=='A' || game->date[0]=='a'){ 
        if (game->date[1]=='p'){
            mes[0] = '0'; mes[1] = '4'; 
        }else if (game->date[1]=='u'){ 
            mes[0] = '0'; mes[1] = '8'; 
        } 
    }else if (game->date[0]=='S' || game->date[0]=='s'){ 
        mes[0] = '0'; mes[1] = '9'; 
    } 
    else if (game->date[0]=='O' || game->date[0]=='o'){ 
        mes[0] = '1'; mes[1] = '0';
    }
    else if (game->date[0]=='N' || game->date[0]=='n'){ 
        mes[0] = '1'; mes[1] = '1'; 
    }
    else if (game->date[0]=='D' || game->date[0]=='d'){ 
        mes[0] = '1'; mes[1] = '2'; 
    }

    // formatacao do ano
    i=0;
    for (i=0;i<4;i++){
        ano[3-i] = game->date[len-i-1];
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
    strcpy(game->date, novaData);
}

void lerCsv(games *game, int idBuscado){
    // necessario adicionar "/" no comeco do caminho para executar no linux. Exemplo: "/tmp/games.csv"
    FILE *arquivo = fopen("tmp/games.csv", "r"); 
    if (arquivo == NULL){
        printf("Erro ao abrir o arquivo\n");
        exit(1);
    }
    char linha[3000];

    fgets(linha, sizeof(linha), arquivo); // descarta cabecalho

    while (fgets(linha, sizeof(linha), arquivo) != NULL){
        fscanf(arquivo, "%d,", &game->id);
        fscanf(arquivo, "%[^,],", game->name);
        fscanf(arquivo, "\"%[^\"]\",", game->date);
        fscanf(arquivo, "%d,", &game->owners);
        fscanf(arquivo, "%f,", &game->price);
        fscanf(arquivo, "\"[%[^]]]\",", game->languages);
        fscanf(arquivo, "%d,", &game->metacritic);
        fscanf(arquivo, "%d,", &game->userScore);
        fscanf(arquivo, "%d,", &game->achievements);

        if (fscanf(arquivo, "\"%[^\"]\",", game->publishers) != 1) {
            fscanf(arquivo, "%[^,],", game->publishers);
        }
        if (fscanf(arquivo, "\"%[^\"]\",", game->developers) != 1) {
            fscanf(arquivo, "%[^,],", game->developers);
        }
        fscanf(arquivo, "\"%[^\"]\",", game->categories);
        if (fscanf(arquivo, "\"%[^\"]\",", game->genres) != 1) {
            fscanf(arquivo, "%[^,],", game->genres);
        }
        fscanf(arquivo, "\"%[^\"]\",", game->tags);
        
        if (game->id == idBuscado){
            formateDate(game);
            formatacoes(game);
            printf("=> ");
            printf("%d ## ", game->id);
            printf("%s ## ", game->name);
            printf("%s ## ", game->date);
            printf("%d ## ", game->owners);
            printf("%.2f ## ", game->price);
            printf("[%s] ## ", game->languages);
            exibirValor(game->metacritic);
            exibirValor(game->userScore);
            printf("%d ## ", game->achievements);
            printf("[%s] ## ", game->publishers);
            printf("[%s] ## ", game->developers);
            printf("[%s] ## ", game->categories);
            printf("[%s] ## ", game->genres);
            printf("[%s] ##\n", game->tags);
            return;
        }
    }
    printf ("nao encontrado\n");
    fclose(arquivo);
}

int main(){
    games jogos;

    char entrada [20];
    int idBuscado;
    while (fgets(entrada, sizeof(entrada), stdin) != NULL && strncmp(entrada, "FIM", 3) != 0) {
        idBuscado = atoi(entrada);
        lerCsv(&jogos, idBuscado);
    }

    return 0;
}
