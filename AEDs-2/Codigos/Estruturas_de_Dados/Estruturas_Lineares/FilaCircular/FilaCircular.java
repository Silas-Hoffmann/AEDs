package FilaCircular;
import java.util.*;

public class FilaCircular {
    static int MAXTAM = 10;
    static int array[] = new int[MAXTAM];
    static int primeiro, ultimo;

    public static void start(){
        primeiro = ultimo = 0;
    }

    public static void inserir (int x){
        if (((ultimo + 1) % MAXTAM) == primeiro) {
            System.out.println ("Fila cheia");
            return;
        }
        array[ultimo] = x;
        ultimo = (ultimo + 1) % MAXTAM;
        System.out.println("inserido: " + x);
    }

    public static void remover(){
        if (primeiro == ultimo){
            System.out.println ("Fila vazia");
            return;
        }
        int resp = array[primeiro];
        primeiro = (primeiro + 1) % MAXTAM;
        System.out.println ("removido: " + resp);
    }

    public static void mostrar (){
        int i = primeiro;
        System.out.print ("[");
        while (i!=ultimo){
            System.out.print (array[i]+" ");
            i = ((i+1) % MAXTAM);
        }
        System.out.print ("]\n");
    }

    public static void main (String args[]){
        start();
        int opcao;
        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.println ("-------------------------------\nescolha uma opcao:");
            System.out.println("1 - inserir\n2 - remover\n3 - mostrar\n4 - sair");
            opcao = sc.nextInt();
            switch (opcao){
                case 1:
                    System.out.print ("digite um valor: ");
                    int x = sc.nextInt();
                    inserir(x);
                    break;
                case 2:
                    remover();
                    break;
                case 3:
                    mostrar();
                    break;
                case 4:
                    sc.close();
                    return;
                default:
                    System.out.println ("opcao invalida");
                    break;
            }
        }
        
    }
}
