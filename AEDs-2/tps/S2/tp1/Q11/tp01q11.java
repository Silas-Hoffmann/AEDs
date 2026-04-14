import java.util.Scanner;

public class tp01q11 {
    static void inverte (char [] linha){
        inverteRec(linha, 0, linha.length - 1);
    }

    static void inverteRec(char[] linha, int inicio, int fim) {
        if (inicio >= fim) {
            return;
        }

        char aux = linha[inicio];
        linha[inicio] = linha[fim];
        linha[fim] = aux;

        inverteRec(linha, inicio + 1, fim - 1);
    }

    static void main (String[] args){
        char [] linha = new char[500];
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()){
            linha = sc.nextLine().toCharArray();
            inverte(linha);
            System.out.println(new String(linha));
        }
        sc.close();
    }
}