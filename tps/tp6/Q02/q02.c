#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <ctype.h>
#include <stdbool.h>

#define MAX_GAMES 3000
#define MAX_ARRANJO 200
#define MAX_LINE 10000
#define MAX_FIELD 2000
#define MAX_NAME 256
#define MAX_PUBDEV 1024

// Struct para armazenar cada jogo (equivalente aos arrays Java)
typedef struct {
    int id;
    char name[MAX_NAME];
    char date[11]; // dd/mm/yyyy
    int owners;
    float price;
    char **languages;
    int lang_count;
    char metacritic[16];
    char userScore[16];
    int achievements;
    char publishers[MAX_PUBDEV];
    char developers[MAX_PUBDEV];
    char **categories;
    int cat_count;
    char **genres;
    int gen_count;
    char **tags;
    int tag_count;
} Game;

Game games[MAX_GAMES];
int games_count = 0;

// arranjo principal (equivalente a arranjoids)
int arranjoids[MAX_ARRANJO];
int arranjoindex = 0;

// --------------------- Helpers de string ---------------------
static char *strdup_safe(const char *s) {
    if (!s) return NULL;
    char *r = malloc(strlen(s) + 1);
    if (r) strcpy(r, s);
    return r;
}

static void trim_inplace(char *s) {
    // trim left
    char *p = s;
    while (isspace((unsigned char)*p)) p++;
    if (p != s) memmove(s, p, strlen(p) + 1);
    // trim right
    int len = strlen(s);
    while (len > 0 && isspace((unsigned char)s[len-1])) { s[len-1] = '\0'; len--; }
}

static void remove_surrounding_quotes(char *s) {
    trim_inplace(s);
    int len = strlen(s);
    if (len >= 2 && s[0] == '"' && s[len-1] == '"') {
        // shift left and remove last
        memmove(s, s+1, len-2);
        s[len-2] = '\0';
    }
}

// Replaces all occurrences of target by replacement in s (inplace, assumes enough space)
static void replace_all_inplace(char *s, const char *target, const char *replacement) {
    char buffer[MAX_FIELD];
    char *pos = s;
    buffer[0] = '\0';
    while (1) {
        char *p = strstr(pos, target);
        if (!p) {
            strcat(buffer, pos);
            break;
        }
        // append up to p
        strncat(buffer, pos, p - pos);
        strcat(buffer, replacement);
        pos = p + strlen(target);
    }
    strcpy(s, buffer);
}

// Split simples por vírgula com trim. Retorna array alocada dinamicamente e count por referência.
static char **split_and_trim(const char *s_in, int *count) {
    char *s = strdup_safe(s_in);
    char **arr = NULL;
    *count = 0;
    if (!s) return NULL;
    trim_inplace(s);
    if (strlen(s) == 0) {
        free(s);
        return NULL;
    }
    char *p = s;
    while (*p) {
        // find comma
        char *next = strstr(p, ",");
        char tmp[MAX_FIELD];
        if (!next) {
            strcpy(tmp, p);
            p += strlen(p);
        } else {
            int l = next - p;
            strncpy(tmp, p, l);
            tmp[l] = '\0';
            p = next + 1;
        }
        trim_inplace(tmp);
        // allocate
        arr = realloc(arr, ((*count) + 1) * sizeof(char*));
        arr[*count] = strdup_safe(tmp);
        (*count)++;
    }
    free(s);
    return arr;
}

// Remove [] e ' do languages e retorna string limpa
static void clean_languages_field(char *s) {
    // remove [ ] ' characters
    char tmp[MAX_FIELD];
    int j = 0;
    for (int i = 0; s[i] != '\0'; i++) {
        if (s[i] == '[' || s[i] == ']' || s[i] == '\'') continue;
        tmp[j++] = s[i];
    }
    tmp[j] = '\0';
    strcpy(s, tmp);
    trim_inplace(s);
}

// --------------------- Funções de manipulação do arranjo ---------------------

// inserir no meio (equivalente a inserir)
void inserir(int valor, int posicao) {
    for (int i = arranjoindex; i > posicao; i--) {
        arranjoids[i] = arranjoids[i - 1];
    }
    arranjoids[posicao] = valor;
    arranjoindex++;
}

// inserir no inicio
void inserirInicio(int valor) {
    for (int i = arranjoindex; i > 0; i--) {
        arranjoids[i] = arranjoids[i - 1];
    }
    arranjoids[0] = valor;
    arranjoindex++;
}

// inserir no fim
void inserirFim(int valor) {
    arranjoids[arranjoindex] = valor;
    arranjoindex++;
}

// remover em posicao
void remover(int posicao) {
    for (int i = posicao; i < arranjoindex; i++) {
        arranjoids[i] = arranjoids[i + 1];
    }
    arranjoindex--;
}

// remover inicio
void removerInicio() {
    for (int i = 0; i < arranjoindex; i++) {
        arranjoids[i] = arranjoids[i + 1];
    }
    arranjoindex--;
}

// --------------------- Parsing CSV (respeitando aspas) ---------------------

// Divide a linha CSV em fields; retorna número de campos. fields[] são strings alocadas (liberar depois).
int split_csv_line(const char *line, char ***fields_out) {
    char **fields = NULL;
    int count = 0;
    const char *p = line;
    char buf[MAX_FIELD];
    int bi = 0;
    bool in_quotes = false;

    while (*p) {
        bi = 0;
        in_quotes = false;
        // Skip leading spaces? We'll preserve as original and trim later
        if (*p == '"') {
            in_quotes = true;
            p++; // skip initial quote
            while (*p) {
                if (*p == '"' && *(p+1) == '"') {
                    // escaped quote
                    buf[bi++] = '"';
                    p += 2;
                } else if (*p == '"' && *(p+1) != '"') {
                    // end quote
                    p++; // skip quote
                    break;
                } else {
                    buf[bi++] = *p;
                    p++;
                }
                if (bi >= MAX_FIELD-1) break;
            }
            buf[bi] = '\0';
            // after closing quote, skip until comma or end
            while (*p && *p != ',') p++;
            if (*p == ',') p++;
        } else {
            // non-quoted field
            while (*p && *p != ',') {
                buf[bi++] = *p;
                p++;
                if (bi >= MAX_FIELD-1) break;
            }
            buf[bi] = '\0';
            if (*p == ',') p++;
        }
        // trim and store
        trim_inplace(buf);
        fields = realloc(fields, (count+1)*sizeof(char*));
        fields[count] = strdup_safe(buf);
        count++;
    }

    *fields_out = fields;
    return count;
}

// Obter campo com índice i (sem aspas externas). Se não existir, retorna string vazia (novo alocada).
char *getCampoFromFields(char **fields, int nfields, int i) {
    if (i < nfields) {
        char *s = strdup_safe(fields[i]);
        trim_inplace(s);
        // remove surrounding quotes se existirem (já tratado, mas para segurança)
        remove_surrounding_quotes(s);
        return s;
    } else {
        return strdup_safe("");
    }
}

// --------------------- Formata a data ---------------------
// igual ao formateDate do Java
void formateDate(int idx) {
    if (idx < 0 || idx >= MAX_GAMES) {
        printf("Index invalido.\n");
        return;
    }
    if (games[idx].date[0] == '\0') {
        strcpy(games[idx].date, "00/00/0000");
        return;
    }
    // expectativa: "Mon DD, YYYY" ou "mon. DD, YYYY" etc
    char tmp[256];
    strncpy(tmp, games[idx].date, sizeof(tmp)-1);
    tmp[sizeof(tmp)-1] = '\0';
    char *parts[4];
    int pcount = 0;
    char *token = strtok(tmp, " ");
    while (token && pcount < 4) {
        parts[pcount++] = token;
        token = strtok(NULL, " ");
    }
    if (pcount < 3) {
        strcpy(games[idx].date, "00/00/0000");
        return;
    }
    char *mes_str = parts[0];
    char mes_num[3] = "00";

    // normalize lowercase like "jan." -> remove trailing dot
    char mes_low[32];
    for (int i = 0; mes_str[i]; i++) mes_low[i] = tolower((unsigned char)mes_str[i]);
    mes_low[strlen(mes_str)] = '\0';
    // remove trailing dot if present
    int ml = strlen(mes_low);
    if (ml > 0 && mes_low[ml-1] == '.') mes_low[ml-1] = '\0';

    if (strcmp(mes_low, "jan") == 0) strcpy(mes_num, "01");
    else if (strcmp(mes_low, "feb") == 0) strcpy(mes_num, "02");
    else if (strcmp(mes_low, "mar") == 0) strcpy(mes_num, "03");
    else if (strcmp(mes_low, "apr") == 0) strcpy(mes_num, "04");
    else if (strcmp(mes_low, "may") == 0) strcpy(mes_num, "05");
    else if (strcmp(mes_low, "jun") == 0) strcpy(mes_num, "06");
    else if (strcmp(mes_low, "jul") == 0) strcpy(mes_num, "07");
    else if (strcmp(mes_low, "aug") == 0) strcpy(mes_num, "08");
    else if (strcmp(mes_low, "sep") == 0) strcpy(mes_num, "09");
    else if (strcmp(mes_low, "oct") == 0) strcpy(mes_num, "10");
    else if (strcmp(mes_low, "nov") == 0) strcpy(mes_num, "11");
    else if (strcmp(mes_low, "dec") == 0) strcpy(mes_num, "12");
    else strcpy(mes_num, "00");

    // parts[1] deve ser dia como "DD," -> remover vírgula
    char dia_str[8];
    strncpy(dia_str, parts[1], sizeof(dia_str)-1);
    dia_str[sizeof(dia_str)-1] = '\0';
    // remove comma
    char *comma = strchr(dia_str, ',');
    if (comma) *comma = '\0';
    int dia = atoi(dia_str);
    int ano = atoi(parts[2]);

    snprintf(games[idx].date, sizeof(games[idx].date), "%02d/%02d/%04d", dia, atoi(mes_num), ano);
}

// --------------------- QuickSort (ordena pelo ID) ---------------------
void swap_games(int i, int j) {
    if (i == j) return;
    Game tmp = games[i];
    games[i] = games[j];
    games[j] = tmp;
}

void QuickSort(int esquerda, int direita) {
    int i = esquerda, j = direita;
    if (esquerda > direita) return;
    int pivo = games[(esquerda + direita) / 2].id;

    while (i <= j) {
        while (games[i].id < pivo) i++;
        while (games[j].id > pivo) j--;
        if (i <= j) {
            swap_games(i, j);
            i++; j--;
        }
    }
    if (esquerda < j) QuickSort(esquerda, j);
    if (i < direita) QuickSort(i, direita);
}

// --------------------- Pesquisa binária (pesquisa o id nos dados do csv) ---------------------
void print_array_as_brackets(char **arr, int count) {
    if (!arr || count == 0) {
        printf("[]");
        return;
    }
    printf("[");
    for (int k = 0; k < count; k++) {
        printf("%s", arr[k]);
        if (k < count-1) printf(", ");
    }
    printf("]");
}

void pesquisaBinaria(int valor, int index, char tipo) {
    bool resposta = false;
    int esquerda = 0, direita = index - 1, meio = 0;
    while (esquerda <= direita) {
        meio = (esquerda + direita) / 2;
        if (games[meio].id == valor) {
            resposta = true;
            break;
        } else if (games[meio].id < valor) {
            esquerda = meio + 1;
        } else {
            direita = meio - 1;
        }
    }
    if (resposta) {
        if (tipo == 'F') {
            // imprimir em formato igual ao Java: id ## name ## date ## owners ## price ## [languages] ## metacritic ## userScore ## achievements ## [publishers] ## [developers] ## [categories] ## [genres] ## [tags] ##
            printf("%d ## %s ## %s ## %d ## %.2f ## ", games[meio].id, games[meio].name, games[meio].date, games[meio].owners, games[meio].price);
            print_array_as_brackets(games[meio].languages, games[meio].lang_count);
            printf(" ## %s ## %s ## %d ## [%s] ## [%s] ## ", games[meio].metacritic, games[meio].userScore, games[meio].achievements, games[meio].publishers, games[meio].developers);
            print_array_as_brackets(games[meio].categories, games[meio].cat_count);
            printf(" ## ");
            print_array_as_brackets(games[meio].genres, games[meio].gen_count);
            printf(" ## ");
            print_array_as_brackets(games[meio].tags, games[meio].tag_count);
            printf(" ##\n");
        } else if (tipo == 'R') {
            printf("(R) %s\n", games[meio].name);
        }
    } else {
        printf("Nao encontrado\n");
    }
}

// --------------------- Leitura do CSV e formatação ---------------------
// le o CSV e formata os dados
int leituraCSV(const char *filePath) {
    FILE *fp = fopen(filePath, "r");
    if (!fp) {
        perror("Erro ao abrir o arquivo");
        return 0;
    }
    char line[MAX_LINE];
    // ler cabeçalho
    if (!fgets(line, sizeof(line), fp)) {
        fclose(fp);
        return 0;
    }
    int index = 0;
    while (fgets(line, sizeof(line), fp) && index < MAX_GAMES) {
        // remover newline final
        line[strcspn(line, "\r\n")] = '\0';

        // Split respeitando vírgulas dentro de aspas
        char **fields = NULL;
        int nfields = split_csv_line(line, &fields);

        // Preencher campos (equivalente aos getCampo + parsing)
        char *campo;

        // id
        campo = getCampoFromFields(fields, nfields, 0);
        games[index].id = (strlen(campo) == 0) ? 0 : atoi(campo);
        free(campo);

        // name
        campo = getCampoFromFields(fields, nfields, 1);
        strncpy(games[index].name, campo, MAX_NAME-1);
        games[index].name[MAX_NAME-1] = '\0';
        free(campo);

        // date (raw)
        campo = getCampoFromFields(fields, nfields, 2);
        // store raw first, will format
        strncpy(games[index].date, campo, sizeof(games[index].date)-1);
        games[index].date[sizeof(games[index].date)-1] = '\0';
        free(campo);
        formateDate(index);

        // owners
        campo = getCampoFromFields(fields, nfields, 3);
        games[index].owners = (strlen(campo) == 0) ? 0 : atoi(campo);
        free(campo);

        // price
        campo = getCampoFromFields(fields, nfields, 4);
        if (strcasecmp(campo, "Free to Play") == 0 || strlen(campo) == 0) {
            games[index].price = 0.0f;
        } else {
            games[index].price = atof(campo);
        }
        free(campo);

        // languages
        campo = getCampoFromFields(fields, nfields, 5);
        clean_languages_field(campo); // remove [] e '
        if (strlen(campo) == 0) {
            games[index].languages = NULL;
            games[index].lang_count = 0;
        } else {
            games[index].languages = split_and_trim(campo, &games[index].lang_count);
        }
        free(campo);

        // metacritic
        campo = getCampoFromFields(fields, nfields, 6);
        if (strcasecmp(campo, "tbd") == 0 || strcmp(campo, "0") == 0 || strlen(campo) == 0) {
            strcpy(games[index].metacritic, "0.0");
        } else {
            // manter sem casas decimais como string
            snprintf(games[index].metacritic, sizeof(games[index].metacritic), "%d", atoi(campo));
        }
        free(campo);

        // userScore
        campo = getCampoFromFields(fields, nfields, 7);
        if (strcasecmp(campo, "tbd") == 0 || strcmp(campo, "0") == 0 || strlen(campo) == 0) {
            strcpy(games[index].userScore, "0.0");
        } else {
            snprintf(games[index].userScore, sizeof(games[index].userScore), "%d", atoi(campo));
        }
        free(campo);

        // achievements
        campo = getCampoFromFields(fields, nfields, 8);
        games[index].achievements = (strlen(campo) == 0) ? 0 : atoi(campo);
        free(campo);

        // publishers (raw)
        campo = getCampoFromFields(fields, nfields, 9);
        // remove aspas extras e normaliza virgula+espaço
        remove_surrounding_quotes(campo);
        replace_all_inplace(campo, ",", ", ");
        // compactar espaços duplicados
        trim_inplace(campo);
        strncpy(games[index].publishers, campo, MAX_PUBDEV-1);
        games[index].publishers[MAX_PUBDEV-1] = '\0';
        free(campo);

        // developers (raw)
        campo = getCampoFromFields(fields, nfields, 10);
        remove_surrounding_quotes(campo);
        replace_all_inplace(campo, ",", ", ");
        trim_inplace(campo);
        strncpy(games[index].developers, campo, MAX_PUBDEV-1);
        games[index].developers[MAX_PUBDEV-1] = '\0';
        free(campo);

        // categories
        campo = getCampoFromFields(fields, nfields, 11);
        if (strlen(campo) == 0) {
            games[index].categories = NULL;
            games[index].cat_count = 0;
        } else {
            games[index].categories = split_and_trim(campo, &games[index].cat_count);
        }
        free(campo);

        // genres
        campo = getCampoFromFields(fields, nfields, 12);
        if (strlen(campo) == 0) {
            games[index].genres = NULL;
            games[index].gen_count = 0;
        } else {
            games[index].genres = split_and_trim(campo, &games[index].gen_count);
        }
        free(campo);

        // tags
        campo = getCampoFromFields(fields, nfields, 13);
        if (strlen(campo) == 0) {
            games[index].tags = NULL;
            games[index].tag_count = 0;
        } else {
            games[index].tags = split_and_trim(campo, &games[index].tag_count);
        }
        free(campo);

        // liberar fields
        for (int i = 0; i < nfields; i++) free(fields[i]);
        free(fields);

        index++;
    }

    fclose(fp);

    // Ordena pelo ID
    if (index > 0) QuickSort(0, index - 1);

    games_count = index;
    return index;
}

// --------------------- main ---------------------
int main() {
    // leitura do CSV
    const char *filePath = "tmp/games.csv";
    int index = leituraCSV(filePath); // quantidade de jogos lidos

    // Leitura dos IDs do arranjo principal (linha por linha) até "FIM"
    char input_line[256];
    while (fgets(input_line, sizeof(input_line), stdin)) {
        input_line[strcspn(input_line, "\r\n")] = '\0';
        if (strcmp(input_line, "FIM") == 0) break;
        if (strlen(input_line) == 0) continue;
        // tentar converter para int
        char *endptr;
        long v = strtol(input_line, &endptr, 10);
        if (*endptr != '\0') break; // se não é número, sair (comportamento similar ao Java que quebrou)
        arranjoids[arranjoindex++] = (int)v;
        if (arranjoindex >= MAX_ARRANJO) break;
    }

    // número de comandos
    int quantidade = 0;
    if (scanf("%d", &quantidade) != 1) return 0;
    for (int j = 0; j < quantidade; j++) {
        char comando[16];
        if (scanf("%s", comando) != 1) break;
        char acao0 = comando[0];
        char acao1 = (strlen(comando) > 1) ? comando[1] : ' ';
        if (acao0 == 'I') {
            if (acao1 == 'I') { // inserir no inicio
                int valor; scanf("%d", &valor);
                inserirInicio(valor);
            } else if (acao1 == '*') { // inserir na posicao
                int posicao, valor; scanf("%d %d", &posicao, &valor);
                inserir(valor, posicao);
            } else if (acao1 == 'F') { // inserir no final
                int valor; scanf("%d", &valor);
                inserirFim(valor);
            }
        } else if (acao0 == 'R') {
            if (acao1 == 'I') { // remover inicio
                // pesquisaBinaria do id que será removido, tipo 'R'
                pesquisaBinaria(arranjoids[0], index, 'R');
                removerInicio();
            } else if (acao1 == '*') { // remover posicao
                int posicao; scanf("%d", &posicao);
                pesquisaBinaria(arranjoids[posicao], index, 'R');
                remover(posicao);
            } else if (acao1 == 'F') { // remover no final
                arranjoindex--;
                pesquisaBinaria(arranjoids[arranjoindex], index, 'R');
            }
        }
    }

    for (int i = 0; i < arranjoindex; i++) {
        printf("[%d] => ", i);
        pesquisaBinaria(arranjoids[i], index, 'F');
    }

    return 0;
}
