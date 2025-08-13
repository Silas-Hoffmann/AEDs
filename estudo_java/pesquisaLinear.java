// Tambem conhecido como pesquisa sequencial
// Lista nao precisa estar ordenada

package estudo_java;

public class pesquisaLinear {
    public static void main(String args[]){
        int array [] = {1, 3, 8, 4, 6, 5, 10, 7, 9, 2};
        int valor = 5; // Valor a ser pesquisado
        boolean resp = false;

        for (int i=0; i<10; i++){
            if (array[i] == valor){ // Operacao relevante
                resp = true;
                break;
            }
        }
        if (resp){
            System.out.println("Valor encontrado!");
        } else {
            System.out.println("Valor nao encontrado!");
        }
    }
}
