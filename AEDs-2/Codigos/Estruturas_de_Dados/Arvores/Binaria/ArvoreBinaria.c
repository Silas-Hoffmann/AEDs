#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

struct No {
    int elemento;
    struct No* esq;
    struct No* dir;
};

struct arvore {
    struct No* raiz;
};

struct No* criarNo(int x) {
    struct No* novo = (struct No*)malloc(sizeof(struct No));
    if (novo != NULL) {
        novo->elemento = x;
        novo->esq = NULL;
        novo->dir = NULL;
    }
    return novo;
}

int contarNos_rec(struct No* i) {
    if (i == NULL) {
        return 0;
    }
    return 1 + contarNos_rec(i->esq) + contarNos_rec(i->dir);
}
void liberarArvore_rec(struct No* i) {
    if (i != NULL) {
        liberarArvore_rec(i->esq);
        liberarArvore_rec(i->dir);
        free(i); // Libera o nó atual
    }
}
void armazenarCentral_rec(struct No* i, int* vetor, int* posicao) {
    if (i != NULL) {
        armazenarCentral_rec(i->esq, vetor, posicao);
        
        vetor[*posicao] = i->elemento;
        (*posicao)++; // Avança o índice para o próximo elemento
        
        armazenarCentral_rec(i->dir, vetor, posicao);
    }
}
struct No* construirArvoreBalanceada_rec(int* vetor, int inicio, int fim) {
    if (inicio > fim) {
        return NULL; // Condição de parada
    }
    
    int meio = (inicio + fim) / 2;
    
    // Cria o novo nó (assume que a função criarNo já existe no seu código)
    struct No* novoNo = criarNo(vetor[meio]);
    
    // Constrói recursivamente as subárvores
    novoNo->esq = construirArvoreBalanceada_rec(vetor, inicio, meio - 1);
    novoNo->dir = construirArvoreBalanceada_rec(vetor, meio + 1, fim);
    
    return novoNo;
}
void balancear(struct arvore* arv) {
    if (arv->raiz == NULL) {
        return;
    }

    int qtdNos = contarNos_rec(arv->raiz);
    
    int* elementos = (int*)malloc(qtdNos * sizeof(int));
    
    int posicao = 0;
    armazenarCentral_rec(arv->raiz, elementos, &posicao);
    
    liberarArvore_rec(arv->raiz);
    
    arv->raiz = construirArvoreBalanceada_rec(elementos, 0, qtdNos - 1);
    
    free(elementos);
}

struct No* inserir_rec(int x, struct No* i) {
    if (i==NULL){
        i = criarNo(x);
    } else if (x< i->elemento){
        i->esq = inserir_rec(x, i->esq);
    } else if (x> i->elemento){
        i->dir = inserir_rec(x, i->dir);
    } else {
        printf("Valor %d ja existe na arvore\n", x);
    }
    return i;
}
void inserir(struct arvore* arv, int x) {
    arv->raiz = inserir_rec(x, arv->raiz);
}

bool pesquisar_rec(int x, struct No* i) {
    bool resp;
    if (i==NULL){
        resp = false;
    } else if (x==i->elemento){
        resp=true;
    } else if (x<i->elemento){
        resp=pesquisar_rec(x, i->esq);
    } else{
        resp=pesquisar_rec(x, i->dir);
    }
    return resp;
}
bool pesquisar(struct arvore* arv, int x) {
    return pesquisar_rec(x, arv->raiz);
}

void caminharCentral_rec(struct No* i) {
    if (i!=NULL){
        caminharCentral_rec(i->esq);
        printf("%d ", i->elemento);
        caminharCentral_rec(i->dir);
    }
}
void caminharCentral(struct arvore* arv) {
    caminharCentral_rec(arv->raiz);
    printf("\n");
}

void caminharPre_rec(struct No* i) {
    if (i!=NULL){
        printf("%d ", i->elemento);
        caminharPre_rec(i->esq);
        caminharPre_rec(i->dir);
    }
}
void caminharPre(struct arvore* arv) {
    caminharPre_rec(arv->raiz);
    printf("\n");
}

void caminharPos_rec(struct No* i) {
    if (i!=NULL){
        caminharPos_rec(i->esq);
        caminharPos_rec(i->dir);
        printf("%d ", i->elemento);
    }
}
void caminharPos(struct arvore* arv) {
    caminharPos_rec(arv->raiz);
    printf("\n");
}

int getMaior(struct No* i) {
    while (i->dir != NULL){
        i = i->dir;
    }
    return i->elemento;
}
struct No* remover_rec (int x, struct No* i) {
    if (i == NULL) {
        printf("Elemento não encontrado");
    } else if (x < i->elemento) {
        i->esq = remover_rec(x, i->esq); // Procura na esquerda
    } else if (x > i->elemento) {
        i->dir = remover_rec(x, i->dir); // Procura na direita
    } else { // No encontrado
        if (i->esq == NULL) { // sem filho na esquerda
            i = i->dir; 
        } else if (i->dir == NULL) { // sem filho na direita
            i = i->esq; 
        } else { // com dois filhos
            i->elemento = getMaior(i->esq);
            i->esq = remover_rec(i->elemento, i->esq);
        }
    }
    return i;
}
void remover (struct arvore* arv, int x) {
    arv->raiz = remover_rec(x, arv->raiz);
}

void exibirVisual_rec(struct No* no, const char* prefixo, bool isEsquerda, bool isRaiz) {
    if (no != NULL) {
        printf("%s", prefixo);
        
        if (isRaiz) {
            printf("└── Raiz: ");
        } else {
            printf("%s", isEsquerda ? "├── Esq: " : "└── Dir: ");
        }
        printf("[%d]\n", no->elemento);

        int len = 0;
        while (prefixo[len] != '\0') {
            len++;
        }

        char* novoPrefixo = (char*)malloc(len + 10);
        
        for (int i = 0; i < len; i++) {
            novoPrefixo[i] = prefixo[i];
        }
        
        const char* complemento;
        if (isRaiz) {
            complemento = "    ";
        } else {
            complemento = isEsquerda ? "│   " : "    ";
        }

        int j = 0;
        while (complemento[j] != '\0') {
            novoPrefixo[len + j] = complemento[j];
            j++;
        }
        novoPrefixo[len + j] = '\0'; 
        
        exibirVisual_rec(no->esq, novoPrefixo, true, false);
        exibirVisual_rec(no->dir, novoPrefixo, false, false);
        
        free(novoPrefixo);
    }
}
void exibirVisual(struct arvore* arv) {
    printf("\n--- ESTRUTURA VISUAL DA ARVORE ---\n");
    exibirVisual_rec(arv->raiz, "", true, true);
}

int main() {
    // Inicializa a árvore
    struct arvore arvore;
    arvore.raiz = NULL;
    
    int dados[] = {
        50, 30, 70, 20, 40, 60, 80, 15, 25, 35, 45, 
        55, 65, 75, 85, 10, 18, 22, 28, 33, 38, 43, 48, 90
    };
    
    // Calcula a quantidade de elementos no vetor
    int tamanho = sizeof(dados) / sizeof(dados[0]);

    printf("Inserindo %d elementos na arvore...\n\n", tamanho);
    
    // O C não tem try-catch, os erros de inserção devem ser prevenidos ou tratados com if/else dentro da função
    for (int i = 0; i < tamanho; i++) {
        inserir(&arvore, dados[i]);
    }
    
    printf("Estrutura original da arvore:\n");
    exibirVisual(&arvore);

    printf("\nExecutando balancear(&arvore)...\n");
    // Nota: Certifique-se de ter adaptado a função balancear para C
    balancear(&arvore);
    
    printf("Estrutura apos o balanceamento:\n");
    exibirVisual(&arvore);

    printf("\n--- CAMINHAMENTOS ---\n");
    printf("Central (Ordenado): ");
    caminharCentral_rec(arvore.raiz);
    printf("\n");

    printf("Pre-fixado:         ");
    // Nota: Certifique-se de ter criado a função caminharPre_rec em C
    caminharPre_rec(arvore.raiz);
    printf("\n");

    printf("Pos-fixado:         ");
    // Nota: Certifique-se de ter criado a função caminharPos_rec em C
    caminharPos_rec(arvore.raiz);
    printf("\n");
    
    printf("\n--- TESTE DE PESQUISA ---\n");
    int alvo = 43;
    if (pesquisar(&arvore, alvo)) {
        printf("O elemento %d foi encontrado na arvore.\n", alvo);
    } else {
        printf("O elemento %d NAO foi encontrado na arvore.\n", alvo);
    }

    printf("\n--- TESTE DE REMOCAO ---\n");
    int paraRemover = 30;
    printf("Removendo o elemento %d...\n", paraRemover);
    // Nota: Certifique-se de ter adaptado a função remover para C
    remover(&arvore, paraRemover);
    
    printf("Caminhamento Central apos a remocao: ");
    caminharCentral_rec(arvore.raiz);
    printf("\n");

    exibirVisual(&arvore);

    return 0; // Finaliza o programa indicando que tudo ocorreu bem
}
