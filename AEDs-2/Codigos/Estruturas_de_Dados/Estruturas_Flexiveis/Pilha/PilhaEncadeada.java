package Pilha;

/* neste caso, cada celula aponta para a proxima

Comportamento:
    - inserir: Topo / fim
    - remover: Topo / fim
*/
class Celula { // estrutura de uma celula
    public int elemento;
    public Celula prox;
    public Celula(){ // construtor
        this(0);
    }
    public Celula(int x){ // construtor
        this.elemento = x;
        this.prox = null;
    }
}

public class PilhaEncadeada {
    private Celula topo;
    public PilhaEncadeada(){ // construtor
        topo = null;
    }

    public void inserir(int x){
        Celula tmp = new Celula(x); // cria célula tmp
        tmp.prox = topo; // organiza ponteiro
        topo = tmp; // coloca no topo da pilha
        tmp = null; // libera o ponteiro
    }

    public int remover() throws Exception{
        if (topo == null){ // pilha vazia = nada a remover
            throw new Exception("Erro!");
        }
        int elemento = topo.elemento; // salva o elemento que sera removido
        Celula tmp = topo; // tmp -> primeiro
        topo = topo.prox; // topo = segundo
        tmp.prox = null; // retira da estrutura
        tmp = null; // elemento esvaziado
        return elemento; // retorna o elemento removido
    }

    public void mostrar(){
        System.out.print("[ ");
        for (Celula i = topo; i!=null; i=i.prox){ // padrao de percorrer uma pilha encadeada
            System.out.print(i.elemento + " ");
        }
        System.out.print(" ]");
    }
}
