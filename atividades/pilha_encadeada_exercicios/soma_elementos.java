/* objetivos:
    - somar elementos da pilha
    - somar elementos da pilha (RECURSIVO)
*/

package atividades.pilha_encadeada_exercicios;

class Celula { // estrutura de uma celula
    public int elemento;
    public Celula prox;
    public Celula(){
        this(0);
    }
    public Celula(int x){
        this.elemento = x;
        this.prox = null;
    }
}

public class soma_elementos {

    private Celula topo;
    public soma_elementos(){ // construtor
        topo = null;
    }

    // --------------------------------------------
    // ------------ funcoes auxiliares ------------
    public void inserir(int x){
        Celula tmp = new Celula(x);
        tmp.prox = topo;
        topo = tmp;
        tmp = null;
    }
    
    public void mostrar(){
        System.out.print("[ ");
        for (Celula i = topo; i!=null; i=i.prox){
            System.out.print(i.elemento + " ");
        }
        System.out.print("]");
        System.out.println();
    }
    // --------------------------------------------

    public int somaSimples(){
        int soma=0;
        for (Celula i = topo; i!= null; i=i.prox){
            soma += i.elemento;
        }
        return soma;
    }

    public int somaRecursiva(Celula i){
        if (i == null){
            return 0;
        }
        return i.elemento + somaRecursiva(i.prox);
    }

    public void main (String[] args){
        inserir(4);
        inserir(7);
        inserir(1);
        mostrar();
        int somasimples = somaSimples();
        int somarecursiva = somaRecursiva(topo);

        System.out.println("soma dos elementos: " + somasimples);
        System.out.println("soma recursiva: " + somarecursiva);
    }
}
