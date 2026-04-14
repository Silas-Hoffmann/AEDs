package tps.tp3.Q02;
import java.util.*;

public class tp03q02 {

    public static StringBuilder inverterString(Scanner sc, String string, StringBuilder stringInvertida, int i){
        if (string.length()-1 != i-1){
            stringInvertida.setCharAt(i, string.charAt(string.length() -1 - i));
            inverterString(sc, string, stringInvertida, i+1);
        }
        return stringInvertida;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        while (true){
            String string = sc.nextLine();
            if (string.equals("FIM")){
                break;
            }
            StringBuilder stringInvertida = new StringBuilder(string);
            stringInvertida = inverterString(sc, string, stringInvertida, 0);
            System.out.println(stringInvertida);
        }
        sc.close();
    }
}