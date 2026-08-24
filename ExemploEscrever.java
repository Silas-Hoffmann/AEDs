import java.util.Scanner;

class ExemploEscrever{
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um numero: ");
        int num1 = sc.nextInt();
        System.out.print("Digite outro numero: ");
        int num2 = sc.nextInt();
        int soma = num1 + num2;
        System.out.println("A soma de " + num1 + " com " + num2 + " é = " + soma);
        sc.close();
    }
}