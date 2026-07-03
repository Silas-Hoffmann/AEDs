package Fila;
/* nesse caso, cada celula aponta para a proxima

Comportamento:
    - inserir: final
    - remover: inicio
*/
class Celula {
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

public class FilaEncadeada {
    private Celula primeiro, ultimo;
    public FilaEncadeada (){
        primeiro = new Celula();
        ultimo = primeiro;
    }

    public void inserir(int x){
        ultimo.prox = new Celula(x); // cria uma nova celula
        ultimo = ultimo.prox; // nova celula se torna a ultima
    }

    public int remover()throws Exception{
        if (primeiro == ultimo){
            throw new Exception("Erro!");
        }
        Celula tmp = primeiro; // tmp = primeiro
        int elemento = primeiro.elemento; // salva o elemento a ser removido
        primeiro = primeiro.prox; // primeiro = segundo
        tmp.prox = null; // remove o primeiro
        tmp = null; // remove o primeiro
        return elemento; // retorna o elemento removido
    }

    public void mostrar(){
        System.out.print("[ ");
        for (Celula i = primeiro.prox; i.prox!=null; i=i.prox){ // ignora o primeiro
            System.out.print (i.elemento + " ");
        }
        System.out.print("]\n");
    }

    public void main (String[] args){
        inserir(3);
        inserir(7);
        inserir(5);
        inserir(9);
        mostrar(); // comeca com "0" devido ao sentinela inicial da estrutura
    }
}