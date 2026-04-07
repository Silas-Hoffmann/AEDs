package tps.tp2.Q03;
import java.util.*;

public class tp02q03 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        while (true){
            String string = sc.nextLine();
            if (string.equals("FIM")){
                break;
            }
            String stringInvertida = "";
            for(int i = string.length() - 1; i >= 0; i--){
                stringInvertida += string.charAt(i);
            }
            System.out.println(stringInvertida);
        }
        sc.close();
    }
}