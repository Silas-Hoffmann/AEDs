package atividades.fila_encadeada_exercicios;

/* objetivos: 
    - retorna maior elemento
    - retorna o terceiro elemento
    - soma os valores
    - inverte os elementos
    - contar numero de pares E multiplos de 5 (RECURSIVO)
*/

class Celula {
    public int elemento;
    public Celula prox;

    public Celula() {
        this(0);
    }

    public Celula(int x) {
        this.elemento = x;
        this.prox = null;
    }
}

public class exercicios_fila {
    private Celula primeiro, ultimo;

    public exercicios_fila() {
        primeiro = new Celula();
        ultimo = primeiro;
    }

    public void maior() {
        int maior = primeiro.elemento;
        for (Celula i = primeiro; i != null; i = i.prox) {
            if (i.elemento > maior) {
                maior = i.elemento;
            }
        }
        System.out.println("maior elemento: " + maior);
    }

    public void terceiro() {
        Celula terceiro = primeiro;
        for (int i = 0; i < 3; i++) {
            terceiro = terceiro.prox;
        }
        System.out.println("terceiro: " + terceiro.elemento);
    }

    public void soma() {
        int soma = 0;
        for (Celula i = primeiro; i != null; i = i.prox) {
            soma += i.elemento;
        }
        System.out.println("soma: " + soma);
    }

    public void inverter() {
        Celula anterior = null;
        Celula atual = primeiro.prox;
        Celula proximo = null;
        Celula antigoUltimoReal = atual;

        while (atual != null) {
            proximo = atual.prox;
            atual.prox = anterior;
            anterior = atual;
            atual = proximo;
        }
        primeiro.prox = anterior;
        ultimo = antigoUltimoReal;
        ultimo.prox = null;
        System.out.print("Invertido: ");
    }

    public int ParesMultCinco(Celula i) {
        if (i==null){
            return 0;
        }
        int quantidade = 0;
        if (i.elemento % 5 == 0 && i.elemento % 2 == 0) {
            quantidade += 1;
        }
        return quantidade + ParesMultCinco(i.prox);
    }

    // --------------------------------------------
    // ------------ funcoes auxiliares ------------
    public void inserir(int x) {
        ultimo.prox = new Celula(x);
        ultimo = ultimo.prox;
    }

    public void mostrar() {
        System.out.print("[ ");
        for (Celula i = primeiro.prox; i != null; i = i.prox) { // ignora o primeiro
            System.out.print(i.elemento + " ");
        }
        System.out.print("]\n");
    }
    // --------------------------------------------

    public void main(String[] args) {
        inserir(3);
        inserir(17);
        inserir(5);
        inserir(9);
        inserir(13);
        inserir(20);
        inserir(24);
        inserir(11);
        inserir(28);
        inserir(30);
        inserir(6);
        inserir(22);
        mostrar();
        maior();
        terceiro(); // 5
        soma(); // 188
        inverter();
        mostrar();
        int pmc = ParesMultCinco(primeiro.prox);
        System.out.println(pmc); // 2
    }
}
