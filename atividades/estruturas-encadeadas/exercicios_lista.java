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

public class exercicios_lista {
    private Celula primeiro, ultimo;
    public exercicios_lista(){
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


    public void main (String[] args){
        inserirFim(3);
        inserirFim(17);
        inserirFim(5);
        inserirFim(9);
        inserirFim(13);
        inserirFim(20);
        System.out.print("lista: ");
        mostrar();
        System.out.println("tamanho: " + tamanho);
        inserirInicio(24);
        inserirInicio(11);
        inserirInicio(28);
        System.out.print("lista: ");
        mostrar();
        System.out.println("tamanho: " + tamanho);
        ordenar();
        System.out.print("Ordenado: ");
        mostrar();
    }
}
