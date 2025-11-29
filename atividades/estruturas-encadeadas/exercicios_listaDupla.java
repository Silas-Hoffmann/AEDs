/*
Objetivos:
    - inverter lista dupla
    - Shellsort na lista dupla
    - Quicksort na lista dupla
*/

class CelulaDupla {
    public int elemento;
    public CelulaDupla prox;
    public CelulaDupla ant;

    CelulaDupla() {
        this(0);
    }

    public CelulaDupla(int x) {
        this.elemento = x;
        this.prox = null;
        this.ant = null;
    }
}

class exercicios_listaDupla {
    private CelulaDupla primeiro, ultimo;

    public exercicios_listaDupla() {
        primeiro = new CelulaDupla();
        ultimo = primeiro;
    }

    public int tamanho() {
        int tamanho=0;
        for (CelulaDupla i=primeiro; i.prox!=primeiro; i=i.prox){
            tamanho+=1;
        }
        return tamanho;
    }

    // ---------------------------------
    // -------------inserir-------------
    public void inserirInicio(int x) {
        CelulaDupla tmp = new CelulaDupla(x);
        tmp.ant = primeiro;
        tmp.prox = primeiro.prox;
        primeiro.prox = tmp;
        if (primeiro == ultimo) {
            ultimo = tmp;
        } else {
            tmp.prox.ant = tmp;
        }
        tmp = null;
    }

    public void inserirFim(int x) {
        ultimo.prox = new CelulaDupla(x);
        ultimo.prox.ant = ultimo;
        ultimo = ultimo.prox;
    }

    public void inserir(int x, int pos) throws Exception {
        int tamanho = tamanho();
        if (pos < 0 || pos > tamanho) {
            throw new Exception("Erro!");
        } else if (pos == 0) {
            inserirInicio(0);
        } else if (pos == tamanho) {
            inserirFim(x);
        } else {
            CelulaDupla i = primeiro;
            for (int j=0; j<pos; j++, i=i.prox);
            CelulaDupla tmp = new CelulaDupla(x);
            tmp.ant = i;
            tmp.prox = i.prox;
            tmp.ant.prox = tmp;
            tmp.prox.ant = tmp;
            tmp = null;
            i = null;
        }
    }

    // ---------------------------------
    // -------------remover-------------
    public int removerInicio() throws Exception {
        if (primeiro == ultimo) {
            throw new Exception("Erro!");
        }
        CelulaDupla tmp = primeiro;
        primeiro = primeiro.prox;
        int elemento = primeiro.elemento;
        tmp.prox = null;
        primeiro.ant = null;
        tmp = null;
        return elemento;
    }

    public int removerFim() throws Exception {
        if (primeiro == ultimo) {
            throw new Exception("Erro!");
        }
        int elemento = ultimo.elemento;
        ultimo = ultimo.ant;
        ultimo.prox.ant = null;
        ultimo.prox = null;
        return elemento;
    }

    public int remover(int pos) throws Exception {
        int elemento, tamanho = tamanho();
        if (primeiro == ultimo){
            throw new Exception("Erro!");
        }else if (pos < 0 || pos > tamanho) {
            throw new Exception("Erro!");
        } else if (pos == 0) {
            elemento = removerInicio();
        } else if (pos == tamanho-1) {
            elemento = removerFim();
        } else {
            CelulaDupla i = primeiro.prox;
            for (int j=0; j<pos; j++, i=i.prox);
            i.ant.prox = i.prox;
            i.prox.ant = i.ant;
            elemento = i.elemento;
            i.prox = null;
            i.ant = null;
            i = null;
        }
        return elemento;
    }

    // ---------------------------------
    public void mostrar() {
        System.out.print("[ ");
        for (CelulaDupla i=primeiro; i.prox!=primeiro; i=i.prox){
            System.out.print(i.elemento + " ");
        }
        System.out.print("]");
    }

    public void inverter(){
        for (CelulaDupla i=primeiro, j=ultimo; i!=j && i.ant!=j; i=i.prox, j=j.ant){ // nao e circular
            int aux = i.elemento;
            i.elemento = j.elemento;
            j.elemento = aux;
        }
    }

    public void main (String[]args){
        // fazer as execucoes
    }
}