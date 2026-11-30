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

class Celula {
    public Veiculo elemento;
    public Celula prox;

    public Celula(Veiculo elemento) {
        this.elemento = elemento;
        this.prox = null;
    }
}

class ListaSimples {
    private Celula primeiro;
    private Celula ultimo;

    public ListaSimples() {
        this.primeiro = new Celula(null);
        this.ultimo = this.primeiro;
    }

    public void inserirFim(Veiculo v) {
        ultimo.prox = new Celula(v);
        ultimo = ultimo.prox;
    }

    public Veiculo pesquisar(String modelo) {
        for (Celula i = primeiro.prox; i != null; i = i.prox) {
            if (i.elemento.getModelo().equals(modelo)) {
                return i.elemento;
            }
        }
        return null;
    }
}

class TabelaHashIndireta {
    private ListaSimples[] tabela;
    private int tamTab;

    public TabelaHashIndireta() {
        this.tamTab = 31;
        this.tabela = new ListaSimples[tamTab];
        for (int i = 0; i < tamTab; i++) {
            this.tabela[i] = new ListaSimples();
        }
    }

    private int calcularHash(String modelo) {
        int soma = 0;
        for (int i = 0; i < modelo.length(); i++) {
            soma += (int) modelo.charAt(i);
        }
        return soma % tamTab;
    }

    public void inserir(Veiculo v) {
        int pos = calcularHash(v.getModelo());
        tabela[pos].inserirFim(v);
    }

    public void pesquisar(String modelo) {
        int pos = calcularHash(modelo);
        Veiculo encontrado = tabela[pos].pesquisar(modelo);

        if (encontrado != null) {
            System.out.println(pos + " " + encontrado.format());
        } else {
            System.out.println("-1");
        }
    }
}

public class q11 {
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
        TabelaHashIndireta th = new TabelaHashIndireta();

        while (scanner.hasNextInt()) {
            int id = scanner.nextInt();
            if (id == -1) {
                break;
            }
            Veiculo encontrado = pesquisaSequencial(veiculos, id);
            if (encontrado != null) {
                th.inserir(encontrado);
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
            th.pesquisar(linha);
        }

        scanner.close();
    }
}
