import java.util.*;

public class tp01q03 {

    public static boolean EhVogal(char c){
        return c=='a' || c=='A' || c=='e' || c=='E' || c=='i' || c=='I' || c=='o' || c=='O' || c=='u' || c=='U';
    }

    public static boolean EhLetraAscii(char c){
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    public static int SoVogal(char [] linha){
        for (int i=0; i<linha.length; i++){
            if (!EhVogal(linha[i])){
                return 1;
            }
        }
        return 0;
    }

    public static int SoConsoante(char [] linha){
        for (int i=0; i<linha.length; i++){
            if (!EhLetraAscii(linha[i]) || EhVogal(linha[i])){
                return 1;
            }
        }
        return 0;
    }

    public static int SoNumero(char [] linha){
        for (int i=0; i<linha.length; i++){
            if (linha[i] < '0' || linha[i] > '9'){
                return 1;
            }
        }
        return 0;
    }

    public static int SoNumeroReal(char [] linha){
        int descimal = 0;
        for (int i=0; i<linha.length; i++){
            if (linha[i] >= '0' && linha[i] <= '9'){
                continue;
            }

            if ((linha[i] == '.' || linha[i] == ',') && descimal == 0){
                descimal++;
            } else {
                return 1;
            }
        }
        return 0;
    }

    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()){
            String entrada = sc.nextLine();
            if (entrada.equals("FIM")) {
                break;
            }
            char [] linha = entrada.toCharArray();

            int flag = SoVogal(linha);
            if (flag == 0){
                System.out.print("SIM ");
            } else {
                System.out.print("NAO ");
            }

            flag = SoConsoante(linha);
            if (flag == 0){
                System.out.print("SIM ");
            } else {
                System.out.print("NAO ");
            }

            flag = SoNumero(linha);
            if (flag == 0){
                System.out.print("SIM ");
            } else {
                System.out.print("NAO ");
            }

            flag = SoNumeroReal(linha);
            if (flag == 0){
                System.out.print("SIM\n");
            } else {
                System.out.print("NAO\n");
            }
        }
        sc.close();
    }
}