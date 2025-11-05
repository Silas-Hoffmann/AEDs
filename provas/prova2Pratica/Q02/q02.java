import java.util.*;

public class q02 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
            int alunos = sc.nextInt();
            int[] arranjo = new int[alunos];
            int maiorMedia=0;
            int maiorMediaAlunos=-1;
            for (int i=0; i<alunos;i++){ // leitura e calculo das somas
                int qntNotas = sc.nextInt();
                arranjo[i] = 0;
                for (int j=0;j<qntNotas;j++){
                    arranjo[i] += sc.nextInt();
                }
                if (maiorMedia < (arranjo[i]/qntNotas)){ // consegue a maior media
                    maiorMedia = arranjo[i]/qntNotas;
                    maiorMediaAlunos = i;
                }
            }

            int numeroTrocas=0;
            for (int i=0; i<alunos-1;i++){ // ordenacao da fila
                for  (int j=i+1;j<alunos;j++){
                    if (arranjo[j] > arranjo[i]){
                        int aux = arranjo[j];
                        arranjo[j]=arranjo[i];
                        arranjo[i]=aux;
                        numeroTrocas+=1;
                    }
                }
            }
        System.out.println(numeroTrocas);
        System.out.println(maiorMediaAlunos);

        for (int i=0; i<alunos;i++) {
            System.out.print(" " + arranjo[i]);
        }
        sc.close();
    }
}