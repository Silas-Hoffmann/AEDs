class No {
    int elemento;
    No esq;
    No dir;
    No (int elemento){
        this(elemento, null, null);
    }
    No (int elemento, No esq, No dir){
        this.elemento = elemento;
        this.esq = esq;
        this.dir = dir;
    }
}
class ArvoreEstrutura {
    No raiz;
    ArvoreEstrutura(){
        raiz = null;
    }

    void inserir(int x)throws Exception {
        raiz = inserir(x, raiz);
    }

    No inserir (int x, No i)throws Exception { // insercao com retorno de referencia
        if (i==null){
            i = new No(x);
        } else if (x<i.elemento){
            i.esq = inserir(x, i.esq);
        } else if (x>i.elemento){
            i.dir = inserir(x, i.dir);
        } else {
            throw new Exception("Erro!");
        }
        return i;
    }

    void inserirPai(int x)throws Exception { // insercao com passagem de pai
        if (raiz==null){
            raiz = new No(x);
        } else if (x<raiz.elemento){
            inserirPai(x, raiz.esq, raiz);
        } else if (x>raiz.elemento){
            inserirPai(x, raiz.dir, raiz);
        } else {
            throw new Exception("Erro!");
        }
    }

    void inserirPai(int x, No i, No pai)throws Exception {
        if (i==null){
            if (x<pai.elemento){
                pai.esq = new No(x);
            }else {
                pai.dir = new No(x);
            }
        } else if (x<i.elemento){
            inserirPai(x, i.esq, i);
        } else if (x>i.elemento){
            inserirPai(x, i.dir, i);
        } else {
            throw new Exception("Erro!");
        }
    }

    boolean pesquisar(int x){




        return false; // retira depois
    }

    void caminharCentral(){
        
    }

    void caminharPre(){
        
    }

    void caminharPos(){
        
    }

    void remover(int x){
        
    }
}

public class arvoreBinaria {
    static void main (String[] args){

    }
}