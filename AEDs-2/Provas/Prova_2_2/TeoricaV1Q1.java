class No {
    public int elemento;
    public No esq, dir;
}

public class TeoricaV1Q1 { // Arvore
    private No raiz;

    private No novoNo(int elemento) {
        No no = new No();
        no.elemento = elemento;
        return no;
    }

    public boolean isEspelho (TeoricaV1Q1 outra) {
        return isEspelho(this.raiz, outra.raiz);
    }
    private boolean isEspelho (No a, No b){
        boolean espelho = true;
        if (a.elemento != b.elemento){
            espelho = false;
        } else {
            if (a.esq != null && b.dir != null){
                espelho = isEspelho(a.esq, b.dir);
            }
            if (a.dir != null && b.esq != null){
                espelho = isEspelho(a.dir, b.esq);
            }
        }
        return espelho;
    }

    public void preencherArvores(TeoricaV1Q1 b){
        // Arvore A:
        //      1
        //    /   \
        //   3     2
        //        / \
        //       5   4
        this.raiz = novoNo(1);
        this.raiz.esq = novoNo(3);
        this.raiz.dir = novoNo(2);
        this.raiz.dir.esq = novoNo(5);
        this.raiz.dir.dir = novoNo(4);

        // Arvore B (espelho da A):
        //      1
        //    /   \
        //   2     3
        //  / \
        // 4   5
        b.raiz = novoNo(1);
        b.raiz.esq = novoNo(2);
        b.raiz.dir = novoNo(3);
        b.raiz.esq.esq = novoNo(4);
        b.raiz.esq.dir = novoNo(5);
    }

    public static void main (String [] args){
        TeoricaV1Q1 a = new TeoricaV1Q1();
        TeoricaV1Q1 b = new TeoricaV1Q1();
        a.preencherArvores(b);
        boolean resultado = a.isEspelho(b);
        System.out.println(resultado);
    }
}
