import java.util.*;

public class tp01q08 {

    public static boolean SenhaValida(char[] senha){
        int caracteres = 0, maiuscula=0, minuscula=0, numero=0, especial=0;
        for (int i = 0; i < senha.length; i++) {
            caracteres+=1;
            if (senha[i]>=48 && senha[i]<=57){
                numero+=1;
            } else if (senha[i]>=65 && senha[i]<=90){
                maiuscula+=1;
            } else if (senha[i]>=97 && senha[i]<=122){
                minuscula+=1;
            } else {
                especial+=1;
            }
        }
        if (caracteres>=8 && maiuscula>=1 && minuscula>=1 && numero>=1 && especial>=1){
            return true;
        } else {
            return false;
        }
    }

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()){
            String entrada = sc.nextLine();
            if (entrada.equals("FIM")) {
                break;
            }
            char [] senha = entrada.toCharArray();
            if (SenhaValida(senha)){
                System.out.println("SIM");
            } else {
                System.out.println("NAO");
            }
        }
        sc.close();
    }
}
