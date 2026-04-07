package tps.tp1.Q04;

import java.util.*;

public class tp0104 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        rand.setSeed(4);

        char letra1, letra2;

        while (true) {
            letra1 = (char) (rand.nextInt(26) + 'a');
            letra2 = (char) (rand.nextInt(26) + 'a');

            String entrada = sc.nextLine();
            if (entrada.equals("FIM")) {
                break;
            } else {
                String saida = "";
                for (int i = 0; i < entrada.length(); i++) {
                    if (entrada.charAt(i) == letra1) {
                        saida = saida + letra2;
                    } else {
                        saida = saida + entrada.charAt(i);
                    }
                }
                System.out.println(saida);
            }

        }
        sc.close();
    }
}
