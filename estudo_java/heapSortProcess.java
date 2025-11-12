import java.util.*;

public class heapSortProcess {
    static int[] arranjo = new int[] {9, 8, 3, 7, 6, 1, 2, 5, 4, 0, 31};
    static int tam = 11;

    // funcao auxiliar
    public static boolean hasFilhos (int i){
        return (2*i + 1 < tam);
    }

    // funcao auxiliar
    public static int getMaiorFilho (int i){
        int esq = 2*i + 1;
        int dir = 2*i + 2;
        if (dir >= tam || arranjo[esq] > arranjo[dir])
            return esq;
        else
            return dir;
    }

    // funcao auxiliar
    public static void swap (int posI,  int posJ){
        int tmp = arranjo[posI];
        arranjo[posI] = arranjo[posJ];
        arranjo[posJ] = tmp;
    }

    // funcao auxiliar
    public static void construir(int n){
        int i=n;
        for (/**/; i>=1 && arranjo[i] > arranjo[(i-1)/2]; i=(i-1)/2){
            swap(i, (i-1)/2);
        }
    }

    // funcao auxiliar
    public static void reconstruir (){
        int i = 0;
        while (hasFilhos(i)) {
            int filho = getMaiorFilho(i);
            if (arranjo[i] < arranjo[filho]) {
                swap(i, filho);
                i = filho;
            } else break;
        }
    }

    // heapsort
    public static void ordenar (){
        // construção do heap
        for (int i = 1; i < tam; i++){
            construir(i);
        }

        // ordenação
        for (int tamaux=tam; tamaux > 1; tamaux--){
            swap(0, tamaux-1);
            reconstruir();
        }

    }

    // exibe a arvore
    public static void exibir () {
        for (int i = 0; i < 11; i++) {
            System.out.print(arranjo[i] + " ");
        }
        System.out.println();
    }

    // remove algum item no heap
    public static boolean remover(int pos){
        boolean retorno = false;
        for (int i=pos; i < tam-1; i++){
            arranjo[i] = arranjo[i+1];
        }
        ordenar();
        return retorno;
    }

    // exibe os ancestrais de um numero
    public static void ancestrais (int pos){
        for (/**/; pos>=1; pos/=2){
            System.out.print(arranjo[pos-1] + " ");
        }
    }

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("arranjo: ");
        exibir();
        int opc=-1;
        while (opc!=0){
            System.out.print("oque deseja realizar?\n1-exibir\n2-adicionar\n3-remover\n4-ordenar\n5-conferir ancestrais\n0-sair\n");
            opc = sc.nextInt();
            if (opc==1){ // exibir
                exibir();
            }else if (opc==2){ // adicionar
                System.out.println("valor: ");
                int valor = sc.nextInt();
                arranjo[tam] = valor;
                construir(tam);
                tam+=1;
            }else if (opc==3){ // remover
                System.out.println("posicao para remocao: ");
                int pos = sc.nextInt();
                boolean operacao =  remover(pos);

                if  (operacao) {
                    System.out.println("removido");
                }else {
                    System.out.println("erro de remocao");
                }
            }else if (opc==4){ // ordenar
                ordenar();
            }else if (opc==5){
                System.out.println("posicao conferencia: ");
                int pos = sc.nextInt();
                ancestrais(pos);
            }
            else if (opc==0){ // sair
                System.out.println("encerrando");
            }
        }
        sc.close();
    }
}

