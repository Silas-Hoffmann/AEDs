class Celula {
    int elemento;
    Celula prox;
    public Celula(){ // construtor
        this(0);
    }
    public Celula(int x){
        this.elemento = x;
        this.prox = null;
    }
}

public class listaEncadeada {
    private Celula primeiro, ultimo;
    public listaEncadeada (){ // construtor
        primeiro = new Celula();
        ultimo = primeiro;
    }

    public int tamanho(){
        int tamanho=0;
        for (Celula i = primeiro; i!=ultimo; i=i.prox){
            tamanho+=1;
        }
        return tamanho;
    }

    // ---------------------------------
    // -------------inserir-------------
    public void inserirInicio(int x){
        Celula tmp = new Celula(x);
        tmp.prox = primeiro.prox;
        primeiro.prox = tmp;
        if (primeiro == ultimo){
            ultimo = tmp;
        }
        tmp = null;
    }

    public void inserirFim(int x){ // igual Fila Encadeada
        ultimo.prox = new Celula (x);
        ultimo = ultimo.prox;
    }

    public void inserir(int x, int pos) throws Exception{
        int tamanho = tamanho();
        if (pos<0 || pos>tamanho){
            throw new Exception("Erro!");
        } else if (pos == 0){
            inserirInicio(x);
        } else if (pos == tamanho){
            inserirFim(x);
        } else {
            Celula i = primeiro;
            for(int j=0; j<pos; j++, i=i.prox);
            Celula tmp = new Celula(x);
            tmp.prox = i.prox;
            i.prox = tmp;
            tmp = i = null;
        }
    }

    // ---------------------------------
    // -------------remover-------------
    public int removerInicio()throws Exception{ // igual Fila e Pilha Encadeadas
        if (primeiro == ultimo){
            throw new Exception("Erro!");
        }
        Celula tmp = primeiro;
        int elemento = primeiro.elemento;
        primeiro = primeiro.prox;
        tmp.prox = null;
        tmp = null;
        return elemento;
    }

    public int removerFim()throws Exception{
        if (primeiro == ultimo){
            throw new Exception("Erro!");
        }
        Celula i;
        for (i = primeiro; i.prox!=ultimo; i=i.prox);
        int elemento = ultimo.elemento;
        ultimo = i;
        i = ultimo.prox = null;
        return elemento;
    }

    public int remover(int pos)throws Exception{
        int elemento, tamanho = tamanho();
        if (primeiro == ultimo || pos<0 || pos>tamanho){
            throw new Exception("Erro!");
        } else if (pos == 0){
            elemento = removerInicio();
        } else if (pos == tamanho-1){
            elemento = removerFim();
        } else {
            Celula i = primeiro;
            for(int j=0; j<pos; j++, i=i.prox);
            Celula tmp = i.prox;
            elemento = tmp.elemento;
            i.prox = tmp.prox;
            tmp.prox = null;
            i = tmp = null;
        }
        return elemento;
    }

    // ---------------------------------
    // -------------mostrar-------------
    public void mostrar(){
        System.out.print("[ ");
        for (Celula i=primeiro; i!=null; i=i.prox){
            System.out.print(i.elemento + " ");
        }
        System.out.println("]");
    }
}
