import java.util.*;


public class parImpar {

    public static void parouImpar(int numero) {
        if ((numero & 1) == 0) {
            System.out.println("O número é par.");
        } else {
            System.out.println("O número é impar.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número:");
        int numero = sc.nextInt();
        parouImpar(numero);
        sc.close();
    }
}