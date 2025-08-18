package estudo_java;
import java.util.*;

public class somatorio {

    public static void padrao(Scanner sc) {
        System.out.print("Digite o numero que deseja fazer o somatorio padrao: ");
        int n = sc.nextInt();
        int somatorio = 0;
        for (int i = 1; i <= n; i++) {
            somatorio += i;
        }
        System.out.println("O somatorio de " + n + " e: " + somatorio);
    }

    public static void gauss(Scanner sc) {
        System.out.print("Digite o numero que deseja fazer o somatorio por Gauss: ");
        int n = sc.nextInt();
        int somatorio = (n * (n + 1)) / 2;
        System.out.println("O somatorio de " + n + " e: " + somatorio);
    }

    public static int recursividade(int n) {
        if (n <= 0) {
            return 0;
        }
        int somatorio = n + recursividade(n - 1);
        System.out.println("O somatorio de " + n + " e: " + somatorio);
        return somatorio;
    }

    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        padrao(sc); // calcular por padrao
        gauss(sc); // calcular por Gauss

        // calcular por recursividade
        System.out.print("Digite o numero que deseja fazer o somatorio por recursividade: ");
        int n = sc.nextInt();
        recursividade(n);
        sc.close();
    }
}