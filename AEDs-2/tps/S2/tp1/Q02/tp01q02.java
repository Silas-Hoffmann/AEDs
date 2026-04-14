import java.util.*;

public class tp01q02 {
    public static String Aleatoria(String texto, Random gera) {
        char letra1 = (char) ('a' + (Math.abs(gera.nextInt()) % 26));
        char letra2 = (char) ('a' + (Math.abs(gera.nextInt()) % 26));
        
        String res = texto.replace(letra1, letra2);
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random gera = new Random();
        gera.setSeed(4);
        
        while (sc.hasNextLine()) {
            String entrada = sc.nextLine();
            if (entrada.equals("FIM")) {
                break;
            }
            
            String saida = Aleatoria(entrada, gera);
            System.out.println(saida);
        }
        sc.close();
    }
}
