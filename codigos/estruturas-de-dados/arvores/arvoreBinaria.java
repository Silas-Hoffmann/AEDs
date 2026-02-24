/*
    Na arvore, para fazer o andamento nos Nos, e comum utilizar de recursao, pois o retorno ao No pai so e possivel pelo retorno em uma recursao, devido a auxencia de um elemento "No pai;" na estrutura de cada No.

    Observe que cada acao possui 2 metodos:
        - Chamada da recursao ou preparacao da recursao
        - Recursao do andamento
*/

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

    void inserir(int x)throws Exception { // chamada inicial da recursao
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
        return pesquisar (x, raiz); // chamada inicial da recursao
    }
    boolean pesquisar(int x, No i){
        boolean resp;
        if (i==null){ // se raiz for vazia, retornar false
            resp=false;
        } else if (x==i.elemento){ // igual a raiz, retornar true
            resp=true;
        } else if (x<i.elemento){ // menor que a raiz, procurar na esquerda
            resp=pesquisar(x, i.esq);
        } else {
            resp=pesquisar(x, i.dir); // maior que a raiz, procurar na direita
        }
        return resp;
    }

    void caminharCentral(No i){
        if (i!=null){
            caminharCentral(i.esq);
            System.out.print(i.elemento + " ");
            caminharCentral(i.dir);
        }
    }

    void caminharPre(No i){
        if (i!=null){
            System.out.print(i.elemento + " ");
            caminharPre(i.esq);
            caminharPre(i.dir);
        }
    }

    void caminharPos(No i){
        if (i!=null){
            caminharPos(i.esq);
            caminharPos(i.dir);
            System.out.print(i.elemento + " ");
        }
    }

    void remover(int x){
        
    }
}

public class arvoreBinaria {
    static void main (String[] args){

    }
}