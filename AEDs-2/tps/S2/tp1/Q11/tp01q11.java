import java.util.*;

public class tp01q11 {
    public static void inverte (char [] linha){
        inverteRec(linha, 0, linha.length - 1);
    }

    public static void inverteRec(char[] linha, int inicio, int fim) {
        if (inicio >= fim) {
            return;
        }

        char aux = linha[inicio];
        linha[inicio] = linha[fim];
        linha[fim] = aux;

        inverteRec(linha, inicio + 1, fim - 1);
    }

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()){
            String entrada = sc.nextLine();
            if (entrada.equals("FIM")){
                break;
            }
            char[] linha = entrada.toCharArray();
            inverte(linha);
            System.out.println(new String(linha));
        }
        sc.close();
    }
}