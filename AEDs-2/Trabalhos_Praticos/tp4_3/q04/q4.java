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

public class q4 {
    private static final String CAMINHO_CSV = "/tmp/veiculos.csv";

    private static Veiculo pesquisaSequencial(Veiculo[] veiculos, int id) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getId() == id) {
                return veiculo;
            }
        }
        return null;
    }

    private static int comparar(Veiculo primeiro, Veiculo segundo) {
        int resultado = Double.compare(primeiro.getCo2(), segundo.getCo2());
        if (resultado == 0) {
            resultado = primeiro.getTransmissao().compareToIgnoreCase(segundo.getTransmissao());
        }
        return resultado;
    }

    private static void trocar(Veiculo[] veiculos, int primeiro, int segundo) {
        Veiculo auxiliar = veiculos[primeiro];
        veiculos[primeiro] = veiculos[segundo];
        veiculos[segundo] = auxiliar;
    }

    private static boolean temFilhos(int indice, int tamanho) {
        return 2 * indice + 1 < tamanho;
    }

    private static int getMaiorFilho(Veiculo[] veiculos, int tamanho, int indice) {
        int esquerda = 2 * indice + 1;
        int direita = 2 * indice + 2;
        if (direita >= tamanho || comparar(veiculos[esquerda], veiculos[direita]) >= 0) {
            return esquerda;
        }
        return direita;
    }

    private static void construir(Veiculo[] veiculos, int indice) {
        while (indice >= 1 && comparar(veiculos[indice], veiculos[(indice - 1) / 2]) > 0) {
            trocar(veiculos, indice, (indice - 1) / 2);
            indice = (indice - 1) / 2;
        }
    }

    private static void reconstruir(Veiculo[] veiculos, int tamanho) {
        int indice = 0;
        while (temFilhos(indice, tamanho)) {
            int filho = getMaiorFilho(veiculos, tamanho, indice);
            if (comparar(veiculos[indice], veiculos[filho]) < 0) {
                trocar(veiculos, indice, filho);
                indice = filho;
            } else {
                break;
            }
        }
    }

    private static void heapSort(Veiculo[] veiculos, int k) {
        int n = veiculos.length;
        int limiteK = Math.min(k, n);
        for (int i = 1; i < limiteK; i++) {
            construir(veiculos, i);
        }
        for (int i = k; i < n; i++) {
            if (comparar(veiculos[i], veiculos[0]) < 0) {
                trocar(veiculos, i, 0);
                reconstruir(veiculos, limiteK);
            }
        }
        for (int tamanho = limiteK; tamanho > 1; tamanho--) {
            trocar(veiculos, 0, tamanho - 1);
            reconstruir(veiculos, tamanho - 1);
        }
    }

    public static void main(String[] args) {
        Veiculo[] veiculos = new LeitorCsv().ler(CAMINHO_CSV);
        Scanner scanner = new Scanner(System.in);

        Veiculo[] encontrados = new Veiculo[128];
        int quantidadeEncontrados = 0;

        while (scanner.hasNextInt()) {
            int id = scanner.nextInt();
            if (id == -1) {
                break;
            }

            Veiculo encontrado = pesquisaSequencial(veiculos, id);
            if (encontrado != null) {
                if (quantidadeEncontrados == encontrados.length) {
                    Veiculo[] temporario = new Veiculo[encontrados.length * 2];
                    System.arraycopy(encontrados, 0, temporario, 0, encontrados.length);
                    encontrados = temporario;
                }
                encontrados[quantidadeEncontrados++] = encontrado;
            }
        }
        Veiculo[] resposta = new Veiculo[quantidadeEncontrados];
        System.arraycopy(encontrados, 0, resposta, 0, quantidadeEncontrados);
        int k = 10;
        heapSort(resposta, k);

        int limiteImpressao = Math.min(k, resposta.length);
        for (int i = 0; i < limiteImpressao; i++) {
            System.out.println(resposta[i].format());
        }

        scanner.close();
    }

}