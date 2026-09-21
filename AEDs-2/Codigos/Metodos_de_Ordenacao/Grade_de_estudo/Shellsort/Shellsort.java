public class Shellsort {
    public static void insercaoPorCor(int[] array, int cor, int h){
        int n = array.length;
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

    public static void shellSort(int[] array){
        int n = array.length;
        int h = 1;
        do {
            h = (h*3) + 1;
        } while (h < n);
        do {
            h/=3;
            for (int cor=0; cor<h; cor++){
                insercaoPorCor(array, cor, h);
            }
        } while (h!=1);
    }

    public static void main (String args[]){
        int[] array = new int[] {12, 4, 8, 2, 14, 17, 6, 18, 10, 16, 15, 5, 13, 9, 1, 11, 7, 3};
        int n = array.length;
        System.out.print ("antes: [");
        for (int i=0; i<n; i++){
            System.out.print(array[i] + " ");
        }
        System.out.print("]\n");

        shellSort(array); // ordenacao

        System.out.print("apos:   [");
        for (int i=0; i<n; i++){
            System.out.print(array[i] + " ");
        }
        System.out.print("]\n");
    }
}
