/* objetivos: 
    - exibir de forma recursiva
    - retorna maior elemento
    - retorna maior elemento (RECURSIVO)
    - exibir na ordem que foram inseridos (RECURSIVO)
    - soma os valores
    - soma os valores (RECURSIVA)
*/
package atividades.pilha_encadeada_exercicios;

class Celula {
    public int elemento;
    public Celula prox;
    public Celula (){
        this(0);
    }
    public Celula(int x){
        this.elemento = x;
        this.prox = null;
    }
}

public class exercicios_pilha {
    private Celula topo;
    public exercicios_pilha(){ // construtor
        topo = null;
    }

    // --------------------------------------------
    // -------------- funcao auxiliar -------------
    public void inserir(int x){
        Celula tmp = new Celula(x);
        tmp.prox = topo;
        topo = tmp;
        tmp = null;
    }
    // --------------------------------------------

    public void mostrarRecursivo(Celula i){
        if (i == null){
            return;
        }
        System.out.print(i.elemento + " ");
        mostrarRecursivo(i.prox);
    }

    public int maiorElemento(){
        int maior=topo.elemento;
        for (Celula i=topo; i!=null; i=i.prox){
            if (maior< i.elemento){
                maior = i.elemento;
            }
        }
        return maior;
    }

    public int maiorElementoRecursivo(Celula i, int maior){
        if (i == null){
            return maior;
        }

        if (i.elemento > maior){
            maior = i.elemento;
        }
        return maiorElementoRecursivo(i.prox, maior);
    }

    public void mostrarInversoRecursivo(Celula i){
        if (i != null){
            mostrarInversoRecursivo(i.prox);
            System.out.print(i.elemento + " ");
        }
    }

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

        System.out.print("exibicao (RECURSIVO): [ ");
        mostrarRecursivo(topo);
        System.out.print("]\n");

        int maior = maiorElemento();
        System.out.print("mair elemento: " + maior + "\n");

        maior = maiorElementoRecursivo(topo, topo.elemento);
        System.out.print("maior elemento (RECURSIVO): " + maior + "\n");

        System.out.print("ordem de inclusao (RECURSIVO): [ ");
        mostrarInversoRecursivo(topo);
        System.out.print("] -> inverso\n");

        int somasimples = somaSimples();
        System.out.println("soma dos elementos: " + somasimples);

        int somarecursiva = somaRecursiva(topo);
        System.out.println("soma recursiva: " + somarecursiva);
    }
}
