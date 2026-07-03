package Shellsort;
public class Shellsort {
    static int array[] = new int[] {12, 4, 8, 2, 14, 17, 6, 18, 10, 16, 15, 5, 13, 9, 1, 11, 7, 3};
    static int n = array.length;

    /**/
    public static void insercao(){
        for (int i=1; i<n; i+=1){
            int tmp = array[i];
            int j = i-1;
            while ((j>=0) && (array[j]>tmp)) {
                array[j-1] = array[j];
                j-=1;
            }
            array[j+1]=tmp;
        }
    }
    

    public static void insercaoPorCor(int cor, int h){
        for (int i = (h + cor); i<n; i+=h){
            int tmp = array[i];
            int j = i-h;
            while ((j>=0) && (array[j]>tmp)) {
                array[j + h] = array[j];
                j-=h;
            }
            array[j+h]=tmp;
        }
    }

    public static void shellSort(){
        int cont = 1;
        int h = 1;
        do {
            h = (h*3) + 1;
        } while (h < n);
        do {
            h/=3;
            for (int cor=0; cor<h; cor++){
                insercaoPorCor(cor,h);
                System.out.print ("ord " + cont + ": [");
                for (int k=0; k<n;k++){
                    System.out.print(array[k] + " ");
                }
                System.out.print("]\n");
                cont++;
            }
        } while (h!=1);
    }

    public static void main (String args[]){
        System.out.print ("antes: [");
        for (int i=0; i<n; i++){
            System.out.print(array[i] + " ");
        }
        System.out.print("]\n");

        shellSort(); // ordenacao

        System.out.print("apos:   [");
        for (int i=0; i<n; i++){
            System.out.print(array[i] + " ");
        }
        System.out.print("]\n");
    }
}
