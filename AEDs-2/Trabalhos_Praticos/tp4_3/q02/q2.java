import java.io.*;
import java.util.*;

class Texto {
    public static String limpar(String texto) {
        if (texto == null) {
            return "";
        }
        int inicio = 0;
        int fim = texto.length();
        while (inicio < fim && Character.isWhitespace(texto.charAt(inicio))) {
            inicio++;
        }
        while (fim > inicio && Character.isWhitespace(texto.charAt(fim - 1))) {
            fim--;
        }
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

        String[] partes = Texto.limpar(texto).split("-");
        if (partes.length != 3) {
            return new Data();
        }

        try {
            return new Data(Integer.parseInt(partes[0]),
                    Integer.parseInt(partes[1]), Integer.parseInt(partes[2]));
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
        String[] campos = linha.split(",", -1);
        if (campos.length < 15) {
            return new Veiculo();
        }

        return new Veiculo(
                inteiro(campos[0]),
                campo(campos[1]),
                campo(campos[2]),
                inteiro(campos[3]),
                campo(campos[4]),
                campo(campos[5]).isEmpty() ? new String[0] : campo(campos[5]).split(";"),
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
    public Veiculo[] ler(String caminhoArquivo) throws IOException {
        Veiculo[] veiculos = new Veiculo[128];
        int quantidade = 0;

        try (Scanner leitor = new Scanner(new File(caminhoArquivo))) {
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
        }

        Veiculo[] resultado = new Veiculo[quantidade];
        System.arraycopy(veiculos, 0, resultado, 0, quantidade);
        return resultado;
    }
}

public class q2 {
    private static final String CAMINHO_CSV = "/tmp/veiculos.csv";

    private static Veiculo pesquisaSequencial(Veiculo[] veiculos, int id) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getId() == id) {
                return veiculo;
            }
        }
        return null;
    }

    private static void insertionSort(Veiculo[] veiculos) {
        int k=10, j;
        for (int i = 1; i < veiculos.length; i++) {
            Veiculo atual = veiculos[i];
            String marcaAtual = atual.getMarca().toLowerCase(Locale.ROOT);
            if (i<k){
                j = i-1;
            }else {
                j=k-1;
            }

            if (i >= k) {
                String marcaLimite = veiculos[k - 1].getMarca().toLowerCase(Locale.ROOT);
                if (marcaAtual.compareTo(marcaLimite) >= 0) {
                    continue;
                }
            }

            while (j >= 0
                    && veiculos[j].getMarca().toLowerCase(Locale.ROOT)
                    .compareTo(marcaAtual) > 0) {
                if (j + 1 < k) {
                    veiculos[j + 1] = veiculos[j];
                }
                j--;
            }
            veiculos[j + 1] = atual;
        }
    }

    public static void main(String[] args) throws IOException {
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
        insertionSort(resposta);

        int limiteImpressao = Math.min(k, resposta.length);
        for (int i = 0; i < limiteImpressao; i++) {
            System.out.println(resposta[i].format());
        }

        scanner.close();
    }

}