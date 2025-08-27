package tps.tp1.Q03;

import java.util.*;
import java.nio.charset.StandardCharsets; // para fazer leitura correta com acentuacao

public class tp0103 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);

        while (true) {
            String entrada, saida = "";
            entrada = sc.nextLine();
            if (entrada.equals("FIM")) { // Condicao de parada
                break;
            }
            int tamanho = entrada.length();
            for (int i = 0; i < tamanho; i++) {
                char c = entrada.charAt(i);
                c = (char) (c + 3); // Desloca o caractere 3 posicoes na tabela ASCII
                saida = saida + c; // atribuicao por concatenacao e contrucao de string dinamicamente
            }
            System.out.println(saida);
        }
        sc.close();
    }
}
