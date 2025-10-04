import java.util.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class tp04 {
    static int id;
    static String name;
    static String date;
    static int owners;
    static float price;
    static String languages[];
    static float metacritic;
    static float userScore;
    static int achievements;
    static String publishers;
    static String developers;
    static String categories[];
    static String genres[];
    static String tags[];
    static String filePath = "tps/tp4/tmp/games.csv";
    public static int[] ids = new int[3000];

    public static void QuickStort(int esq, int dir) {

    }

    public static boolean findGameById(int gameid) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String linha;

            // Lê o cabecalho
            reader.readLine();

            // Lê cada linha do CSV
            while ((linha = reader.readLine()) != null) {
                String[] campos = linha.split("##");

                // Garante que a linha tem ao menos 1 campo
                if (campos.length > 0) {
                    id = Integer.parseInt(campos[0].trim());

                    if (id == gameid) {
                        /*------------Debug------------
                        name = campos[1].trim();
                        date = campos[2].trim();
                        owners = Integer.parseInt(campos[3].trim());
                        price = Float.parseFloat(campos[4].trim());
                        languages = campos[5].split(",");
                        metacritic = Float.parseFloat(campos[6].trim());
                        userScore = Float.parseFloat(campos[7].trim());
                        achievements = Integer.parseInt(campos[8].trim());
                        publishers = campos[9].trim();
                        developers = campos[10].trim();
                        categories = campos[11].split(",");
                        genres = campos[12].split(",");
                        tags = campos[13].split(",");
                        System.out.println("ID: " + id);
                        System.out.println("Name: " + name);
                        System.out.println("Release date: " + date);
                        System.out.println("Estimated owners: " + owners);
                        System.out.println("Price: " + price);
                        System.out.println("Supported languages: " + Arrays.toString(languages));
                        System.out.println("Metacritic score: " + metacritic);
                        System.out.println("User score: " + userScore);
                        System.out.println("Achievements: " + achievements);
                        System.out.println("Publishers: " + publishers);
                        System.out.println("Developers: " + developers);
                        System.out.println("Categories: " + Arrays.toString(categories));
                        System.out.println("Genres: " + Arrays.toString(genres));
                        System.out.println("Tags: " + Arrays.toString(tags));
                        */
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int index = 0;

        while (true) {
            if (index >= 3) { // Limita a 3 entradas para teste
                break;
            }
            System.out.print("digite o id do jogo: ");
            int gameid = sc.nextInt();

            if (findGameById(gameid)) {
                System.out.println("Jogo encontrado!");
                ids[index] = gameid;
                index++;
            } else {
                System.out.println("Jogo nao encontrado!");
            }
        }

        sc.close();
    }
}