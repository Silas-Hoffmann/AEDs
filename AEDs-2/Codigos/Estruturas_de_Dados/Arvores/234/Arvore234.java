import java.util.ArrayList;

class No {
    int[] chaves; // Máximo de 3 chaves
    No[] filhos; // Máximo de 4 filhos
    int numChaves; // Quantidade atual de chaves no nó
    boolean folha; // Verdadeiro se for um nó folha

    No () {
        this.chaves = new int[3];
        this.filhos = new No[4];
        this.numChaves = 0;
        this.folha = true;
    }
}

class Arvore234 {
    No raiz;
    
    Arvore234(){
        raiz = null;
    }

    public boolean pesquisar(int x) {
        return pesquisar(x, raiz);
    }
    private boolean pesquisar(int x, No i) {
        if (i == null) {
            return false;
        }

        int pos = 0;
        while (pos < i.numChaves && x > i.chaves[pos]) {
            pos++;
        }

        if (pos < i.numChaves && x == i.chaves[pos]) {
            return true;
        }

        if (i.folha) {
            return false;
        }

        return pesquisar(x, i.filhos[pos]);
    }

    public void inserir(int x) throws Exception {
        if (pesquisar(x)) {
            throw new Exception("Erro!");
        }

        if (raiz == null) {
            raiz = new No();
            raiz.chaves[0] = x;
            raiz.numChaves = 1;
            return;
        }

        if (raiz.numChaves == 3) {
            No novaRaiz = new No();
            novaRaiz.folha = false;
            novaRaiz.filhos[0] = raiz;
            dividirFilho(novaRaiz, 0);
            raiz = novaRaiz;
        }

        inserirNaoCheio(raiz, x);
    }

    private void inserirNaoCheio(No i, int x) throws Exception {
        int pos = i.numChaves - 1;

        if (i.folha) {
            while (pos >= 0 && x < i.chaves[pos]) {
                i.chaves[pos + 1] = i.chaves[pos];
                pos--;
            }

            if (pos >= 0 && x == i.chaves[pos]) {
                throw new Exception("Erro!");
            }

            i.chaves[pos + 1] = x;
            i.numChaves++;
        } else {
            while (pos >= 0 && x < i.chaves[pos]) {
                pos--;
            }
            pos++;

            if (i.filhos[pos] != null && i.filhos[pos].numChaves == 3) {
                dividirFilho(i, pos);

                if (x > i.chaves[pos]) {
                    pos++;
                } else if (x == i.chaves[pos]) {
                    throw new Exception("Erro!");
                }
            }

            inserirNaoCheio(i.filhos[pos], x);
        }
    }

    private void dividirFilho(No pai, int indiceFilho) {
        No cheio = pai.filhos[indiceFilho];
        No novo = new No();
        novo.folha = cheio.folha;
        novo.numChaves = 1;
        novo.chaves[0] = cheio.chaves[2];

        if (!cheio.folha) {
            novo.filhos[0] = cheio.filhos[2];
            novo.filhos[1] = cheio.filhos[3];
            cheio.filhos[2] = null;
            cheio.filhos[3] = null;
        }

        int chavePromovida = cheio.chaves[1];
        cheio.chaves[1] = 0;
        cheio.chaves[2] = 0;
        cheio.numChaves = 1;

        for (int j = pai.numChaves; j >= indiceFilho + 1; j--) {
            pai.filhos[j + 1] = pai.filhos[j];
        }
        pai.filhos[indiceFilho + 1] = novo;

        for (int j = pai.numChaves - 1; j >= indiceFilho; j--) {
            pai.chaves[j + 1] = pai.chaves[j];
        }
        pai.chaves[indiceFilho] = chavePromovida;
        pai.numChaves++;
        pai.folha = false;
    }

    public void balancear() throws Exception {
        if (raiz == null) {
            return;
        }

        ArrayList<Integer> elementos = new ArrayList<>();
        armazenarCentral(raiz, elementos);

        raiz = null;
        balancearRec(elementos, 0, elementos.size() - 1);
    }
    private void balancearRec(ArrayList<Integer> elementos, int inicio, int fim) throws Exception {
        if (inicio <= fim) {
            int meio = (inicio + fim) / 2;

            inserir(elementos.get(meio));
            balancearRec(elementos, inicio, meio - 1);
            balancearRec(elementos, meio + 1, fim);
        }
    }

    public void remover(int x) throws Exception {
        if (!pesquisar(x)) {
            throw new Exception("Erro! Elemento não encontrado para remoção.");
        }

        ArrayList<Integer> elementos = new ArrayList<>();
        armazenarCentral(raiz, elementos);

        raiz = null;
        for (int valor : elementos) {
            if (valor != x) {
                inserir(valor);
            }
        }
    }

    private void armazenarCentral(No i, ArrayList<Integer> lista) {
        if (i != null) {
            for (int j = 0; j < i.numChaves; j++) {
                armazenarCentral(i.filhos[j], lista);
                lista.add(i.chaves[j]);
            }
            armazenarCentral(i.filhos[i.numChaves], lista);
        }
    }

    public void caminharCentral() {
        System.out.print("[ ");
        caminharCentral(raiz);
        System.out.println("]");
    }
    private void caminharCentral(No i) {
        if (i != null) {
            for (int j = 0; j < i.numChaves; j++) {
                caminharCentral(i.filhos[j]);
                System.out.print(i.chaves[j] + " ");
            }
            caminharCentral(i.filhos[i.numChaves]);
        }
    }

    public void caminharPre() {
        System.out.print("[ ");
        caminharPre(raiz);
        System.out.println("]");
    }
    private void caminharPre(No i) {
        if (i != null) {
            for (int j = 0; j < i.numChaves; j++) {
                System.out.print(i.chaves[j] + " ");
            }
            for (int j = 0; j <= i.numChaves; j++) {
                caminharPre(i.filhos[j]);
            }
        }
    }

    public void caminharPos() {
        System.out.print("[ ");
        caminharPos(raiz);
        System.out.println("]");
    }
    private void caminharPos(No i) {
        if (i != null) {
            for (int j = 0; j <= i.numChaves; j++) {
                caminharPos(i.filhos[j]);
            }
            for (int j = 0; j < i.numChaves; j++) {
                System.out.print(i.chaves[j] + " ");
            }
        }
    }
}
