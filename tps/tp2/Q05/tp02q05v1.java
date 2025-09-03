package tps.tp2.Q05;
import java.util.*;

/* 
esse metodo faz a ordenacao da string 2, de acordo com a string 1 e
faz a comparacao. Pode gerar erros, entao e recomendado fazer a
ordenacao das duas strings e depois comparar
*/

public class tp02q05v1 {

    public static boolean isAnagrama(String texto1, String texto2){
        // Strings sao imutaveis, entao precisamos converter para array
        char[] txt1 = texto1.toCharArray();
        char[] txt2 = texto2.toCharArray();

        for (int i=0;i<texto1.length();i++){ // tratamento de maiusculas
            if (txt1[i] >= 'A' && txt1[i] <= 'Z'){
                txt1[i] = (char) (txt1[i] + 32);
            }
        }
        for (int i=0;i<texto2.length();i++){ // tratamento de maiusculas
            if (txt2[i] >= 'A' && txt2[i] <= 'Z'){
                txt2[i] = (char) (txt2[i] + 32);
            }
        }

        char aux;
        for(int i=0;i<texto1.length();i++){
            for (int j=i;j<texto2.length();j++){
                if (txt1[i] == txt2[j] && i!=j){
                    aux = txt2[i];
                    txt2[i] = txt2[j];
                    txt2[j] = aux;
                    j = texto2.length();
                }
            }
        }
        for (int i=0;i<texto2.length();i++){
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

            if (isAnagrama(texto1, texto2)){
                System.out.println("SIM");
            } else {
                System.out.println("\u004E\u00C3\u004F");
            }
        }
        sc.close();
    }
}
