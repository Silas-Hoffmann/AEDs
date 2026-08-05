import java.util.Scanner;

class Celula {
    public String palavra;
    public Celula prox;
}

class No {
    public char letra;
    public No esq, dir;
    public Celula primeiro, ultimo;
}

class Dicionario {
    private No raiz;

    public Dicionario() {
        raiz = null;
    }

    public void inserir(String palavra) {
        char primeiraLetra = palavra.charAt(0);
        raiz = inserirNoArvore(raiz, primeiraLetra);
        
        // Agora encontra o nó da primeira letra e adiciona na lista
        No noLetra = raiz;
        while (noLetra != null && noLetra.letra != primeiraLetra) {
            if (noLetra.letra > primeiraLetra) {
                noLetra = noLetra.esq;
            } else {
                noLetra = noLetra.dir;
            }
        }
        
        // Adiciona a palavra na lista do nó (em ordem alfabética)
        if (noLetra != null) {
            Celula celula = new Celula();
            celula.palavra = palavra;
            celula.prox = null;
            
            if (noLetra.primeiro == null) {
                noLetra.primeiro = celula;
                noLetra.ultimo = celula;
            } else {
                // Insere em ordem alfabética
                Celula atual = noLetra.primeiro;
                Celula anterior = null;
                
                while (atual != null && atual.palavra.compareTo(palavra) < 0) {
                    anterior = atual;
                    atual = atual.prox;
                }
                
                if (anterior == null) {
                    // Insere no início
                    celula.prox = noLetra.primeiro;
                    noLetra.primeiro = celula;
                } else {
                    // Insere no meio ou final
                    anterior.prox = celula;
                    celula.prox = atual;
                    if (atual == null) {
                        noLetra.ultimo = celula;
                    }
                }
            }
        }
    }

    private No inserirNoArvore(No no, char letra) {
        if (no == null) {
            no = new No();
            no.letra = letra;
            no.esq = null;
            no.dir = null;
            no.primeiro = null;
            no.ultimo = null;
        } else if (letra < no.letra) {
            no.esq = inserirNoArvore(no.esq, letra);
        } else if (letra > no.letra) {
            no.dir = inserirNoArvore(no.dir, letra);
        }
        return no;
    }

    public void remover(String palavra) {
        char letra = palavra.charAt(0);
        No noLetra = raiz;
        while (noLetra != null && noLetra.letra != letra){
            if (noLetra.letra > letra){
                noLetra = noLetra.esq;
            } else if (noLetra.letra < letra){
                noLetra = noLetra.dir;
            }
        }
        if (noLetra == null){
            System.out.println("Letra nao encontrada");
        } else { // encontrou letra -> encontrar palavra
            Celula palavraCelula = noLetra.primeiro;
            Celula anterior = null;
            while (palavraCelula != null && !palavraCelula.palavra.equals(palavra)) {
                anterior = palavraCelula;
                palavraCelula = palavraCelula.prox;
            }
            if (palavraCelula == null){
                System.out.println("Palavra nao encontrada");
                inserir (palavra);
            } else {
                System.out.println("palavra = " + palavra + " | palavra encontrada = " + palavraCelula.palavra);
                anterior.prox = palavraCelula.prox;

                 // alterar ponteiros
                if (palavraCelula == noLetra.primeiro){
                    noLetra.primeiro = palavraCelula.prox;
                }
                if (palavraCelula == noLetra.ultimo){
                    noLetra.ultimo = anterior;
                }

                // libera a celula
                palavraCelula.prox = null;
                palavraCelula.palavra = null;
                palavraCelula = null;
            }
        }
    }

    public static void main(String[] args) {
        Dicionario dic = new Dicionario();
        
        // Inserindo palavras exemplo (conforme figura)
        dic.inserir("Pão");
        dic.inserir("Pera");
        dic.inserir("Pato");
        dic.inserir("Dúvida");
        dic.inserir("Vácuo");
        dic.inserir("Vida");
        dic.inserir("Valor");
        
        System.out.println("Dicionário pronto para operações!");

        System.out.print("Digite a palavra: ");
        Scanner sc = new Scanner(System.in);
        String palavra = sc.nextLine();
        // remover \n
        palavra = palavra.trim();
        dic.remover(palavra);
        sc.close();
    }
}