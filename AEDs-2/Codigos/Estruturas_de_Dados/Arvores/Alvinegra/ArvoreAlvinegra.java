package Alvinegra;

class NoAN {
    int elemento;
    NoAN esq;
    NoAN dir;
    boolean cor; // true para vermelho, false para preto

    NoAN (int elemento){
        this(elemento, null, null, true); // Por padrão, novos nós são vermelhos
    }
    
    NoAN (int elemento, NoAN esq, NoAN dir, boolean cor){
        this.elemento = elemento;
        this.esq = esq;
        this.dir = dir;
        this.cor = cor;
    }
}

class ArvoreEstrutura {
    NoAN raiz;
    
    ArvoreEstrutura(){
        raiz = null;
    }

    void inserir (int elemento) {
    if (raiz == null){
        raiz = new NoAN(elemento);
    } else if (raiz.esq == null && raiz.dir == null){
        if (elemento < raiz.elemento) {
            raiz.esq = new NoAN(elemento);
        } else {
            raiz.dir = new NoAN(elemento);
        }
    } else if (raiz.esq == null){
        if (elemento < raiz.elemento) {
            raiz.esq = new NoAN(elemento);
        } else if (elemento < raiz.dir.elemento){
            raiz.esq = new NoAN(raiz.elemento);
            raiz.elemento = elemento;
        } else {
            raiz.esq = new NoAN(raiz.elemento);
            raiz.elemento = raiz.dir.elemento;
            raiz.dir.elemento = elemento;
        }
        raiz.esq.cor = raiz.dir.cor = false;
    } else if (raiz.dir == null){
        if (elemento > raiz.elemento) {
            raiz.dir = new NoAN(elemento);
        } else if (elemento < raiz.esq.elemento){
            raiz.dir = new NoAN(raiz.elemento);
            raiz.elemento = elemento;
        } else {
            raiz.dir = new NoAN(raiz.elemento);
            raiz.elemento = raiz.esq.elemento;
            raiz.esq.elemento = elemento;
        }
        raiz.esq.cor = raiz.dir.cor = false;
    } else {
        inserir(elemento, null, null, null, raiz);
    }
    raiz.cor = false;
}

}
