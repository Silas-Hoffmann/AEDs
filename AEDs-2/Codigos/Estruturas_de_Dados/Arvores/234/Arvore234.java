class No {
    int[] chaves; // Máximo de 3 chaves
    No[] filhos; // Máximo de 4 filhos
    int numChaves; // Quantidade atual de chaves no nó
    boolean folha; // Verdadeiro se for um nó folha

    No () {
        this.chaves = new int[3];
        this.filhos = new No[4];
        this.numChaves = 0;
        this.folha = true;
    }
}

class ArvoreEstrutura {
    No raiz;
    
    ArvoreEstrutura(){
        raiz = null;
    }
}
