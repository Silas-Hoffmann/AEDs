package InsertionSort;
public class Insertionsort {
    static int arranjo[] = new int[] {101, 115, 30, 63, 47, 20};
    static int tam = 6;

    public static void insertionSort(){
        for (int i=1; i<tam; i++){
            int tmp = arranjo[i];
            int j = i-1;
            while ((j>=0) && (arranjo[j]>tmp)){ // quando o primeiro for falsa, não executa o segundo
                arranjo[j+1] = arranjo[j];
                j--;
            }
            arranjo[j+1] = tmp;
        }
    }

    public static void main (String args[]){
        System.out.print("antes: ");
        for (int i=0; i<tam; i++){
            System.out.print(arranjo[i] + " ");
        }

        insertionSort();

        System.out.print("\ndepois: ");
        for (int i=0; i<tam; i++){
            System.out.print(arranjo[i] + " ");
        }
    }
}
