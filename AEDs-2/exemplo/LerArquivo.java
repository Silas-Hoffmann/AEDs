package exemplo;

import java.io.*;

public class LerArquivo {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("exemplo/pub.in"))) {
            String linha;
            while ((linha = br.readLine()) != null) {  // lê até EOF
                System.out.println(linha);
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
}
