import java.util.*;
import java.io.*;
import java.text.SimpleDateFormat;

class Game {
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

    public int getOwners() {
        return owners;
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
        }
    }
}

class NoInner {
    public Game elemento;
    public NoInner esq, dir;

    public NoInner(Game elemento) {
        this.elemento = elemento;
        this.esq = null;
        this.dir = null;
    }
}

class ArvoreBinariaInner {
    private NoInner raiz;

    public ArvoreBinariaInner() {
        raiz = null;
    }

    public void inserir(Game x) throws Exception {
        raiz = inserir(x, raiz);
    }

    private NoInner inserir(Game x, NoInner i) throws Exception {
        if (i == null) {
            i = new NoInner(x);
        } else if (x.getName().compareTo(i.elemento.getName()) < 0) {
            i.esq = inserir(x, i.esq);
        } else if (x.getName().compareTo(i.elemento.getName()) > 0) {
            i.dir = inserir(x, i.dir);
        } else {
            throw new Exception("Elemento existente");
        }
        return i;
    }

    public boolean pesquisar(String nome) {
        return pesquisar(nome, raiz);
    }

    private boolean pesquisar(String nome, NoInner i) {
        if (i == null) {
            return false;
        }

        int comp = nome.compareTo(i.elemento.getName());

        if (comp == 0) {
            System.out.print(" SIM");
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

class NoExterno {
    public int key;
    public ArvoreBinariaInner innerTree;
    public NoExterno esq, dir;

    public NoExterno(int key) {
        this.key = key;
        this.innerTree = new ArvoreBinariaInner();
        this.esq = null;
        this.dir = null;
    }
}

class ArvoreDeArvores {
    private NoExterno raiz;
    public int comparacoes;

    public ArvoreDeArvores() {
        raiz = null;
        comparacoes = 0;
    }

    public void inserirOuter(int key) throws Exception {
        raiz = inserirOuter(key, raiz);
    }

    private NoExterno inserirOuter(int key, NoExterno i) throws Exception {
        if (i == null) {
            i = new NoExterno(key);
        } else if (key < i.key) {
            i.esq = inserirOuter(key, i.esq);
        } else if (key > i.key) {
            i.dir = inserirOuter(key, i.dir);
        }
        return i;
    }

    public void inserir(Game x) throws Exception {
        int key = x.getOwners() % 15;
        NoExterno noAlvo = pesquisarNoExterno(key, raiz);
        if (noAlvo != null) {
            noAlvo.innerTree.inserir(x);
        }
    }

    private NoExterno pesquisarNoExterno(int key, NoExterno i) {
        if (i == null)
            return null;
        if (key == i.key)
            return i;
        if (key < i.key)
            return pesquisarNoExterno(key, i.esq);
        return pesquisarNoExterno(key, i.dir);
    }

    public boolean pesquisar(String nome) {
        System.out.print("=> " + nome + " => raiz");
        boolean encontrou = pesquisar(nome, raiz);

        if (encontrou) {
            System.out.println();
        } else {
            System.out.println(" NAO");
        }
        return encontrou;
    }

    private boolean pesquisar(String nome, NoExterno i) {
        if (i == null)
            return false;
        if (i.innerTree.pesquisar(nome)) {
            return true;
        }
        comparacoes++;
        System.out.print(" ESQ");
        if (pesquisar(nome, i.esq))
            return true;
        System.out.print(" DIR");
        if (pesquisar(nome, i.dir))
            return true;

        return false;
    }
}

// Classe Principal
public class q02 {

    static final String FILE_PATH = "tps/tp7/Q02/tmp/games.csv";

    static ArrayList<Game> listaCompleta = new ArrayList<>();

    public static void lerDados() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String linha = br.readLine(); // Pula cabecalho
            while ((linha = br.readLine()) != null) {
                Game jogo = new Game();
                jogo.lerLinha(linha);
                listaCompleta.add(jogo);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Game buscarId(int id) {
        for (Game g : listaCompleta) {
            if (g.getAppId() == id) {
                return g;
            }
        }
        return null;
    }

    public static void criarLog(long tempo, int comparacoes) {
        String nomeArquivo = "881336_arvoreArvore.txt";
        try (FileWriter writer = new FileWriter(nomeArquivo)) {
            writer.write("881336\t" + tempo + "\t" + comparacoes);
        } catch (IOException e) {
            System.out.println("Erro ao criar log");
        }
    }

    public static void main(String[] args) throws Exception {
        long inicio = System.currentTimeMillis();

        lerDados();

        ArvoreDeArvores arvoreDeArvores = new ArvoreDeArvores();

        int[] chavesOuter = { 7, 3, 11, 1, 5, 9, 13, 0, 2, 4, 6, 8, 10, 12, 14 };
        for (int chave : chavesOuter) {
            arvoreDeArvores.inserirOuter(chave);
        }

        Scanner sc = new Scanner(System.in);
        String entrada;

        while (sc.hasNext()) {
            entrada = sc.nextLine();
            if (entrada.equals("FIM"))
                break;

            try {
                int id = Integer.parseInt(entrada);
                Game jogo = buscarId(id);
                if (jogo != null) {
                    try {
                        arvoreDeArvores.inserir(jogo);
                    } catch (Exception e) {
                    }
                }
            } catch (NumberFormatException e) {
            }
        }

        while (sc.hasNext()) {
            entrada = sc.nextLine();
            if (entrada.equals("FIM"))
                break;

            arvoreDeArvores.pesquisar(entrada);
        }

        long fim = System.currentTimeMillis();
        criarLog(fim - inicio, arvoreDeArvores.comparacoes);

        sc.close();
    }
}