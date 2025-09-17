package lab03;
import java.util.*;

public class lab03 {

    public static void ordenar(int[] arranjo, int n, int m) {
        Integer[] arr = new Integer[n];
        for (int i = 0; i < n; i++){
            arr[i] = arranjo[i];
        }

        Arrays.sort(arr, (a, b) -> {
            int modA = a % m;
            int modB = b % m;

            // 1. ordenar pelo resto (crescente)
            if (modA != modB) return modA - modB;

            // 2. ímpar antes de par
            boolean aImpar = (a % 2 != 0);
            boolean bImpar = (b % 2 != 0);
            if (aImpar && !bImpar) return -1;
            if (!aImpar && bImpar) return 1;

            // 3. empate entre ímpares → maior primeiro
            if (aImpar && bImpar) return b - a;

            // 4. empate entre pares → menor primeiro
            if (!aImpar && !bImpar) return a - b;

            return 0;
        });

        // Copiar de volta para o arranjo original
        for (int i = 0; i < n; i++) arranjo[i] = arr[i];

        // Impressão
        for (int i = 0; i < n; i++) {
            System.out.println(arranjo[i]);
        }
    }
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        while (true){
            int n = sc.nextInt();
            int m = sc.nextInt();
            System.out.println(n + " " + m);
            if (n == 0 && m == 0) {
                break;
            }
            int arranjo[] = new int[n];
            for (int i = 0; i < n; i++) {
                arranjo[i] = sc.nextInt();
            }
            ordenar(arranjo, n, m);
        }
        sc.close();
    }    
}
