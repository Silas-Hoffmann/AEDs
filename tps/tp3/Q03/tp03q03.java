package tps.tp3.Q03;
import java.util.*;

public class tp03q03{
    
    public static int somadigitos (int numero, int soma){
        if (numero == 0){
            return soma;
        }
        return somadigitos(numero/10, numero%10 + soma);
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String entrada;
        while (true){
            entrada = sc.next();
            if (entrada.equals("FIM")){
                break;
            }
            int numero = Integer.parseInt(entrada);
            System.out.println(somadigitos(numero, 0));
        }
        sc.close();
    }
}