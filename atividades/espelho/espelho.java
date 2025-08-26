import java.util.*;

class espelho {
    public static String inverterNumero(int n) {
        return new StringBuilder(String.valueOf(n)).reverse().toString();
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int inicio, fim;
        while (true) {
            if (!sc.hasNextInt()) break;
            inicio = sc.nextInt();
            if (!sc.hasNextInt()) break;
            fim = sc.nextInt();
            if (inicio == -1 && fim == -1) {
                break;
            }
            StringBuilder res = new StringBuilder();
            for (int i = inicio; i <= fim; i++) {
                res.append(i);
            }
            for (int i = fim; i >= inicio; i--) {
                res.append(inverterNumero(i));
            }
            System.out.println(res.toString());
        }
        sc.close();
    }
}

