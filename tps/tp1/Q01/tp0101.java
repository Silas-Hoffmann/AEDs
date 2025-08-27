package tps.tp1.Q01;
import java.util.*;

public class tp0101 {

    public static void palindrome (String texto){
        int tamanho = texto.length() -1;
        int index = 0;
        while (texto.charAt(tamanho) == texto.charAt(index) && index <= tamanho){
            tamanho--;
            index++;
        }
        if (index > tamanho){
            System.out.println("SIM");
        } else {
            System.out.println("NAO");
        }
    }

    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);

        String texto;
        while (true){
            texto = sc.nextLine();
            if (texto.equals("FIM")){
                break;
            } else {
                palindrome(texto);
            }
        }
        sc.close();
    }
}
