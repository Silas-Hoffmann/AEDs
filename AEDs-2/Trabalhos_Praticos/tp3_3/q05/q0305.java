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

public class q0305 {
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
        int resultado = Double.compare(primeiro.getConsumoEstrada(), segundo.getConsumoEstrada());
        if (resultado == 0) {
            resultado = primeiro.getMarca().compareToIgnoreCase(segundo.getMarca());
        }
        return resultado;
    }

    private static class No {
        Veiculo elemento;
        No anterior, proximo;

        No(Veiculo elemento) {
            this.elemento = elemento;
        }
    }

    private static class ListaDupla {
        No primeiro, ultimo;

        void inserir(Veiculo elemento) {
            No novo = new No(elemento);
            if (ultimo == null) {
                primeiro = novo;
            } else {
                ultimo.proximo = novo;
                novo.anterior = ultimo;
            }
            ultimo = novo;
        }
    }

    private static void trocar(No primeiro, No segundo) {
        Veiculo auxiliar = primeiro.elemento;
        primeiro.elemento = segundo.elemento;
        segundo.elemento = auxiliar;
    }

    private static boolean antesOuIgual(No inicio, No alvo) {
        if (inicio == null || alvo == null) {
            return false;
        }
        for (No atual = inicio; atual != null; atual = atual.proximo) {
            if (atual == alvo) {
                return true;
            }
        }
        return false;
    }

    private static Veiculo pivoDoMeio(No esquerda, No direita) {
        No i = esquerda;
        No j = direita;
        while (i != j && i.proximo != j) {
            i = i.proximo;
            j = j.anterior;
        }
        return i.elemento;
    }

    private static void quicksort(No esquerda, No direita) {
        if (esquerda == null || direita == null || esquerda == direita) {
            return;
        }

        No i = esquerda;
        No j = direita;
        Veiculo pivo = pivoDoMeio(esquerda, direita);

        while (antesOuIgual(i, j)) {
            while (comparar(i.elemento, pivo) < 0) {
                i = i.proximo;
            }
            while (comparar(j.elemento, pivo) > 0) {
                j = j.anterior;
            }
            if (antesOuIgual(i, j)) {
                trocar(i, j);
                i = i.proximo;
                j = j.anterior;
            }
        }

        if (j != null && j != esquerda && antesOuIgual(esquerda, j)) {
            quicksort(esquerda, j);
        }
        if (i != null && i != direita && antesOuIgual(i, direita)) {
            quicksort(i, direita);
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
        ListaDupla lista = new ListaDupla();
        for (Veiculo veiculo : resposta) {
            lista.inserir(veiculo);
        }
        quicksort(lista.primeiro, lista.ultimo);
        int indice = 0;
        for (No no = lista.primeiro; no != null; no = no.proximo) {
            resposta[indice++] = no.elemento;
        }

        for (Veiculo veiculo : resposta) {
            System.out.println(veiculo.format());
        }

        scanner.close();
    }

}