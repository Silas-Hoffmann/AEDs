package Hash;

class No {
    int elemento;
    No prox;

    No(int elemento) {
        this.elemento = elemento;
        this.prox = null;
    }
}

class TabelaHash {
    int tamanho;
    No[] tabela;

    TabelaHash(int tamanho) {
        this.tamanho = tamanho;
        this.tabela = new No[tamanho];
        // Inicializando a tabela com null (comportamento padrão do Java)
        for (int i = 0; i < tamanho; i++) {
            tabela[i] = null;
        }
    }

    // Função de hash básica
    int hash(int elemento) {
        return elemento % tamanho;
    }
}
