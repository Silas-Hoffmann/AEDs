import java.util.Scanner;

public class tp01q12 {
    public static int somaDigitos (int numero){
        if (numero==0){
            return 0;
        }
        return numero % 10 + somaDigitos(numero/10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero, soma=0;
        while (sc.hasNextInt()){
            numero = sc.nextInt();
            soma = somaDigitos(numero);
            System.out.println(soma);
        }
        sc.close();
    }
}
