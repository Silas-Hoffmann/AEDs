import java.io.*;
import java.util.*;

class Data {
    int ano, mes, dia;

    Data(int ano, int mes, int dia) {
        this.ano = ano;
        this.mes = mes;
        this.dia = dia;
    }

    static Data parse(String texto) {
        String[] partes = texto.replace("\r", "").replace("\n", "").split("-");
        
        if (partes.length != 3) {
            return new Data(0, 0, 0);
        }
        
        try {
            return new Data(Integer.parseInt(partes[0]), Integer.parseInt(partes[1]), Integer.parseInt(partes[2]));
        } catch (NumberFormatException exception) {
            return new Data(0, 0, 0);
        }
    }

    String format() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
}

class Veiculo {
    private int id, ano, cilindros;
    private String marca, modelo, categoria, transmissao, tracao;
    private String[] combustivel;
    private double cilindrada, consumoCidade, consumoEstrada, co2;
    private boolean turbo;
    private Data dataRegistro;

    Veiculo(int id, String marca, String modelo, int ano, String categoria, String[] combustivel,
            int cilindros, double cilindrada, String transmissao, String tracao,
            double consumoCidade, double consumoEstrada, double co2, boolean turbo, Data dataRegistro) {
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

    int getId() {
        return id;
    }

    String campo(String valor) {
        if (valor == null) {
            return "";
        }
        return valor;
    }

    static String limpar(String valor) {
        if (valor == null) {
            return "";
        }
        
        if (valor.replace("\r", "").replace("\n", "").replace("\t", "").replace(" ", "").isEmpty()) {
            return "";
        }
        
        return valor;
    }

    static String texto(String valor) {
        if (valor == null) {
            return "";
        }
        
        int inicio = 0;
        int fim = valor.length();
        
        while (inicio < fim && Character.isWhitespace(valor.charAt(inicio))) {
            inicio++;
        }
        
        while (fim > inicio && Character.isWhitespace(valor.charAt(fim - 1))) {
            fim--;
        }
        
        return valor.substring(inicio, fim);
    }

    static int inteiro(String valor) {
        try {
            return Integer.parseInt(texto(valor));
        } catch (NumberFormatException exception) {
            return 0;
        }
    }

    static double decimal(String valor) {
        try {
            return Double.parseDouble(texto(valor));
        } catch (NumberFormatException exception) {
            return 0.0;
        }
    }

    static Veiculo parse(String linha) {
        String[] c = linha.split(",", -1);
        
        if (c.length < 15) {
            return null;
        }
        
        String combustiveis = texto(c[5]);
        
        return new Veiculo(
            inteiro(c[0]), 
            texto(c[1]), 
            texto(c[2]), 
            inteiro(c[3]), 
            texto(c[4]),
            combustiveis.isEmpty() ? new String[0] : combustiveis.split(";"), 
            inteiro(c[6]), 
            decimal(c[7]),
            texto(c[8]), 
            texto(c[9]), 
            decimal(c[10]), 
            decimal(c[11]), 
            decimal(c[12]),
            Boolean.parseBoolean(texto(c[13])), 
            Data.parse(c[14])
        );
    }

    String resumo() {
        return marca + " " + modelo;
    }

    String format() {
        return "[" + id + " ## " + marca + " ## " + modelo + " ## " + ano + " ## " + categoria
                + " ## " + Arrays.toString(combustivel).replace(", ", ",") + " ## " + cilindros
                + " ## " + String.format(Locale.US, "%.1f", cilindrada) + " ## " + transmissao + " ## " + tracao
                + " ## " + String.format(Locale.US, "%.2f", consumoCidade) + " ## " + String.format(Locale.US, "%.2f", consumoEstrada)
                + " ## " + co2 + " ## " + turbo + " ## " + dataRegistro.format() + "]";
    }
}

class Leitor {
    static Veiculo[] ler(String caminho) throws IOException {
        Veiculo[] dados = new Veiculo[128];
        int quantidade = 0;
        
        try (Scanner scanner = new Scanner(new File(caminho))) {
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }
            
            while (scanner.hasNextLine()) {
                String linha = scanner.nextLine();
                
                if (linha.length() == 0) {
                    continue;
                }
                
                if (quantidade == dados.length) {
                    Veiculo[] novo = new Veiculo[dados.length * 2];
                    System.arraycopy(dados, 0, novo, 0, dados.length);
                    dados = novo;
                }
                
                dados[quantidade++] = Veiculo.parse(linha);
            }
        }
        
        Veiculo[] resultado = new Veiculo[quantidade];
        System.arraycopy(dados, 0, resultado, 0, quantidade);
        return resultado;
    }
}

class Lista {
    private Veiculo[] dados = new Veiculo[128];
    private int quantidade;

    private void garantir() {
        if (quantidade == dados.length) {
            Veiculo[] novo = new Veiculo[dados.length * 2];
            System.arraycopy(dados, 0, novo, 0, dados.length);
            dados = novo;
        }
    }

    void inserirInicio(Veiculo veiculo) {
        garantir();
        
        for (int i = quantidade; i > 0; i--) {
            dados[i] = dados[i - 1];
        }
        
        dados[0] = veiculo;
        quantidade++;
    }

    void inserirFim(Veiculo veiculo) {
        garantir();
        dados[quantidade++] = veiculo;
    }

    void inserir(Veiculo veiculo, int posicao) {
        if (posicao <= 0) {
            inserirInicio(veiculo);
        } else if (posicao >= quantidade) {
            inserirFim(veiculo);
        } else {
            garantir();
            for (int i = quantidade; i > posicao; i--) {
                dados[i] = dados[i - 1];
            }
            dados[posicao] = veiculo;
            quantidade++;
        }
    }

    Veiculo removerInicio() {
        if (quantidade == 0) {
            return null;
        }
        
        Veiculo removido = dados[0];
        
        for (int i = 1; i < quantidade; i++) {
            dados[i - 1] = dados[i];
        }
        
        dados[--quantidade] = null;
        return removido;
    }

    Veiculo removerFim() {
        if (quantidade == 0) {
            return null;
        }
        
        Veiculo removido = dados[--quantidade];
        dados[quantidade] = null;
        return removido;
    }

    Veiculo remover(int posicao) {
        if (posicao <= 0) {
            return removerInicio();
        }
        
        if (posicao >= quantidade - 1) {
            return removerFim();
        }
        
        Veiculo removido = dados[posicao];
        
        for (int i = posicao + 1; i < quantidade; i++) {
            dados[i - 1] = dados[i];
        }
        
        dados[--quantidade] = null;
        return removido;
    }

    void imprimir() {
        for (int i = 0; i < quantidade; i++) {
            System.out.println(dados[i].format());
        }
    }
}

public class Main {
    static final String CSV = "/tmp/veiculos.csv";

    static Veiculo buscar(Veiculo[] dados, int id) {
        for (Veiculo veiculo : dados) {
            if (veiculo.getId() == id) {
                return veiculo;
            }
        }
        return null;
    }

    static void removido(Veiculo veiculo) {
        if (veiculo != null) {
            System.out.println("(R)" + veiculo.resumo());
        }
    }

    public static void main(String[] args) throws Exception {
        Veiculo[] dados = Leitor.ler(CSV);
        Lista lista = new Lista();
        Scanner scanner = new Scanner(System.in);
        
        while (scanner.hasNextInt()) {
            int id = scanner.nextInt();
            
            if (id == -1) {
                break;
            }
            
            Veiculo veiculo = buscar(dados, id);
            
            if (veiculo != null) {
                lista.inserirFim(veiculo);
            }
        }
        
        int comandos = 0;
        if (scanner.hasNextInt()) {
            comandos = scanner.nextInt();
        }
        
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
        
        for (int i = 0; i < comandos && scanner.hasNextLine(); i++) {
            String[] partes = scanner.nextLine().split(" ");
            String comando = partes[0];
            int posicao;
            int id;
            Veiculo veiculo;
            
            if (comando.equals("II")) {
                id = Integer.parseInt(partes[1]);
                veiculo = buscar(dados, id);
                if (veiculo != null) {
                    lista.inserirInicio(veiculo);
                }
            } else if (comando.equals("IF")) {
                id = Integer.parseInt(partes[1]);
                veiculo = buscar(dados, id);
                if (veiculo != null) {
                    lista.inserirFim(veiculo);
                }
            } else if (comando.equals("I*")) {
                posicao = Integer.parseInt(partes[1]);
                id = Integer.parseInt(partes[2]);
                veiculo = buscar(dados, id);
                if (veiculo != null) {
                    lista.inserir(veiculo, posicao);
                }
            } else if (comando.equals("RI")) {
                removido(lista.removerInicio());
            } else if (comando.equals("RF")) {
                removido(lista.removerFim());
            } else if (comando.equals("R*")) {
                removido(lista.remover(Integer.parseInt(partes[1])));
            }
        }
        
        lista.imprimir();
        scanner.close();
    }
}