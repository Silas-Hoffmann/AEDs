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

    public Game() {}

    public int getAppId() { return app_id; }
    public String getName() { return name; }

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

class No {
    public Game elemento;
    public No esq, dir;
    public boolean cor; 

    public No(Game elemento) {
        this(elemento, null, null, true);
    }

    public No(Game elemento, No esq, No dir, boolean cor) {
        this.elemento = elemento;
        this.esq = esq;
        this.dir = dir;
        this.cor = cor;
    }
}

class Alvinegra {
    private No raiz;
    public int comparacoes;
    
    private static final boolean VERMELHO = true;
    private static final boolean PRETO = false;

    public Alvinegra() {
        raiz = null;
        comparacoes = 0;
    }

    private boolean isVermelho(No x) {
        if (x == null) return false;
        return x.cor == VERMELHO;
    }

    private No rotacionarEsquerda(No h) {
        No x = h.dir;
        h.dir = x.esq;
        x.esq = h;
        x.cor = h.cor;
        h.cor = VERMELHO;
        return x;
    }

    private No rotacionarDireita(No h) {
        No x = h.esq;
        h.esq = x.dir;
        x.dir = h;
        x.cor = h.cor;
        h.cor = VERMELHO;
        return x;
    }

    private void inverterCores(No h) {
        h.cor = !h.cor;
        if (h.esq != null) h.esq.cor = !h.esq.cor;
        if (h.dir != null) h.dir.cor = !h.dir.cor;
    }

    public void inserir(Game x) throws Exception {
        raiz = inserir(x, raiz);
        raiz.cor = PRETO; 
    }

    private No inserir(Game x, No h) throws Exception {
        if (h == null) {
            return new No(x);
        }

        if (isVermelho(h.esq) && isVermelho(h.dir)) {
            inverterCores(h);
        }

        int comp = x.getName().compareTo(h.elemento.getName());

        if (comp < 0) {
            h.esq = inserir(x, h.esq);
        } else if (comp > 0) {
            h.dir = inserir(x, h.dir);
        } else {
            throw new Exception("Elemento existente");
        }

        if (isVermelho(h.dir) && !isVermelho(h.esq)) {
            h = rotacionarEsquerda(h);
        }

        if (isVermelho(h.esq) && isVermelho(h.esq.esq)) {
            h = rotacionarDireita(h);
        }

        return h;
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

public class q04 {
    
    static final String FILE_PATH = "/tmp/games.csv"; 

    static ArrayList<Game> listaCompleta = new ArrayList<>();

    public static void carregarDados() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String linha = br.readLine(); 
            while ((linha = br.readLine()) != null) {
                Game jogo = new Game();
                jogo.lerLinha(linha);
                listaCompleta.add(jogo);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Game buscarPorID(int id) {
        for (Game g : listaCompleta) {
            if (g.getAppId() == id) {
                return g;
            }
        }
        return null;
    }

    public static void criarLog(long tempo, int comparacoes) {
        String nomeArquivo = "881336_avinegra.txt"; 
        try (FileWriter writer = new FileWriter(nomeArquivo)) {
            writer.write("881336\t" + tempo + "\t" + comparacoes);
        } catch (IOException e) {
            System.out.println("Erro ao criar log");
        }
    }

    public static void main(String[] args) {
        long inicio = System.currentTimeMillis();
        
        carregarDados();

        Alvinegra arvore = new Alvinegra();
        Scanner sc = new Scanner(System.in);
        String entrada;

        while (sc.hasNext()) {
            entrada = sc.nextLine();
            if (entrada.equals("FIM")) break;

            try {
                int id = Integer.parseInt(entrada);
                Game jogo = buscarPorID(id);
                if (jogo != null) {
                    try {
                        arvore.inserir(jogo);
                    } catch (Exception e) {
                    }
                }
            } catch (NumberFormatException e) {
            }
        }

        while (sc.hasNext()) {
            entrada = sc.nextLine();
            if (entrada.equals("FIM")) break;

            arvore.pesquisar(entrada);
        }

        long fim = System.currentTimeMillis();
        criarLog(fim - inicio, arvore.comparacoes);
        
        sc.close();
    }
}