package Matriz;
// deu alguns erros. Resolver depois
class Celula {
    public int elemento;
    public Celula direita;
    public Celula abaixo;

    public Celula(){
        this(0);
    }
    public Celula(int elemento){
        this.elemento = elemento;
        this.direita = null;
        this.abaixo = null;
    }
}

class MatrizEstrutura {
    private Celula inicio;
    private int linhas, colunas;

    public MatrizEstrutura (int linhas, int colunas){
        this.linhas = linhas;
        this.colunas = colunas;
        criarMatrizVazia();
    }

    private void criarMatrizVazia(){
        this.inicio = new Celula();

        // criar a primeira linha
        Celula atual = this.inicio;
        for (int j=1; j<colunas; j++) {
            atual.direita = new Celula();
            atual = atual.direita;
        }

        // criar as demais linhas e conectar
        Celula linhaSuperior = this.inicio;
        for (int i=1; i<linhas; i++){
            Celula novaLinha = new Celula();
            linhaSuperior.abaixo = novaLinha;

            Celula atualLinha = novaLinha;
            Celula ponteiroCima = linhaSuperior.direita;
            
            for (int j=1; j<colunas; j++){
                atualLinha.direita = new Celula();
                atualLinha = atualLinha.direita;

                atualLinha.abaixo = null;

                ponteiroCima.abaixo = atualLinha;
                ponteiroCima = ponteiroCima.direita;
            }
            linhaSuperior = novaLinha;
        }
    }
    
    public void setElemento (int linha, int coluna, int valor){
        if (linha<0 || linha>=linhas || coluna<0 || coluna>=colunas){
            System.out.println("Indice invalido");
            return;
        }
        Celula i = inicio;
        for(int l=0; l<linha; l++){
            i=i.abaixo;
        }
        for (int c=0; c<coluna; c++){
            i=i.direita;
        }
        i.elemento = valor;
    }

    public int getElemento (int linha, int coluna){
        if (linha<0 || linha>=linhas || coluna<0 || coluna>=colunas){
            return -1;
        }
        Celula i = inicio;
        for (int l=0; l<linha; l++){
            i=i.abaixo;
        }
        for (int c=0; c<coluna; c++){
            i = i.direita;
        }

        return i.elemento;
    }

    public void mostrar(){
        Celula i = inicio;
        while (i!=null){
            Celula j=i;
            while (j!=null){
                System.out.print(j.elemento + "\t");
                j=j.direita;
            }
            System.out.println();
            i=i.abaixo;
        }
    }
}

public class MatrizEncadeada {
    static MatrizEstrutura estrutura = new MatrizEstrutura(3,3);
    public static void main (String[] args){
        estrutura.setElemento(0,0,10);
        estrutura.setElemento(1,1,50);
        estrutura.setElemento(2,2,90);

        System.out.println("Matriz Flexivel 3x3: ");
        estrutura.mostrar();
    }
}