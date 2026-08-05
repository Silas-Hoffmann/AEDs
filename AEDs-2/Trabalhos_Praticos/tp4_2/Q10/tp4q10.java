import java.io.File;
import java.io.FileWriter;
import java.util.Locale;
import java.util.Scanner;

class ColecaoRestaurantes {
    private Restaurante[] restaurantes;
    private int tamanho;

    public ColecaoRestaurantes() {}

    public void lerCsv(String path) throws Exception {
        Scanner sc = new Scanner(new File(path));
        if (!sc.hasNextLine()) {
            sc.close();
            this.restaurantes = new Restaurante[0];
            this.tamanho = 0;
            return;
        }
        String linha = sc.nextLine();
        int quantidade = 0;
        while (sc.hasNextLine()) {
            linha = sc.nextLine();
            if (!linha.trim().isEmpty()) {
                quantidade++;
            }
        }
        sc.close();

        this.restaurantes = new Restaurante[quantidade];
        this.tamanho = quantidade;

        sc = new Scanner(new File(path));
        sc.nextLine();
        int i = 0;
        while (sc.hasNextLine()) {
            linha = sc.nextLine();
            if (!linha.trim().isEmpty()) {
                this.restaurantes[i] = Restaurante.parseRestaurante(linha);
                i++;
            }
        }
        sc.close();
    }

    public static ColecaoRestaurantes lerCsv() throws Exception {
        ColecaoRestaurantes colecao = new ColecaoRestaurantes();
        colecao.lerCsv("../tmp/restaurantes.csv");
        return colecao;
    }

    public Restaurante buscarPorId(int id) {
        for (int i = 0; i < tamanho; i++) {
            if (restaurantes[i].getId() == id) {
                return restaurantes[i];
            }
        }
        return null;
    }
}

class Restaurante {
    private int id;
    private String nome;
    private String cidade;
    private int capacidade;
    private double avaliacao;
    private String[] tiposCozinha;
    private String faixaPreco;
    private Hora horarioAbertura;
    private Hora horarioFechamento;
    private Data dataAbertura;
    private boolean aberto;

    public Restaurante(int id, String nome, String cidade, int capacidade, double avaliacao,
                       String[] tiposCozinha, String faixaPreco, Hora horarioAbertura,
                       Hora horarioFechamento, Data dataAbertura, boolean aberto) {
        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.capacidade = capacidade;
        this.avaliacao = avaliacao;
        this.tiposCozinha = tiposCozinha;
        this.faixaPreco = faixaPreco;
        this.horarioAbertura = horarioAbertura;
        this.horarioFechamento = horarioFechamento;
        this.dataAbertura = dataAbertura;
        this.aberto = aberto;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }

    public static Restaurante parseRestaurante(String s) {
        String[] partes = s.split(",", -1);
        int id = Integer.parseInt(partes[0]);
        String nome = partes[1];
        String cidade = partes[2];
        int capacidade = Integer.parseInt(partes[3]);
        double avaliacao = Double.parseDouble(partes[4]);
        String[] tiposCozinha = partes[5].split(";", -1);
        String faixaPreco = partes[6];

        String[] horario = partes[7].split("-", -1);
        Hora horarioAbertura = Hora.parseHora(horario[0]);
        Hora horarioFechamento = Hora.parseHora(horario[1]);

        Data dataAbertura = Data.parseData(partes[8]);
        boolean aberto = Boolean.parseBoolean(partes[9]);

        return new Restaurante(id, nome, cidade, capacidade, avaliacao, tiposCozinha, faixaPreco,
                horarioAbertura, horarioFechamento, dataAbertura, aberto);
    }

    public String formatar() {
        String tipos = String.join(",", tiposCozinha);
        String avaliacaoFormatada = String.format(Locale.US, "%.1f", avaliacao);
        return "[" + id + " ## " + nome + " ## " + cidade + " ## " + capacidade + " ## "
                + avaliacaoFormatada + " ## [" + tipos + "] ## " + faixaPreco + " ## "
                + horarioAbertura.formatar() + "-" + horarioFechamento.formatar() + " ## "
                + dataAbertura.formatar() + " ## " + aberto + "]";
    }
}

class Data {
    private int ano;
    private int mes;
    private int dia;

    public Data(int ano, int mes, int dia) { this.ano = ano; this.mes = mes; this.dia = dia; }

    public static Data parseData(String s) {
        String[] partes = s.split("-", -1);
        int ano = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int dia = Integer.parseInt(partes[2]);
        return new Data(ano, mes, dia);
    }

    public String formatar() { return String.format("%02d/%02d/%04d", dia, mes, ano); }
}

class Hora {
    private int hora;
    private int minuto;

    public Hora(int hora, int minuto) { this.hora = hora; this.minuto = minuto; }

    public static Hora parseHora(String s) {
        String[] partes = s.split(":", -1);
        int hora = Integer.parseInt(partes[0]);
        int minuto = Integer.parseInt(partes[1]);
        return new Hora(hora, minuto);
    }

    public String formatar() { return String.format("%02d:%02d", hora, minuto); }
}

class NoArvore {
    public char letra;
    public NoTrie filho;
    public NoArvore esq;
    public NoArvore dir;

    public NoArvore(char letra, NoTrie filho) {
        this.letra = letra;
        this.filho = filho;
        this.esq = null;
        this.dir = null;
    }
}

class NoTrie {
    public char elemento;
    public boolean fim;
    public Restaurante restaurante;
    public NoArvore filhos;

    public NoTrie() {
        this(' ');
    }

    public NoTrie(char elemento) {
        this.elemento = elemento;
        this.fim = false;
        this.restaurante = null;
        this.filhos = null;
    }
}

class ArvoreTrie {
    private NoTrie raiz;

    public ArvoreTrie() {
        raiz = new NoTrie();
    }

    private NoTrie buscarFilho(NoArvore noA, char c, long[] comparacoes) {
        if (noA == null) return null;
        if (comparacoes != null) comparacoes[0]++;
        if (c == noA.letra) return noA.filho;
        if (c < noA.letra) return buscarFilho(noA.esq, c, comparacoes);
        return buscarFilho(noA.dir, c, comparacoes);
    }

    private NoArvore inserirFilho(NoArvore noA, char c, NoTrie filho) {
        if (noA == null) {
            return new NoArvore(c, filho);
        } else if (c < noA.letra) {
            noA.esq = inserirFilho(noA.esq, c, filho);
        } else if (c > noA.letra) {
            noA.dir = inserirFilho(noA.dir, c, filho);
        }
        return noA;
    }

    public void inserir(Restaurante r) {
        inserir(r.getNome(), r, raiz, 0);
    }

    private void inserir(String s, Restaurante r, NoTrie no, int i) {
        if (i == s.length()) {
            no.fim = true;
            no.restaurante = r;
        } else {
            char c = s.charAt(i);
            NoTrie filho = buscarFilho(no.filhos, c, null);
            if (filho == null) {
                filho = new NoTrie(c);
                no.filhos = inserirFilho(no.filhos, c, filho);
            }
            inserir(s, r, filho, i + 1);
        }
    }

    public boolean pesquisar(String s, long[] comparacoes) {
        return pesquisar(s, raiz, 0, comparacoes);
    }

    private boolean pesquisar(String s, NoTrie no, int i, long[] comparacoes) {
        comparacoes[0]++;
        if (i == s.length()) {
            if (no.fim) {
                System.out.print("SIM ");
                System.out.print(no.restaurante.formatar() + "\r\n");
                return true;
            } else {
                System.out.print("NAO\r\n");
                return false;
            }
        }
        
        char c = s.charAt(i);
        NoTrie filho = buscarFilho(no.filhos, c, comparacoes);
        if (filho != null) {
            System.out.print(c + " ");
            return pesquisar(s, filho, i + 1, comparacoes);
        } else {
            System.out.print("NAO\r\n");
            return false;
        }
    }
}

public class tp4q10 {
    private static void escreverLog(long comparacoes, double tempoSegundos) {
        try {
            FileWriter writer = new FileWriter("843283_arvoreTrie.txt");
            writer.write("843283\t" + comparacoes + "\t" + String.format(Locale.US, "%.6f", tempoSegundos) + "\n");
            writer.close();
        } catch (Exception ignored) {}
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ColecaoRestaurantes colecao = ColecaoRestaurantes.lerCsv();
        ArvoreTrie arvore = new ArvoreTrie();

        while (sc.hasNextInt()) {
            int id = sc.nextInt();
            if (id == -1) break;
            Restaurante r = colecao.buscarPorId(id);
            if (r != null) {
                arvore.inserir(r);
            }
        }

        sc.nextLine();

        long comparacoes = 0;
        long inicio = System.nanoTime();

        String linha;
        while (sc.hasNextLine()) {
            linha = sc.nextLine();
            if (linha.equals("FIM")) break;
            long[] comps = new long[1];
            arvore.pesquisar(linha, comps);
            comparacoes += comps[0];
        }

        long fim = System.nanoTime();
        double tempoSegundos = (fim - inicio) / 1_000_000_000.0;

        escreverLog(comparacoes, tempoSegundos);
        sc.close();
    }
}
