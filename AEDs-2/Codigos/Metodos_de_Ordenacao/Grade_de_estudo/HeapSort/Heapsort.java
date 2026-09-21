import java.util.*;

public class Heapsort {
    static int[] arranjo = new int[] {9, 8, 3, 7, 6, 1, 2, 5, 4, 0, 31};
    static int tam = 11;

    // ----------------------------------------
    // funcoes auxiliares (nomes descritivos)
    public static boolean hasFilhos(int i){
        return (2*i + 1 < tam);
    }

    public static int getMaiorFilho(int i){
        int esq = 2*i + 1;
        int dir = 2*i + 2;
        if (dir >= tam || arranjo[esq] > arranjo[dir])
            return esq;
        else
            return dir;
    }

    public static void swap(int i, int j){
        int tmp = arranjo[i];
        arranjo[i] = arranjo[j];
        arranjo[j] = tmp;
    }
    // ----------------------------------------

    // sobe um elemento (sift-up) a partir de pos
    public static void construir(int pos){
        int i = pos;
        while (i > 0 && arranjo[i] > arranjo[(i-1)/2]) {
            swap(i, (i-1)/2);
            i = (i-1)/2;
        }
    }

    // desce um elemento (sift-down) a partir da raiz
    public static void reconstruir(){
        int i = 0;
        while (hasFilhos(i)) {
            int filho = getMaiorFilho(i);
            if (arranjo[i] < arranjo[filho]) {
                swap(i, filho);
                i = filho;
            } else break;
        }
    }

    // desce um elemento (sift-down) a partir de indice dado
    public static void reconstruirFrom(int i){
        while (2*i + 1 < tam) {
            int esq = 2*i + 1;
            int dir = 2*i + 2;
            int maior = esq;
            if (dir < tam && arranjo[dir] > arranjo[esq]) maior = dir;

            if (arranjo[i] < arranjo[maior]) {
                swap(i, maior);
                i = maior;
            } else break;
        }
    }

    // heapsort
    public static int[] ordenar(int[] arranjo, int tam){
        int[] copia = Arrays.copyOf(arranjo, tam);
        int tamaux = tam;

        // construcao do heap na cópia
        for (int i = 1; i < tamaux; i++){
            int j = i;
            while (j > 0 && copia[j] > copia[(j-1)/2]){
                int pai = (j-1)/2;
                int tmp = copia[j];
                copia[j] = copia[pai];
                copia[pai] = tmp;
                j = pai;
            }
        }

        // ordenacao
        while (tamaux > 1){
            int tmp = copia[0];
            copia[0] = copia[tamaux-1];
            copia[tamaux-1] = tmp;
            tamaux--;

            int i = 0;
            while (true){
                int esq = 2*i + 1;
                int dir = 2*i + 2;
                if (esq >= tamaux) break;

                int maior = esq;
                if (dir < tamaux && copia[dir] > copia[esq]) maior = dir;

                if (copia[i] < copia[maior]) {
                    int t = copia[i];
                    copia[i] = copia[maior];
                    copia[maior] = t;
                    i = maior;
                } else break;
            }
        }

        return copia;
    }

    // exibe arvore atual
    public static void exibir() {
        System.out.println("indice : valor");
        for (int i = 0; i < tam; i++) {
            System.out.printf("%6d : %d%n", i, arranjo[i]);
        }
    }

    // remove um elemento por indice 0-based
    public static boolean remover(int idx){
        if (idx < 0 || idx >= tam) return false;

        // caso especial: remover último elemento
        if (idx == tam - 1) {
            tam--;
            return true;
        }
        
        swap(idx, tam - 1);
        tam--;

        if (idx > 0 && arranjo[idx] > arranjo[(idx-1)/2]) {
            construir(idx);       // precisa subir
        } else {
            reconstruirFrom(idx); // precisa descer (ou ja ok)
        }

        return true;
    }

    // exibe ancestrais
    public static void ancestrais(int idx){
        if (idx < 0 || idx >= tam) {
            System.out.println("indice invalido.");
            return;
        }
        int pos = idx + 1; // usar 1-based para facilitar divisao inteira
        while (pos >= 1){
            System.out.print(arranjo[pos-1] + " ");
            pos /= 2;
        }
        System.out.println();
    }

    // ----------------------------------------

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("arranjo inicial:");
        exibir();

        int opc = -1;
        while(opc != 0){
            System.out.println("\nO que deseja realizar?");
            System.out.println("1 - exibir heap");
            System.out.println("2 - adicionar (usa indice 0-based implicitamente)");
            System.out.println("3 - remover (informe indice 0-based)");
            System.out.println("4 - ordenar (sem destruir heap)");
            System.out.println("5 - conferir ancestrais (informe indice 0-based)");
            System.out.println("0 - sair");

            opc = sc.nextInt();

            if (opc == 1){
                exibir();
            }
            else if (opc == 2){
                if (tam >= arranjo.length){
                    System.out.println("heap cheio");
                    continue;
                }
                System.out.print("valor: ");
                int valor = sc.nextInt();
                arranjo[tam] = valor;
                construir(tam);
                tam++;
            }
            else if (opc == 3){
                System.out.print("indice para remocao (0-based): ");
                int idx = sc.nextInt();
                boolean ok = remover(idx);
                if (ok) System.out.println("removido");
                else System.out.println("indice invalido");
            }
            else if (opc == 4){
                int[] ordenado = ordenar(arranjo, tam);
                System.out.print("ordenado: ");
                for (int i = 0; i < tam; i++) {
                    System.out.print(ordenado[i] + " ");
                }
                System.out.println();
            }
            else if (opc == 5){
                System.out.print("indice (0-based): ");
                int idx = sc.nextInt();
                ancestrais(idx);
            }
            else if (opc == 0){
                System.out.println("Encerrando...");
            }
        }

        sc.close();
    }
}
