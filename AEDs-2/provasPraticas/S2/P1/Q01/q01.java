import java.util.*;

public class q01{
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        int [] entradas = new int [10];
        int [] saidas = new int [10];
        int quantidade = sc.nextInt();
        int erro = 0;
        int finalE=0;
        while (sc.hasNextInt()){
            for (int i=0;i<quantidade;i++){ // listagem de entradas e saidas
                int e = sc.nextInt();
                int s = sc.nextInt();
                if (i==0){ // estacionamento vazio
                    entradas[i] = e;
                    saidas[i] = s; 
                    finalE = 1;
                    System.out.println("estacionou");
                } else { // estacionamento com carro
                    if (finalE>10){ // estacionamento cheio
                        erro = 1;
                        System.out.println("nao estacionou");
                    } else {
                        if (e>saidas[finalE-1]){ // se o anterior ja saiu, substitui
                            entradas[finalE] = e;
                            saidas[finalE] = s;
                            finalE+=1;
                            System.out.println("estacionou");
                        } else { // anterior nao saiu
                            if (s>saidas[finalE-1]){ // se sair depois do anterior sair
                                erro = 1;
                                System.out.println("nao estacionou");
                            } else { // sai antes do anterior
                                entradas[finalE] = e;
                                saidas[finalE] = s;
                                finalE+=1;
                                System.out.println("estacionou");
                            }
                        }
                    }
                }
            }
            if (erro == 1){
                System.out.println("Nao");
            } else {
                System.out.println("Sim");
            }
            erro = 0;
        }
        sc.close();
    }
}