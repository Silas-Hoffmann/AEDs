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

    No inserir (int x, No i)throws Exception {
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

    void inserrirPai(int x){
        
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