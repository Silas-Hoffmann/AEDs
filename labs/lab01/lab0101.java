package lab01;
import java.util.*;

public class lab0101 {

    public static int contador(String texto, int quantidade){
        for (int i=0;i<texto.length();i++){
            if (texto.charAt(i)>='A' && texto.charAt(i)<='Z'){
                quantidade++;
            }
        }
        return quantidade;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int quantidade = 0;
        String texto = scanner.nextLine();
        while (!texto.equals("FIM")){
            quantidade = contador(texto, quantidade);
            texto = scanner.nextLine();
        }
        System.out.println("Quantidade de letras maiúsculas: " + quantidade);
        scanner.close();
    }
}