// Lista precisa estar ordenada

package estudo_java;

public class pesquisaBinaria {
    public static void main(String args[]){
        int array [] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int valor = 5; // Valor a ser pesquisado
        boolean resp = false;
        int esquerda = 0, direita = array.length - 1, meio;
        while (esquerda <= direita) {
            meio = (esquerda + direita) / 2;
            if (array[meio] == valor) { // Operacao relevante
                resp = true;
                break;
            } else if (array[meio] < valor) {
                esquerda = meio + 1;
            } else {
                direita = meio - 1;
            }
        }
        if (resp) {
            System.out.println("Valor" + valor + "encontrado no array: " );
        } else {
            System.out.println("Valor" + valor + "nao encontrado no array: ");
        }
    }
}
