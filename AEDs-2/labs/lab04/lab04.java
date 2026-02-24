package lab04;
import java.util.*;

public class lab04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {
            int participantes = sc.nextInt();
            if (participantes == 0) {
                break;
            }
            int largada[] = new int[participantes];
            int chegada[] = new int[participantes];
            for (int i = 0; i < participantes; i++) {
                largada[i] = sc.nextInt();
            }
            for (int i = 0; i < participantes; i++) {
                chegada[i] = sc.nextInt();
            }
            int ultrapassagens=0;
            for (int i=0; i<participantes; i++){
                while (largada[i] != chegada[i]) {
                    int pos = 0;
                    for (int j = 0; j < participantes; j++) {
                        if (largada[j] == chegada[i]) {
                            pos = j;
                            break;
                        }
                    }
                    int aux = largada[pos];
                    largada[pos] = largada[pos-1];
                    largada[pos-1] = aux;
                    ultrapassagens++;
                }
            }
            System.out.println(ultrapassagens);
        }
        sc.close();
    }
}
