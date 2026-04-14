import java.util.*;

public class tp01q01 {
    public static String cifraCesar(char [] linha){
        for (int i = 0; i < linha.length; i++) {
            linha[i] += 3;
        }
        return new String(linha);
    }

    public static void main (String [] args){
        Scanner sc = new Scanner (System.in);

        while (sc.hasNextLine()){
            String entrada = sc.nextLine();
            if (entrada.equals("FIM")) {
                break;
            }
            char [] linha = entrada.toCharArray();
            linha = cifraCesar(linha).toCharArray();
            System.out.println(linha);
        }

        sc.close();
    }
}
