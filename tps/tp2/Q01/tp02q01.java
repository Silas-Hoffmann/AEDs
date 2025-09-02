package tps.tp2.Q01;
import java.util.*;

public class tp02q01 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int quantidade = sc.nextInt();
        int variaveis[] = new int[quantidade];
        //String expressao;

        for(int i = 0; i < quantidade; i++){
            variaveis[i] = sc.nextInt();
        }
        //expressao = sc.next();

        sc.close();
    }
}