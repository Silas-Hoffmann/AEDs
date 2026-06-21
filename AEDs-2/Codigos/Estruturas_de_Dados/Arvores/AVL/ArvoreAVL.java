package AVL;

class No {
    int elemento;
    No esq;
    No dir;
    int nivel; // Altura do nó para balanceamento

    No (int elemento){
        this(elemento, null, null, 1);
    }
    
    No (int elemento, No esq, No dir, int nivel){
        this.elemento = elemento;
        this.esq = esq;
        this.dir = dir;
        this.nivel = nivel;
    }
}

class ArvoreEstrutura {
    No raiz;
    
    ArvoreEstrutura(){
        raiz = null;
    }
}
