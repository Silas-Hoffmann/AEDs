/* objetivos: 
    - Ordenar lista
    - Contar quantidade (definir contador)
    - inserirInicio insere no no cabeca e um novo no e criado
*/

class Celula {
    int elemento;
    Celula prox;
    public Celula (){
        this(0);
    }
    public Celula (int x){
        this.elemento = x;
        this.prox = null;
    }
}

class estrutura {
    private Celula primeiro, ultimo;
    public estrutura(){
        primeiro = new Celula();
        ultimo = primeiro;
    }
    int tamanho = 0; // contador global da classe

    // ---------------------------------
    // -------------inserir-------------
    public void inserirInicio(int x){
        Celula tmp = new Celula(x);
        tmp.prox = primeiro;
        tmp.elemento = primeiro.elemento;
        primeiro.elemento = x;
        primeiro = tmp;
        tmp = tmp.prox;
        tamanho+=1;
        System.out.println("Inserido no inicio: " + x);
    }

    public void inserirFim(int x){
        ultimo.prox = new Celula (x);
        ultimo = ultimo.prox;
        tamanho+=1;
    }

    public void inserir(int x, int pos) throws Exception{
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
            tamanho+=1;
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
        tamanho = tamanho-1;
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
        tamanho = tamanho-1;
        return elemento;
    }

    public int remover(int pos)throws Exception{
        int elemento;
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
            tamanho = tamanho-1;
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

    public void ordenar(){ // selectionSort
        if (primeiro == null || primeiro.prox == null){
            return;
        }
        for (Celula i = primeiro; i != null; i = i.prox) {
            Celula menor = i;
            for (Celula j = i.prox; j != null; j = j.prox) {
                if (j.elemento < menor.elemento) {
                    menor = j;
                }
            }
            // Troca os valores (nao troca as celulas)
            int temp = i.elemento;
            i.elemento = menor.elemento;
            menor.elemento = temp;
        }
    }
}

public class exercicios_lista {
    static estrutura lista = new estrutura();
    
    public static void main (String[] args){
        lista.inserirFim(3);
        lista.inserirFim(17);
        lista.inserirFim(5);
        lista.inserirFim(9);
        lista.inserirFim(13);
        lista.inserirFim(20);

        System.out.print("lista: ");
        lista.mostrar();
        System.out.println("tamanho: " + lista.tamanho);

        lista.inserirInicio(24);
        lista.inserirInicio(11);
        lista.inserirInicio(28);

        System.out.print("lista: ");
        lista.mostrar();
        System.out.println("tamanho: " + lista.tamanho);

        lista.ordenar();
        System.out.print("Ordenado: ");
        lista.mostrar();
    }
}

