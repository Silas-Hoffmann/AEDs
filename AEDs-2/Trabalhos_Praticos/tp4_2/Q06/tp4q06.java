import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

class ColecaoRestaurantes {
    private Restaurante[] restaurantes;
    private int tamanho;

    public ColecaoRestaurantes() {}

    public void lerCsv(String path) throws IOException {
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

    public static ColecaoRestaurantes lerCsv() throws IOException {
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
    public int getCapacidade() { return capacidade; }
    public double getAvaliacao() { return avaliacao; }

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

class NoAVL {
    public Restaurante elemento;
    public NoAVL esq, dir;
    public int nivel;

    public NoAVL(Restaurante elemento) {
        this(elemento, null, null, 1);
    }

    public NoAVL(Restaurante elemento, NoAVL esq, NoAVL dir, int nivel) {
        this.elemento = elemento;
        this.esq = esq;
        this.dir = dir;
        this.nivel = nivel;
    }
}

class ArvoreAVL {
    private NoAVL raiz;
    public long comparacoes;

    public ArvoreAVL() {
        raiz = null;
        comparacoes = 0;
    }

    public int getNivel(NoAVL no) {
        return (no == null) ? 0 : no.nivel;
    }

    private void setNivel(NoAVL no) {
        no.nivel = 1 + Math.max(getNivel(no.esq), getNivel(no.dir));
    }

    public void inserir(Restaurante r) throws Exception {
        raiz = inserir(r, raiz);
    }

    private NoAVL inserir(Restaurante r, NoAVL i) throws Exception {
        if (i == null) {
            i = new NoAVL(r);
        } else if (r.getNome().compareTo(i.elemento.getNome()) < 0) {
            i.esq = inserir(r, i.esq);
        } else if (r.getNome().compareTo(i.elemento.getNome()) > 0) {
            i.dir = inserir(r, i.dir);
        } else {
            return i;
        }
        return balancear(i);
    }

    private NoAVL balancear(NoAVL no) throws Exception {
        if (no != null) {
            int fator = getNivel(no.dir) - getNivel(no.esq);
            if (Math.abs(fator) <= 1) {
                setNivel(no);
            } else if (fator == 2) {
                int fatorFilhoDir = getNivel(no.dir.dir) - getNivel(no.dir.esq);
                if (fatorFilhoDir == -1) {
                    no.dir = rotacionarDir(no.dir);
                }
                no = rotacionarEsq(no);
            } else if (fator == -2) {
                int fatorFilhoEsq = getNivel(no.esq.dir) - getNivel(no.esq.esq);
                if (fatorFilhoEsq == 1) {
                    no.esq = rotacionarEsq(no.esq);
                }
                no = rotacionarDir(no);
            } else {
                throw new Exception("Erro no balanceamento!");
            }
        }
        return no;
    }

    private NoAVL rotacionarDir(NoAVL no) {
        NoAVL noEsq = no.esq;
        NoAVL noEsqDir = noEsq.dir;
        noEsq.dir = no;
        no.esq = noEsqDir;
        setNivel(no);
        setNivel(noEsq);
        return noEsq;
    }

    private NoAVL rotacionarEsq(NoAVL no) {
        NoAVL noDir = no.dir;
        NoAVL noDirEsq = noDir.esq;
        noDir.esq = no;
        no.dir = noDirEsq;
        setNivel(no);
        setNivel(noDir);
        return noDir;
    }

    public boolean pesquisar(String nome) {
        if (raiz != null) {
            System.out.print("raiz ");
        }
        return pesquisar(nome, raiz);
    }

    private boolean pesquisar(String nome, NoAVL i) {
        if (i == null) {
            return false;
        }
        comparacoes++;
        int comp = nome.compareTo(i.elemento.getNome());
        if (comp == 0) {
            System.out.print("SIM " + i.elemento.formatar() + "\r\n");
            return true;
        } else if (comp < 0) {
            System.out.print("esq ");
            return pesquisar(nome, i.esq);
        } else {
            System.out.print("dir ");
            return pesquisar(nome, i.dir);
        }
    }
}

class No {
    public int elemento;
    public ArvoreAVL arvoreAVL;
    public No esq, dir;

    public No(int elemento) {
        this.elemento = elemento;
        this.arvoreAVL = new ArvoreAVL();
        this.esq = null;
        this.dir = null;
    }
}

class ArvoreArvore {
    private No raiz;
    public long comparacoes;

    public ArvoreArvore() {
        raiz = null;
        comparacoes = 0;
    }

    private void inserirChave(int mod) {
        raiz = inserirChave(mod, raiz);
    }

    private No inserirChave(int mod, No i) {
        if (i == null) {
            i = new No(mod);
        } else if (mod < i.elemento) {
            i.esq = inserirChave(mod, i.esq);
        } else if (mod > i.elemento) {
            i.dir = inserirChave(mod, i.dir);
        }
        return i;
    }

    public void inserir(Restaurante r) {
        int mod = r.getCapacidade() % 15;
        raiz = inserirChave(mod, raiz);
        inserir(r, mod, raiz);
    }

    private void inserir(Restaurante r, int mod, No i) {
        if (i == null) return;
        if (mod == i.elemento) {
            try {
                i.arvoreAVL.inserir(r);
            } catch (Exception e) { }
        } else if (mod < i.elemento) {
            inserir(r, mod, i.esq);
        } else {
            inserir(r, mod, i.dir);
        }
    }

    public boolean pesquisar(String nome) {
        System.out.print("RAIZ ");
        return pesquisar(nome, raiz);
    }

    private boolean pesquisar(String nome, No i) {
        if (i == null) {
            return false;
        }
        
        boolean encontrou = i.arvoreAVL.pesquisar(nome);
        comparacoes += i.arvoreAVL.comparacoes;
        i.arvoreAVL.comparacoes = 0;

        if (encontrou) {
            return true;
        }

        System.out.print("ESQ ");
        if (pesquisar(nome, i.esq)) return true;

        System.out.print("DIR ");
        if (pesquisar(nome, i.dir)) return true;

        return false;
    }
}

public class tp4q06 {
    private static void escreverLog(long comparacoes, double tempoSegundos) {
        try {
            FileWriter writer = new FileWriter("843283_arvoreArvore.txt");
            writer.write("843283\t" + comparacoes + "\t" + String.format(Locale.US, "%.6f", tempoSegundos) + "\n");
            writer.close();
        } catch (Exception ignored) {}
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ColecaoRestaurantes colecao = ColecaoRestaurantes.lerCsv();
        ArvoreArvore arvore = new ArvoreArvore();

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
            
            boolean achou = arvore.pesquisar(linha);
            if (!achou) {
                System.out.print("NAO\r\n");
            }
            comparacoes += arvore.comparacoes;
            arvore.comparacoes = 0;
        }

        long fim = System.nanoTime();
        double tempoSegundos = (fim - inicio) / 1_000_000_000.0;

        escreverLog(comparacoes, tempoSegundos);
        sc.close();
    }
}
