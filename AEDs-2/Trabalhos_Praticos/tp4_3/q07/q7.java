import java.io.*;
import java.util.*;

class Texto {
    public static String limpar(String texto) {
        if (texto == null) {
            return "";
        }
        int inicio = 0;
        int fim = texto.length();
        while (inicio < fim && (texto.charAt(inicio) == ' ' || texto.charAt(inicio) == '\t'
                || texto.charAt(inicio) == '\n' || texto.charAt(inicio) == '\r')) {
            inicio++;
        }
        while (fim > inicio && (texto.charAt(fim - 1) == ' ' || texto.charAt(fim - 1) == '\t'
                || texto.charAt(fim - 1) == '\n' || texto.charAt(fim - 1) == '\r')) {
            fim--;
        }
        return texto.substring(inicio, fim);
    }

    public static String trecho(String texto, int inicio, int fim) {
        return texto.substring(inicio, fim);
    }
}

class Data {
    private int ano;
    private int mes;
    private int dia;

    public Data() {
        this(0, 0, 0);
    }

    public Data(int ano, int mes, int dia) {
        this.ano = ano;
        this.mes = mes;
        this.dia = dia;
    }

    public int getAno() {
        return ano;
    }

    public int getMes() {
        return mes;
    }

    public int getDia() {
        return dia;
    }

    public static Data parseData(String texto) {
        if (Texto.limpar(texto).isEmpty()) {
            return new Data();
        }

        try {
            int primeiro = texto.indexOf('-');
            int segundo = texto.indexOf('-', primeiro + 1);
            if (primeiro < 0 || segundo < 0) {
                return new Data();
            }
            int ano = Integer.parseInt(Texto.limpar(Texto.trecho(texto, 0, primeiro)));
            int mes = Integer.parseInt(Texto.limpar(Texto.trecho(texto, primeiro + 1, segundo)));
            int dia = Integer.parseInt(Texto.limpar(Texto.trecho(texto, segundo + 1, texto.length())));
            return new Data(ano, mes, dia);
        } catch (NumberFormatException exception) {
            return new Data();
        }
    }

    public String format() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
}

class Veiculo {
    private int id;
    private String marca;
    private String modelo;
    private int ano;
    private String categoria;
    private String[] combustivel;
    private int cilindros;
    private double cilindrada;
    private String transmissao;
    private String tracao;
    private double consumoCidade;
    private double consumoEstrada;
    private double co2;
    private boolean turbo;
    private Data dataRegistro;

    public Veiculo() {
        this.combustivel = new String[0];
        this.dataRegistro = new Data();
    }

    public Veiculo(int id, String marca, String modelo, int ano, String categoria,
            String[] combustivel, int cilindros, double cilindrada, String transmissao,
            String tracao, double consumoCidade, double consumoEstrada, double co2,
            boolean turbo, Data dataRegistro) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.categoria = categoria;
        this.combustivel = combustivel;
        this.cilindros = cilindros;
        this.cilindrada = cilindrada;
        this.transmissao = transmissao;
        this.tracao = tracao;
        this.consumoCidade = consumoCidade;
        this.consumoEstrada = consumoEstrada;
        this.co2 = co2;
        this.turbo = turbo;
        this.dataRegistro = dataRegistro;
    }

    public int getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public String getCategoria() {
        return categoria;
    }

    public String[] getCombustivel() {
        return combustivel;
    }

    public int getCilindros() {
        return cilindros;
    }

    public double getCilindrada() {
        return cilindrada;
    }

    public String getTransmissao() {
        return transmissao;
    }

    public String getTracao() {
        return tracao;
    }

    public double getConsumoCidade() {
        return consumoCidade;
    }

    public double getConsumoEstrada() {
        return consumoEstrada;
    }

    public double getCo2() {
        return co2;
    }

    public boolean isTurbo() {
        return turbo;
    }

    public Data getDataRegistro() {
        return dataRegistro;
    }

    public static Veiculo parseVeiculo(String linha) {
        String[] campos = new String[15];
        int inicio = 0;
        int quantidade = 0;
        for (int i = 0; i <= linha.length() && quantidade < 15; i++) {
            if (i == linha.length() || linha.charAt(i) == ',') {
                campos[quantidade++] = Texto.trecho(linha, inicio, i);
                inicio = i + 1;
            }
        }
        if (campos.length < 15) {
            return new Veiculo();
        }

        return new Veiculo(
                inteiro(campos[0]),
                campo(campos[1]),
                campo(campos[2]),
                inteiro(campos[3]),
                campo(campos[4]),
                combustiveis(campos[5]),
                inteiro(campos[6]),
                decimal(campos[7]),
                campo(campos[8]),
                campo(campos[9]),
                decimal(campos[10]),
                decimal(campos[11]),
                decimal(campos[12]),
                Boolean.parseBoolean(campo(campos[13])),
                Data.parseData(campos[14]));
    }

    public String format() {
        return "[" + id + " ## " + marca + " ## " + modelo + " ## " + ano
                + " ## " + categoria + " ## "
                + Arrays.toString(combustivel).replace(", ", ",")
                + " ## " + cilindros + " ## "
                + String.format(Locale.US, "%.1f", cilindrada)
                + " ## " + transmissao
                + " ## " + tracao + " ## " + String.format(Locale.US, "%.2f", consumoCidade)
                + " ## " + String.format(Locale.US, "%.2f", consumoEstrada)
                + " ## " + co2 + " ## " + turbo + " ## " + dataRegistro.format() + "]";
    }

    private static String campo(String texto) {
        return Texto.limpar(texto);
    }

    private static String[] combustiveis(String texto) {
        String valor = campo(texto);
        if (valor.isEmpty()) {
            return new String[0];
        }
        String[] resultado = new String[16];
        int inicio = 0;
        int quantidade = 0;
        for (int i = 0; i <= valor.length() && quantidade < resultado.length; i++) {
            if (i == valor.length() || valor.charAt(i) == ';') {
                resultado[quantidade++] = campo(Texto.trecho(valor, inicio, i));
                inicio = i + 1;
            }
        }
        String[] finalResultado = new String[quantidade];
        System.arraycopy(resultado, 0, finalResultado, 0, quantidade);
        return finalResultado;
    }

    private static int inteiro(String texto) {
        try {
            return Integer.parseInt(campo(texto));
        } catch (NumberFormatException exception) {
            return 0;
        }
    }

    private static double decimal(String texto) {
        try {
            return Double.parseDouble(campo(texto));
        } catch (NumberFormatException exception) {
            return 0.0;
        }
    }
}

class LeitorCsv {
    public Veiculo[] ler(String caminhoArquivo) {
        Veiculo[] veiculos = new Veiculo[128];
        int quantidade = 0;

        try {
            Scanner leitor = new Scanner(new File(caminhoArquivo));
            if (leitor.hasNextLine()) {
                leitor.nextLine();
            }
            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                if (!Texto.limpar(linha).isEmpty()) {
                    if (quantidade == veiculos.length) {
                        Veiculo[] temporario = new Veiculo[veiculos.length * 2];
                        System.arraycopy(veiculos, 0, temporario, 0, veiculos.length);
                        veiculos = temporario;
                    }
                    veiculos[quantidade++] = Veiculo.parseVeiculo(linha);
                }
            }
            leitor.close();
        } catch (FileNotFoundException exception) {
            return new Veiculo[0];
        }

        Veiculo[] resultado = new Veiculo[quantidade];
        System.arraycopy(veiculos, 0, resultado, 0, quantidade);
        return resultado;
    }
}

class NoAVL {
    public Veiculo elemento;
    public NoAVL esq;
    public NoAVL dir;
    public int nivel;

    public NoAVL(Veiculo elemento) {
        this.elemento = elemento;
        this.esq = null;
        this.dir = null;
        this.nivel = 1;
    }

    public void setNivel() {
        this.nivel = 1 + Math.max(getNivel(esq), getNivel(dir));
    }

    public static int getNivel(NoAVL no) {
        return (no == null) ? 0 : no.nivel;
    }
}

class ArvoreAVL {
    private NoAVL raiz;

    public ArvoreAVL() {
        this.raiz = null;
    }

    public void inserir(Veiculo v) {
        raiz = inserirRec(raiz, v);
    }

    private NoAVL inserirRec(NoAVL no, Veiculo v) {
        if (no == null) {
            return new NoAVL(v);
        }
        int cmp = v.getModelo().compareTo(no.elemento.getModelo());
        if (cmp < 0) {
            no.esq = inserirRec(no.esq, v);
        } else if (cmp > 0) {
            no.dir = inserirRec(no.dir, v);
        } else {
            return no;
        }
        return balancear(no);
    }

    private NoAVL balancear(NoAVL no) {
        if (no != null) {
            int fator = NoAVL.getNivel(no.dir) - NoAVL.getNivel(no.esq);
            if (Math.abs(fator) <= 1) {
                no.setNivel();
            } else if (fator == 2) {
                int fatorFilhoDir = NoAVL.getNivel(no.dir.dir) - NoAVL.getNivel(no.dir.esq);
                if (fatorFilhoDir == -1) {
                    no.dir = rotacionarDir(no.dir);
                }
                no = rotacionarEsq(no);
            } else if (fator == -2) {
                int fatorFilhoEsq = NoAVL.getNivel(no.esq.dir) - NoAVL.getNivel(no.esq.esq);
                if (fatorFilhoEsq == 1) {
                    no.esq = rotacionarEsq(no.esq);
                }
                no = rotacionarDir(no);
            }
        }
        return no;
    }

    private NoAVL rotacionarDir(NoAVL no) {
        NoAVL noEsq = no.esq;
        NoAVL noEsqDir = noEsq.dir;

        noEsq.dir = no;
        no.esq = noEsqDir;
        no.setNivel();
        noEsq.setNivel();

        return noEsq;
    }

    private NoAVL rotacionarEsq(NoAVL no) {
        NoAVL noDir = no.dir;
        NoAVL noDirEsq = noDir.esq;

        noDir.esq = no;
        no.dir = noDirEsq;
        no.setNivel();
        noDir.setNivel();

        return noDir;
    }

    public boolean pesquisarComCaminho(String chave) {
        NoAVL atual = raiz;
        if (atual == null) {
            System.out.println("raiz NAO");
            return false;
        }

        StringBuilder caminho = new StringBuilder("raiz");
        while (atual != null) {
            int cmp = chave.compareTo(atual.elemento.getModelo());
            if (cmp == 0) {
                System.out.println(caminho.toString() + " SIM");
                return true;
            } else if (cmp < 0) {
                caminho.append(" esq");
                atual = atual.esq;
            } else {
                caminho.append(" dir");
                atual = atual.dir;
            }
        }

        System.out.println(caminho.toString() + " NAO");
        return false;
    }

    public void imprimirEmOrdem() {
        imprimirRec(raiz);
    }

    private void imprimirRec(NoAVL no) {
        if (no == null) {
            return;
        }
        imprimirRec(no.esq);
        System.out.println(no.elemento.format());
        imprimirRec(no.dir);
    }
}

public class q7 {
    private static final String CAMINHO_CSV = "/tmp/veiculos.csv";

    private static Veiculo pesquisaSequencial(Veiculo[] veiculos, int id) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getId() == id) {
                return veiculo;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Veiculo[] veiculos = new LeitorCsv().ler(CAMINHO_CSV);
        Scanner scanner = new Scanner(System.in);
        ArvoreAVL arvore = new ArvoreAVL();

        while (scanner.hasNextInt()) {
            int id = scanner.nextInt();
            if (id == -1) {
                break;
            }
            Veiculo encontrado = pesquisaSequencial(veiculos, id);
            if (encontrado != null) {
                arvore.inserir(encontrado);
            }
        }

        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }

        while (scanner.hasNextLine()) {
            String linha = scanner.nextLine();
            if (linha.equals("FIM")) {
                break;
            }
            arvore.pesquisarComCaminho(linha);
        }

        arvore.imprimirEmOrdem();

        scanner.close();
    }
}
