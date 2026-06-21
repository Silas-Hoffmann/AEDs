package Binaria;
import java.util.ArrayList;

class No {
    int elemento;
    No esq;
    No dir;
    No (int elemento){
        this(elemento, null, null);
    }
    No (int elemento, No esq, No dir){
        this.elemento = elemento;
        this.esq = esq;
        this.dir = dir;
    }
}

class ArvoreEstrutura {
    No raiz;
    ArvoreEstrutura(){
        raiz = null;
    }

    void balancear() {
        ArrayList<Integer> elementos = new ArrayList<>();
        armazenarCentral(raiz, elementos); 
        raiz = construirArvoreBalanceada(elementos, 0, elementos.size() - 1);
    }
    private void armazenarCentral(No i, ArrayList<Integer> lista) {
        if (i != null) {
            armazenarCentral(i.esq, lista);
            lista.add(i.elemento);
            armazenarCentral(i.dir, lista);
        }
    }
    private No construirArvoreBalanceada(ArrayList<Integer> lista, int inicio, int fim) {
        if (inicio > fim) {
            return null;
        }
        int meio = (inicio + fim) / 2;
        No novoNo = new No(lista.get(meio));
        novoNo.esq = construirArvoreBalanceada(lista, inicio, meio - 1);
        novoNo.dir = construirArvoreBalanceada(lista, meio + 1, fim);
        return novoNo;
    }

    void inserir(int x)throws Exception { // chamada inicial da recursao
        raiz = inserir(x, raiz);
    }
    No inserir (int x, No i)throws Exception { // insercao com retorno de referencia
        if (i==null){
            i = new No(x);
        } else if (x<i.elemento){
            i.esq = inserir(x, i.esq);
        } else if (x>i.elemento){
            i.dir = inserir(x, i.dir);
        } else {
            throw new Exception("Erro!");
        }
        return i;
    }

    void inserirPai(int x)throws Exception { // insercao com passagem de pai
        if (raiz==null){
            raiz = new No(x);
        } else if (x<raiz.elemento){
            inserirPai(x, raiz.esq, raiz);
        } else if (x>raiz.elemento){
            inserirPai(x, raiz.dir, raiz);
        } else {
            throw new Exception("Erro!");
        }
    }
    void inserirPai(int x, No i, No pai)throws Exception {
        if (i==null){
            if (x<pai.elemento){
                pai.esq = new No(x);
            }else {
                pai.dir = new No(x);
            }
        } else if (x<i.elemento){
            inserirPai(x, i.esq, i);
        } else if (x>i.elemento){
            inserirPai(x, i.dir, i);
        } else {
            throw new Exception("Erro!");
        }
    }

    boolean pesquisar(int x){
        return pesquisar (x, raiz); // chamada inicial da recursao
    }
    boolean pesquisar(int x, No i){
        boolean resp;
        if (i==null){ // se raiz for vazia, retornar false
            resp=false;
        } else if (x==i.elemento){ // igual a raiz, retornar true
            resp=true;
        } else if (x<i.elemento){ // menor que a raiz, procurar na esquerda
            resp=pesquisar(x, i.esq);
        } else {
            resp=pesquisar(x, i.dir); // maior que a raiz, procurar na direita
        }
        return resp;
    }

    void caminharCentral(No i){
        if (i!=null){
            caminharCentral(i.esq);
            System.out.print(i.elemento + " ");
            caminharCentral(i.dir);
        }
    }

    void caminharPre(No i){
        if (i!=null){
            System.out.print(i.elemento + " ");
            caminharPre(i.esq);
            caminharPre(i.dir);
        }
    }

    void caminharPos(No i){
        if (i!=null){
            caminharPos(i.esq);
            caminharPos(i.dir);
            System.out.print(i.elemento + " ");
        }
    }

    void remover(int x) throws Exception {
        raiz = remover(x, raiz);
    }
    No remover(int x, No i) throws Exception {
        if (i == null) {
            throw new Exception("Erro! Elemento não encontrado para remoção.");
        } else if (x < i.elemento) {
            i.esq = remover(x, i.esq); // Procura na esquerda
        } else if (x > i.elemento) {
            i.dir = remover(x, i.dir); // Procura na direita
        } else { // No encontrado
            if (i.esq == null) { // sem filho na esquerda
                i = i.dir; 
            } else if (i.dir == null) { // sem filho na direita
                i = i.esq; 
            } else { // com dois filhos
                i.elemento = getMaior(i.esq);
                i.esq = remover(i.elemento, i.esq);
            }
        }
        return i;
    }
    int getMaior(No i) {
        while (i.dir != null) {
            i = i.dir;
        }
        return i.elemento;
    }

    void exibirVisual() {
        System.out.println("\n--- ESTRUTURA VISUAL DA ÁRVORE ---");
        exibirVisual(raiz, "", true, true);
    }
    private void exibirVisual(No no, String prefixo, boolean isEsquerda, boolean isRaiz) {
        if (no != null) {
            System.out.print(prefixo);
            
            if (isRaiz) {
                System.out.print("└── Raiz: ");
            } else {
                System.out.print(isEsquerda ? "├── Esq: " : "└── Dir: ");
            }
            System.out.println("[" + no.elemento + "]");

            String novoPrefixo = prefixo + (isRaiz ? "    " : (isEsquerda ? "│   " : "    "));
            
            exibirVisual(no.esq, novoPrefixo, true, false);
            exibirVisual(no.dir, novoPrefixo, false, false);
        }
    }
}

public class ArvoreBinaria {
    public static void main(String[] args) {
        ArvoreEstrutura arvore = new ArvoreEstrutura();
        
        int[] dados = {
            50, 30, 70, 20, 40, 60, 80, 15, 25, 35, 45, 
            55, 65, 75, 85, 10, 18, 22, 28, 33, 38, 43, 48, 90
        };

        System.out.println("Inserindo " + dados.length + " elementos na árvore...\n");
        
        try {
            for (int elemento : dados) {
                arvore.inserir(elemento);
            }
            

            System.out.println("Estrutura original da árvore:");
            arvore.exibirVisual();


            System.out.println("\nExecutando arvore.balancear()...");
            arvore.balancear();
            
            System.out.println("Estrutura após o balanceamento:");
            arvore.exibirVisual();
            

            System.out.println("\n--- CAMINHAMENTOS ---");
            System.out.print("Central (Ordenado): ");
            arvore.caminharCentral(arvore.raiz);
            System.out.println();

            System.out.print("Pré-fixado:         ");
            arvore.caminharPre(arvore.raiz);
            System.out.println();

            System.out.print("Pós-fixado:         ");
            arvore.caminharPos(arvore.raiz);
            System.out.println();
            
            System.out.println("\n--- TESTE DE PESQUISA ---");
            int alvo = 43;
            if (arvore.pesquisar(alvo)) {
                System.out.println("O elemento " + alvo + " foi encontrado na árvore.");
            } else {
                System.out.println("O elemento " + alvo + " NÃO foi encontrado na árvore.");
            }

            System.out.println("\n--- TESTE DE REMOÇÃO ---");
            int paraRemover = 30;
            System.out.println("Removendo o elemento " + paraRemover + "...");
            arvore.remover(paraRemover);
            
            System.out.print("Caminhamento Central após a remoção: ");
            arvore.caminharCentral(arvore.raiz);
            System.out.println();

            arvore.exibirVisual();

        } catch (Exception e) {
            System.out.println("Erro durante a execução: " + e.getMessage());
        }
    }
}
