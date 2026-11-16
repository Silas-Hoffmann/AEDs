import java.util.*;

class Cell {
    private String title;
    private int year;
    private int amount;

    public String getTitle(){
        return this.title;
    }
    
    public int getYear(){
        return this.year;
    }

    public int getAmount(){
        return this.amount;
    }

    public void setCell(String title, int year, int amount){
        this.title = title;
        this.year = year;
        this.amount = amount;
    }
}

public class lab06 {

    public static boolean isBetter(Cell a, Cell b) {
        if (a.getAmount() != b.getAmount()) {
            return a.getAmount() > b.getAmount(); 
        }
        if (a.getYear() != b.getYear()) {
            return a.getYear() < b.getYear(); 
        }
        return a.getTitle().compareTo(b.getTitle()) < 0;
    }

    public static void swap(Cell[] arr, int i, int j){
        Cell temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void reconstruct(Cell[] movies, int tam){
        int i=0;
        int f=1;
        while (f<tam){
            if (f < tam-1 && isBetter(movies[f+1], movies[f])){
                f++;
            }
            if (!isBetter(movies[f], movies[i])) {
                break;
            }
            swap(movies, i, f);
            i = f;
            f = 2 * i + 1;
        }
    }

    public static void construct(Cell[] movies, int i){
        int f = i;
        while (f > 0 && isBetter(movies[f], movies[(f-1)/2])) {
            swap(movies, f, (f-1)/2);
            f = (f-1)/2;
        }
    }

    public static void partialHeapsort(Cell[] movies, int N, int K){
        for (int i=1; i<N; i++){
            construct(movies, i);
        }

        for (int tam = N; tam > N - K; tam--) {
            swap(movies, 0, tam - 1);
            reconstruct(movies, tam - 1);
        }
    }

    public static void show(Cell[] movies, int N, int K){
        for (int i=N-1; i>=N-K; i--) {
            System.out.println(movies[i].getAmount() + " " + movies[i].getYear() + " " + movies[i].getTitle());
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()){
            int N = sc.nextInt();
            int K = sc.nextInt();

            Cell[] movies = new Cell[N];

            for (int i = 0; i < N; i++){
                movies[i] = new Cell();
                int amount = sc.nextInt();
                int year = sc.nextInt();
                String title = sc.nextLine();
                if (title.length() > 0 && title.charAt(0) == ' ') {
                    title = title.substring(1);
                }
                movies[i].setCell(title, year, amount);
            }
            
            partialHeapsort(movies, N, K);
            show(movies, N, K);
        }
        sc.close();
    }
}