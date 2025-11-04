import java.util.*;
import java.io.*;

public class q01 {
    static int[] id = new int[3000];
    static String[] name = new String[3000];
    static String[] date = new String[3000];
    static int[] owners = new int[3000];
    static float[] price = new float[3000];
    static String[][] languages = new String[3000][];
    static String[] metacritic = new String[3000];
    static String[] userScore = new String[3000];
    static int[] achievements = new int[3000];
    static String[] publishers = new String[3000];
    static String[] developers = new String[3000];
    static String[][] categories = new String[3000][];
    static String[][] genres = new String[3000][];
    static String[][] tags = new String[3000][];
    static String filePath = "tmp/games.csv";
    static int[] arranjoids = new int[200];
    static int arranjoindex = 0;

    public static void inserir(int valor, int posicao) {
        for (int i = arranjoindex; i > posicao; i--) {
            arranjoids[i] = arranjoids[i - 1];
        }
        arranjoids[posicao] = valor;
        arranjoindex++;
    }

    public static void inserirInicio(int valor) {
        for (int i = arranjoindex; i > 0; i--) {
            arranjoids[i] = arranjoids[i - 1];
        }
        arranjoids[0] = valor;
        arranjoindex++;
    }

    public static void inserirFim(int valor) {
        arranjoids[arranjoindex] = valor;
        arranjoindex++;
    }

    public static void remover(int posicao) {
        for (int i = posicao; i < arranjoindex; i++) {
            arranjoids[i] = arranjoids[i + 1];
        }
        arranjoindex--;
    }

    public static void removerInicio() {
        for (int i = 0; i < arranjoindex; i++) {
            arranjoids[i] = arranjoids[i + 1];
        }
        arranjoindex--;
    }

    // le o CSV e formata os dados
    public static int leituraCSV() {
        int index = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String linha;
            br.readLine(); // leitura do cabeçalho

            while ((linha = br.readLine()) != null) {

                // Split respeitando vírgulas dentro de aspas
                String[] campos = linha.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

                id[index] = getCampo(campos, 0).isEmpty() ? 0 : Integer.parseInt(getCampo(campos, 0));
                name[index] = getCampo(campos, 1);
                date[index] = getCampo(campos, 2);
                formateDate(index);
                owners[index] = getCampo(campos, 3).isEmpty() ? 0 : Integer.parseInt(getCampo(campos, 3));

                // Tratamento do preço
                String precoStr = getCampo(campos, 4);
                if (precoStr.equalsIgnoreCase("Free to Play") || precoStr.isEmpty()) {
                    price[index] = 0f;
                } else {
                    price[index] = Float.parseFloat(precoStr);
                }

                String langs = getCampo(campos, 5);
                langs = langs.replaceAll("\\[|\\]|'", "").trim();
                languages[index] = langs.isEmpty() ? new String[0] : langs.split(",\\s*");

                String metaStr = getCampo(campos, 6);
                if (metaStr.equalsIgnoreCase("tbd") || metaStr.equalsIgnoreCase("0") || metaStr.isEmpty()) {
                    metacritic[index] = "0.0";
                } else {
                    metacritic[index] = String.valueOf(Integer.parseInt(metaStr)); // string sem casas decimais
                }

                String userScoreStr = getCampo(campos, 7);
                if (userScoreStr.equalsIgnoreCase("tbd") || userScoreStr.equalsIgnoreCase("0")
                        || userScoreStr.isEmpty()) {
                    userScore[index] = "0.0";
                } else {
                    userScore[index] = String.valueOf(Integer.parseInt(userScoreStr)); // string sem casas decimais
                }

                achievements[index] = getCampo(campos, 8).isEmpty() ? 0 : Integer.parseInt(getCampo(campos, 8));

                String publ = getCampo(campos, 9); // pega o campo raw
                publ = publ.replaceAll("^\"|\"$", ""); // remove aspas
                publ = publ.replaceAll(",\\s*", ", "); // virgula + espaço
                publishers[index] = publ;

                String devs = getCampo(campos, 10); // pega o campo raw
                devs = devs.replaceAll("^\"|\"$", ""); // remove aspas
                devs = devs.replaceAll(",\\s*", ", "); // virgula + espaço
                developers[index] = devs;

                String cats = getCampo(campos, 11);
                categories[index] = cats.isEmpty() ? new String[0] : cats.split(",");

                String gens = getCampo(campos, 12);
                genres[index] = gens.isEmpty() ? new String[0] : gens.split(",");

                String tgs = getCampo(campos, 13);
                tags[index] = tgs.isEmpty() ? new String[0] : tgs.split(",");

                index++;
            }

            // Ordena pelo ID
            QuickSort(0, index - 1);

        } catch (IOException e) {
            e.printStackTrace();
        }
        return index;
    }

    // formata a data
    public static void formateDate(int index) {
        if (index < 0 || index >= date.length) {
            System.out.println("Index invalido.");
            return;
        }
        if (date[index] == null || date[index].isEmpty()) {
            date[index] = "00/00/0000"; // default se data vazia
            return;
        }

        String[] parts = date[index].split(" ");

        if (parts.length < 3) {
            date[index] = "00/00/0000"; // default se formato inesperado
            return;
        }

        int ano;
        String mes = "";
        int dia;

        mes = switch (parts[0]) {
            case "Jan" -> "01";
            case "Feb" -> "02";
            case "Mar" -> "03";
            case "Apr" -> "04";
            case "May" -> "05";
            case "Jun" -> "06";
            case "Jul" -> "07";
            case "Aug" -> "08";
            case "Sep" -> "09";
            case "Oct" -> "10";
            case "Nov" -> "11";
            case "Dec" -> "12";
            case "jan." -> "01";
            case "feb." -> "02";
            case "mar." -> "03";
            case "apr." -> "04";
            case "may." -> "05";
            case "jun." -> "06";
            case "jul." -> "07";
            case "aug." -> "08";
            case "sep." -> "09";
            case "oct." -> "10";
            case "nov." -> "11";
            case "dec." -> "12";
            default -> "00";
        };

        dia = Integer.parseInt(parts[1].replace(",", ""));
        ano = Integer.parseInt(parts[2]);
        date[index] = String.format("%02d/%02d/%04d", dia, Integer.parseInt(mes), ano);
    }

    // ordena os dados do csv
    public static void QuickSort(int esquerda, int direita) {
        int i = esquerda, j = direita;
        int pivo = id[(esquerda + direita) / 2];

        while (i <= j) {
            while (id[i] < pivo) {
                i++;
            }
            while (id[j] > pivo) {
                j--;
            }
            if (i <= j) {
                // Troca os elementos
                int tempId = id[i];
                String tempName = name[i];
                String tempDate = date[i];
                int tempOwners = owners[i];
                float tempPrice = price[i];
                String[] tempLanguages = languages[i];
                String tempMetacritic = metacritic[i];
                String tempUserScore = userScore[i];
                int tempAchievements = achievements[i];
                String tempPublishers = publishers[i];
                String tempDevelopers = developers[i];
                String[] tempCategories = categories[i];
                String[] tempGenres = genres[i];
                String[] tempTags = tags[i];

                id[i] = id[j];
                name[i] = name[j];
                date[i] = date[j];
                owners[i] = owners[j];
                price[i] = price[j];
                languages[i] = languages[j];
                metacritic[i] = metacritic[j];
                userScore[i] = userScore[j];
                achievements[i] = achievements[j];
                publishers[i] = publishers[j];
                developers[i] = developers[j];
                categories[i] = categories[j];
                genres[i] = genres[j];
                tags[i] = tags[j];

                id[j] = tempId;
                name[j] = tempName;
                date[j] = tempDate;
                owners[j] = tempOwners;
                price[j] = tempPrice;
                languages[j] = tempLanguages;
                metacritic[j] = tempMetacritic;
                userScore[j] = tempUserScore;
                achievements[j] = tempAchievements;
                publishers[j] = tempPublishers;
                developers[j] = tempDevelopers;
                categories[j] = tempCategories;
                genres[j] = tempGenres;
                tags[j] = tempTags;

                i++;
                j--;
            }
        }

        if (esquerda < j) {
            QuickSort(esquerda, j);
        }
        if (i < direita) {
            QuickSort(i, direita);
        }
    }

    // pesquisa o id nos dados do csv
    public static void pesquisaBinaria(int valor, int index, char tipo) {
        boolean resposta = false;
        int esquerda = 0, direita = index - 1, meio = 0;
        while (esquerda <= direita) {
            meio = (esquerda + direita) / 2;
            if (id[meio] == valor) { // Operacao relevante
                resposta = true;
                break;
            } else if (id[meio] < valor) {
                esquerda = meio + 1;
            } else {
                direita = meio - 1;
            }
        }
        if (resposta) {
            if (tipo == 'F') {
                System.out.print(id[meio] + " ## " + name[meio] + " ## " + date[meio] + " ## " + owners[meio] + " ## " +
                        String.format("%.2f", price[meio]) + " ## " + Arrays.toString(languages[meio]) + " ## " +
                        metacritic[meio] + " ## " + userScore[meio] + " ## " + achievements[meio] + " ## [" +
                        publishers[meio] + "] ## [" + developers[meio] + "] ## " + Arrays.toString(categories[meio])
                        + " ## " +
                        Arrays.toString(genres[meio]) + " ## " + Arrays.toString(tags[meio]) + " ##\n");
            } else if (tipo == 'R') {
                System.out.println("(R) " + name[meio]);
            }
        } else {
            System.out.println("Nao encontrado");
        }
    }

    // corrige separacoes no csv (apenas para formatacao de dados)
    static String getCampo(String[] campos, int i) {
        if (i < campos.length) {
            return campos[i].trim().replaceAll("^\"|\"$", ""); // remove aspas extras
        }
        return ""; // default se não existir
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int index = leituraCSV(); // quantidade de jogos lidos
        String input;

        // leitura dos IDs do arranjo principal
        while (!(input = sc.nextLine()).equalsIgnoreCase("FIM")) {
            try {
                arranjoids[arranjoindex] = Integer.parseInt(input);
                arranjoindex++;
            } catch (NumberFormatException e) {
                break;
            }
        }
        int quantidade = sc.nextInt();
        int valor;
        for (int j = 0; j < quantidade; j++) {
            char acao[] = new char[2];
            String comando = sc.next();
            acao[0] = comando.charAt(0);
            acao[1] = comando.length() > 1 ? comando.charAt(1) : ' ';
            if (acao[0] == 'I') {
                if (acao[1] == 'I') { // inserir no inicio
                    valor = sc.nextInt();
                    inserirInicio(valor);
                } else if (acao[1] == '*') { // inserir
                    int posicao = sc.nextInt();
                    valor = sc.nextInt();
                    inserir(valor, posicao);
                } else if (acao[1] == 'F') { // inserir no final
                    valor = sc.nextInt();
                    inserirFim(valor);
                }
            } else if (acao[0] == 'R') {
                if (acao[1] == 'I') { // remover no inicio
                    pesquisaBinaria(arranjoids[0], index, 'R');
                    removerInicio();
                } else if (acao[1] == '*') { // remover
                    int posicao = sc.nextInt();
                    pesquisaBinaria(arranjoids[posicao], index, 'R');
                    remover(posicao);
                } else if (acao[1] == 'F') { // remover no final
                    arranjoindex--;
                    pesquisaBinaria(arranjoids[arranjoindex], index, 'R');
                }
            }
        }

        for (int i = 0; i < arranjoindex; i++) {
            System.out.print("[" + i + "] => ");
            pesquisaBinaria(arranjoids[i], index, 'F');
        }
        sc.close();
    }
}