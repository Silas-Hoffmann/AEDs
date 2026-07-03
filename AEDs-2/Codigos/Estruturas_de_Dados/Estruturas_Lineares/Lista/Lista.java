package Lista;
import java.util.*;

class Lista {
    //--------------------------------
    // construcao da lista
    int[] array;
    int n;

    Lista(){
        this(6);
    }
    Lista (int tamanho){
        array = new int[tamanho];
        n=0;
    }
    //--------------------------------
    // metodos
    void inserir(int valor, int posicao)throws Exception{
        if (n>= array.length){
            throw new Exception("Lista cheia");
        }
        if (posicao<0 || posicao>n){
            throw new Exception("Posicao invalida");
        }
        // deslocar elementos (n-posicao) vezes
        for (int i=n; i>posicao; i--){
            array[i] = array[i-1];
        }
        array[posicao] = valor;
        n++;
    }

    void inserirInicio(int elemento)throws Exception{
        if (n>= array.length){
            throw new Exception("Lista cheia");
        }
        // deslocar elementos n vezes
        for (int i=n; i>0; i--){
            array[i] = array[i-1];
        }
        array[0] = elemento;
        n++;
    }

    void inserirFim(int elemento)throws Exception{
        if (n>= array.length){
            throw new Exception("Lista cheia");
        }
        // nao precisa de deslocamento
        array[n] = elemento;
        n++;
    }

    int remover(int posicao)throws Exception{
        if (n==0){
            throw new Exception("Lista vazia");
        }
        if (posicao<0 || posicao >= n){
            throw new Exception("Posicao invalida");
        }
        int resp = array[posicao];
        n--;

        // deslocar elementos (n-posicao) vezes
        for (int i=posicao; i<n; i++){
            array[i] = array[i+1];
        }

        return resp;
    }

    int removerInicio()throws Exception{
        if (n==0){
            throw new Exception("Lista vazia");
        }
        int resp = array[0];
        n--;

        // desloca os elementos para sobrescrever a remocao
        for (int i=0; i<n; i++){
            array[i] = array[i+1];
        }
        return resp;
    }
    
    int removerFim()throws Exception{
        if (n==0){
            throw new Exception("Lista vazia");
        }
        return array[--n]; // primeiro o "--" e depois o retorno
    }

    void mostrar(){
        System.out.print("[ ");
        for (int i=0; i<n; i++){
            System.out.print(array[i] + " ");
        }
        System.out.println(" ]");
    }


    // menu de escolhas de operacoes
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("==== LISTA LINEAR ====");
        System.out.print("digite o tamanho da lista: ");
        int tam = sc.nextInt();
        Lista lista = new Lista(tam);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("Escolha uma opcao: ");
            System.out.println("1 - Inserir no inicio");
            System.out.println("2 - Inserir no fim");
            System.out.println("3 - Inserir em uma posicao especifica");
            System.out.println("4 - Remover no inicio");
            System.out.println("5 - Remover no fim");
            System.out.println("6 - Remover em uma posicao especifica");
            System.out.println("7 - Mostrar a lista");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();

            try {
                switch (opcao) {
                    case 1:
                        System.out.print("Digite um elemento: ");
                        int elementoInicio = sc.nextInt();
                        lista.inserirInicio(elementoInicio);
                        break;
                    case 2:
                        System.out.print("Digite um elemento: ");
                        int elementoFim = sc.nextInt();
                        lista.inserirFim(elementoFim);
                        break;
                    case 3:
                        System.out.print("Digite um elemento: ");
                        int elemento = sc.nextInt();
                        System.out.print("Digite a posicao: ");
                        int posicao = sc.nextInt();
                        lista.inserir(elemento, posicao);
                        break;
                    case 4:
                        lista.removerInicio();
                        break;
                    case 5:
                        lista.removerFim();
                        break;
                    case 6:
                        System.out.print("Digite a posicao: ");
                        int pos = sc.nextInt();
                        lista.remover(pos);
                        break;
                    case 7:
                        lista.mostrar();
                        break;
                    case 0:
                        System.out.println("Saindo...");
                        break;
                    default:
                        System.out.println("Opcao invalida");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        sc.close();
    }
}