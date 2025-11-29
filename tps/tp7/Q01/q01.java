package tps.tp7.Q01;

import java.util.*;
import java.io.*;
import java.text.SimpleDateFormat;

class Game { // Armazenamento dos jogos
    private int app_id;
    private String name;
    private Date data;
    private int owners;
    private float price;
    private String languages;
    private int metacritic;
    private int score;
    private int achievements;
    private String publishers;
    private String developers;
    private String categories;
    private String genres;
    private String tags;

    public Game() {
    }

    public int getAppId() {
        return app_id;
    }

    public String getName() {
        return name;
    }

    public void lerLinha(String linha) {
        String[] campos = linha.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

        try {
            this.app_id = Integer.parseInt(campos[0]);

            this.name = campos[1];

            SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.US);
            try {
                String dateStr = campos[2].replace("\"", "");
                if (dateStr.length() > 3) {
                    this.data = sdf.parse(dateStr);
                } else {
                    this.data = null;
                }
            } catch (Exception e) {
                this.data = null;
            }

            this.owners = Integer.parseInt(campos[3]);

            this.price = Float.parseFloat(campos[4]);

            this.languages = campos[5];

            this.metacritic = Integer.parseInt(campos[6]);

            this.score = Integer.parseInt(campos[7]);

            this.achievements = Integer.parseInt(campos[8]);

            this.publishers = campos[9];

            this.developers = campos[10];

            this.categories = campos[11];

            this.genres = campos[12];

            this.tags = campos.length > 13 ? campos[13] : "";

        } catch (Exception e) {
            System.err.println("Erro ao ler linha: " + linha);
        }
    }
}

class No {
    public Game elemento;
    public No esq, dir;

    public No(Game elemento) {
        this(elemento, null, null);
    }

    public No(Game elemento, No esq, No dir) {
        this.elemento = elemento;
        this.esq = esq;
        this.dir = dir;
    }
}

class ArvoreBinaria {
    private No raiz;
    public int comparacoes;

    public ArvoreBinaria() {
        raiz = null;
        comparacoes = 0;
    }

    public void inserir(Game x) throws Exception {
        raiz = inserir(x, raiz);
    }

    private No inserir(Game x, No i) throws Exception {
        if (i == null) {
            i = new No(x);
        } else if (x.getName().compareTo(i.elemento.getName()) < 0) {
            i.esq = inserir(x, i.esq);
        } else if (x.getName().compareTo(i.elemento.getName()) > 0) {
            i.dir = inserir(x, i.dir);
        } else {
            throw new Exception("Erro: Elemento nao encontrado");
        }
        return i;
    }

    public boolean pesquisar(String nome) {
        System.out.print(nome + ": =>raiz ");
        return pesquisar(nome, raiz);
    }

    private boolean pesquisar(String nome, No i) {
        if (i == null) {
            System.out.println(" NAO");
            return false;
        }

        int comp = nome.compareTo(i.elemento.getName());
        comparacoes++;

        if (comp == 0) {
            System.out.println(" SIM");
            return true;
        } else if (comp < 0) {
            System.out.print(" esq");
            return pesquisar(nome, i.esq);
        } else {
            System.out.print(" dir");
            return pesquisar(nome, i.dir);
        }
    }
}

// Classe principal
public class q01 {
    static final String FILE_PATH = "tps/tp7/Q01/tmp/games.csv"; // alterar antes de enviar

    // Lista auxiliar para carregar o CSV e buscar por ID rapidamente
    static ArrayList<Game> listaCompleta = new ArrayList<>();

    // ler CSV
    public static void lerDados() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String linha = br.readLine(); // ignora cabecalho
            while ((linha = br.readLine()) != null) {
                Game jogo = new Game();
                jogo.lerLinha(linha);
                listaCompleta.add(jogo);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Busca linear pelo ID
    public static Game buscarId(int id) {
        for (Game g : listaCompleta) {
            if (g.getAppId() == id) {
                return g;
            }
        }
        return null;
    }

    // arquivo de log
    public static void criarLog(long tempo, int comparacoes) {
        String nomeArquivo = "881336_arvoreBinaria.txt";
        try (FileWriter writer = new FileWriter(nomeArquivo)) {
            writer.write("881336\t" + tempo + "\t" + comparacoes);
        } catch (IOException e) {
            System.out.println("Erro ao criar log");
        }
    }

    public static void main(String[] args) {
        long inicio = System.currentTimeMillis();

        // ler CSV
        lerDados();

        ArvoreBinaria arvore = new ArvoreBinaria();
        Scanner sc = new Scanner(System.in);
        String entrada;

        // ler Ids para a arvore
        while (sc.hasNext()) {
            entrada = sc.nextLine();
            if (entrada.equals("FIM")) {
                break;
            }

            try {
                int id = Integer.parseInt(entrada);
                Game jogo = buscarId(id);
                if (jogo != null) {
                    try {
                        arvore.inserir(jogo);
                    } catch (Exception e) {
                    }
                }
            } catch (NumberFormatException e) {
            }
        }

        // ler nomes para pesquisa
        while (sc.hasNext()) {
            entrada = sc.nextLine();
            if (entrada.equals("FIM"))
                break;

            // pesquisa os nomes
            arvore.pesquisar(entrada);
        }

        long fim = System.currentTimeMillis();
        criarLog(fim - inicio, arvore.comparacoes);

        sc.close();
    }
}
