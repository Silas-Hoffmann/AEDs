package lab01;
import java.util.*;

public class lab0102 {

    public static int contador(String texto, int i) {
        if (i >= texto.length()) {
            return 0;
        }
        if (texto.charAt(i) >= 'A' && texto.charAt(i) <= 'Z') {
            return 1 + contador(texto, i + 1);
        }
        return contador(texto, i + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int quantidade = 0;
        String texto = scanner.nextLine();
        while (!texto.equals("FIM")) {
            quantidade += contador(texto, 0);
            texto = scanner.nextLine();
        }
        System.out.println("Quantidade total de letras maiúsculas: " + quantidade);
        scanner.close();
    }
}
