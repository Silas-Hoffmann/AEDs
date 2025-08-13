// Lista nao precisa estar ordenada
// Algoritmo de ordenacao da lista

package estudo_java;
import java.util.*;

public class ordenacaoPorSelecao {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in); // abre o scanner
        String string = sc.nextLine(); // le a string
        sc.close(); // fecha o scanner
        char palavra[] = new char[string.length()]; // como a string e imutavel, e necessario criar um array de char
        for (int i=0;i<string.length();i++){
            palavra[i] = string.charAt(i); // preenche o array com os caracteres da string
        }
        int aux = 0; // auxilizar para guardar o indice do menor valor
        char aux2 = ' '; // auxiliar para guardar o menor valor

        // ordenacao por selecao
        for (int i=0; i<string.length()-1; i++){
            aux = i;
            for (int j=i+1;j<string.length();j++){
                if (palavra[aux] >= palavra[j]){ // operacao relevante
                    aux = j;
                }
            }
            aux2 = palavra[i];
            palavra[i] = palavra[aux];
            palavra[aux] = aux2;
        }
        System.out.println(palavra);
    }
    /*
    Exemplo considerando palavra = "efbcda"
     __________________________________________________
    | i=0 | j=1 2 3 4 5 | aux=0 2 5 | palavra = afbcde |
    | i=1 | j=2 3 4 5   | aux=1 2   | palavra = abfcde |
    | i=2 | j=3 4 5     | aux=2 3   | palavra = abcfde |
    | i=3 | j=4 5       | aux=3 4   | palavra = abcdfe |
    | i=4 | j=5         | aux=4     | palavra = abcdef |
    numero de execucoes de ordenacao = 5 + 4 + 3 + 2 + 1 = 15
    numero de execucoes = n*(n-1)/2 sendo n o tamanho da string
    */
}