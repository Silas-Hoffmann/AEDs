package tps.tp2.Q05;
import java.util.*;

public class tp02q05v2 {

    public static boolean isAnagrama(String texto1, String texto2){
        // Strings sao imutaveis, entao precisamos converter para array
        char[] txt1 = texto1.toCharArray();
        char[] txt2 = texto2.toCharArray();

        for (int i=0;i<texto1.length();i++){ // tratamento de maiusculas
            if (txt1[i] >= 'A' && txt1[i] <= 'Z'){
                txt1[i] = (char) (txt1[i] + 32);
            }
            if (txt2[i] >= 'A' && txt2[i] <= 'Z'){
                txt2[i] = (char) (txt2[i] + 32);
            }
        }
        char aux;
        for(int i=0;i<texto1.length();i++){ // ordenacao crescente do array 1
            for(int j=0;j<texto1.length();j++){
                if (txt1[i] < txt1[j]){
                    aux = txt1[i];
                    txt1[i] = txt1[j];
                    txt1[j] = aux;
                }
            }
        }
        for(int i=0;i<texto1.length();i++){ // ordenacao crescente do array 2
            for(int j=0;j<texto1.length();j++){
                if (txt2[i] < txt2[j]){
                    aux = txt2[i];
                    txt2[i] = txt2[j];
                    txt2[j] = aux;
                }
            }
        }
        for (int i=0;i<texto2.length();i++){ // processo de comparacao
            if (txt1[i] != txt2[i]){
                return false;
            }
        }
        return true;
    }

    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        String texto1, texto2;
        
        while (true){
            texto1 = sc.next();
            if (texto1.equals("FIM")){
                break;
            }
            sc.next();
            texto2 = sc.next();

            if (texto1.length() != texto2.length()){
                System.out.println("\u004E\u00C3\u004F");
            } else{
                if (isAnagrama(texto1, texto2)){
                    System.out.println("SIM");
                } else {
                    System.out.println("\u004E\u00C3\u004F");
                }
            }
        }
        sc.close();
    }
}
