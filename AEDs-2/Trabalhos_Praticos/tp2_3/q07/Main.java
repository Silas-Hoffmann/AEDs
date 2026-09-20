import java.io.*;
import java.util.*;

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
        if (texto == null || texto.trim().isEmpty()) {
            return new Data();
        }

        String[] partes = texto.trim().split("-");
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
                + " ## " + categoria + " ## " + Arrays.toString(combustivel)
                + " ## " + cilindros + " ## " + cilindrada + " ## " + transmissao
                + " ## " + tracao + " ## " + consumoCidade + " ## " + consumoEstrada
                + " ## " + co2 + " ## " + turbo + " ## " + dataRegistro.format() + "]";
    }

    private static String campo(String texto) {
        return texto == null ? "" : texto.trim();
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
        List<Veiculo> veiculos = new ArrayList<>();

        try (Scanner leitor = new Scanner(new File(caminhoArquivo))) {
            if (leitor.hasNextLine()) {
                leitor.nextLine();
            }
            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                if (!linha.trim().isEmpty()) {
                    veiculos.add(Veiculo.parseVeiculo(linha));
                }
            }
        }

        return veiculos.toArray(new Veiculo[0]);
    }
}

public class Main {
    private static final String CAMINHO_CSV = "/tmp/VEICULOS.CSV";

    private static Veiculo pesquisaSequencial(Veiculo[] veiculos, int id) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getId() == id) {
                return veiculo;
            }
        }
        return null;
    }

    private static void insertionSort(Veiculo[] veiculos) {
        for (int i = 1; i < veiculos.length; i++) {
            Veiculo atual = veiculos[i];
            int j = i - 1;

            while (j >= 0
                    && veiculos[j].getModelo().compareTo(atual.getModelo()) > 0) {
                veiculos[j + 1] = veiculos[j];
                j--;
            }
            veiculos[j + 1] = atual;
        }
    }

    private static void radixSort(Veiculo[] veiculos) {
        long maiorChave = 0;
        for (Veiculo veiculo : veiculos) {
            long chave = Double.doubleToLongBits(veiculo.getCilindrada());
            maiorChave = Math.max(maiorChave, chave);
        }

        for (long exp = 1; maiorChave / exp > 0; exp *= 10) {
            int[] contagem = new int[10];
            Veiculo[] saida = new Veiculo[veiculos.length];

            for (Veiculo veiculo : veiculos) {
                long chave = Double.doubleToLongBits(veiculo.getCilindrada());
                contagem[(int) ((chave / exp) % 10)]++;
            }

            for (int i = 1; i < contagem.length; i++) {
                contagem[i] += contagem[i - 1];
            }

            for (int i = veiculos.length - 1; i >= 0; i--) {
                long chave = Double.doubleToLongBits(veiculos[i].getCilindrada());
                int digito = (int) ((chave / exp) % 10);
                saida[contagem[digito] - 1] = veiculos[i];
                contagem[digito]--;
            }

            System.arraycopy(saida, 0, veiculos, 0, veiculos.length);
        }
    }

    public static void main(String[] args) throws IOException {
        Veiculo[] veiculos = new LeitorCsv().ler(CAMINHO_CSV);
        Scanner scanner = new Scanner(System.in);

        List<Veiculo> encontrados = new ArrayList<>(); // ArrayList pois nao sabemos a quantidade de entradas

        while (scanner.hasNextInt()) {
            int id = scanner.nextInt();
            if (id == -1) {
                break;
            }

            Veiculo encontrado = pesquisaSequencial(veiculos, id);
            if (encontrado != null) {
                encontrados.add(encontrado);
            }
        }
        Veiculo[] resposta = encontrados.toArray(new Veiculo[0]); // Transforma o ArrayList em um array
        radixSort(resposta);

        for (Veiculo veiculo : resposta) { // each for
            System.out.println(veiculo.format());
        }

        scanner.close();
    }

}