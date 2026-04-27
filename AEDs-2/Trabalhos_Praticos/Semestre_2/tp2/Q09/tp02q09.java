import java.util.*;
import java.io.*;

class ColecaoRestaurantes{
    private Restaurante[] restaurantes;
    private int tamanho;

    public ColecaoRestaurantes() {
        this.restaurantes = new Restaurante[0];
        this.tamanho = 0;
    }

    public int getTamanho(){
        return tamanho;
    }

    public Restaurante[] getRestaurantes(){
        return restaurantes;
    }

    public void lerCsv(String path) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(path));
        String linha = br.readLine();

        if (linha == null) {
            br.close();
            this.restaurantes = new Restaurante[0];
            this.tamanho = 0;
            return;
        }

        int quantidade = 0;
        while ((linha = br.readLine()) != null) {
            if (!linha.trim().isEmpty()) {
                quantidade++;
            }
        }
        br.close();

        this.restaurantes = new Restaurante[quantidade];
        this.tamanho = quantidade;

        br = new BufferedReader(new FileReader(path));
        br.readLine();
        int i = 0;
        while ((linha = br.readLine()) != null) {
            if (!linha.trim().isEmpty()) {
                this.restaurantes[i] = Restaurante.parseRestaurante(linha);
                i++;
            }
        }
        br.close();
    }

    public static ColecaoRestaurantes lerCsv() throws IOException {
        String[] caminhos = {
            "../CSV/restaurantes.csv",
            "CSV/restaurantes.csv",
            "restaurantes.csv",
            "/tmp/restaurantes.csv"
        };

        ColecaoRestaurantes colecao = new ColecaoRestaurantes();
        for (String caminho : caminhos) {
            File arquivo = new File(caminho);
            if (arquivo.exists() && arquivo.isFile()) {
                colecao.lerCsv(caminho);
                return colecao;
            }
        }

        throw new FileNotFoundException("Arquivo CSV nao encontrado.");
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

class Restaurante{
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

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCidade() {
        return cidade;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public double getAvaliacao() {
        return avaliacao;
    }

    public String[] getTiposCozinha() {
        return tiposCozinha;
    }

    public String getFaixaPreco() {
        return faixaPreco;
    }

    public Hora getHorarioAbertura() {
        return horarioAbertura;
    }

    public Hora getHorarioFechamento() {
        return horarioFechamento;
    }

    public Data getDataAbertura() {
        return dataAbertura;
    }

    public boolean isAberto() {
        return aberto;
    }

    public static Restaurante parseRestaurante(String s){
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

    public String formatar(){
        String tipos = String.join(",", tiposCozinha);
        String avaliacaoFormatada = String.format(Locale.US, "%.1f", avaliacao);
        return "[" + id + " ## " + nome + " ## " + cidade + " ## " + capacidade + " ## "
                + avaliacaoFormatada + " ## [" + tipos + "] ## " + faixaPreco + " ## "
                + horarioAbertura.formatar() + "-" + horarioFechamento.formatar() + " ## "
                + dataAbertura.formatar() + " ## " + aberto + "]";
    }
}

class Data{
    private int ano;
    private int mes;
    private int dia;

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

    public static Data parseData(String s){
        String[] partes = s.split("-", -1);
        int ano = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int dia = Integer.parseInt(partes[2]);
        return new Data(ano, mes, dia);
    }

    public String formatar(){
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
}
 
class Hora{
    private int hora;
    private int minuto;

    public Hora(int hora, int minuto) {
        this.hora = hora;
        this.minuto = minuto;
    }

    public int getHora() {
        return hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public static Hora parseHora(String s){
        String[] partes = s.split(":", -1);
        int hora = Integer.parseInt(partes[0]);
        int minuto = Integer.parseInt(partes[1]);
        return new Hora(hora, minuto);
    }

    public String formatar(){
        return String.format("%02d:%02d", hora, minuto);
    }
}

class OrdenacaoHeapsort {
    private static int compararPorDataEmpate(Restaurante a, Restaurante b) {
        Data dataA = a.getDataAbertura();
        Data dataB = b.getDataAbertura();
        
        if (dataA.getAno() != dataB.getAno()) {
            return dataA.getAno() - dataB.getAno();
        }
        if (dataA.getMes() != dataB.getMes()) {
            return dataA.getMes() - dataB.getMes();
        }
        if (dataA.getDia() != dataB.getDia()) {
            return dataA.getDia() - dataB.getDia();
        }
        return a.getNome().compareTo(b.getNome());
    }
    
    public static void ordenarPorDataAbertura(Restaurante[] restaurantes, int tamanho, long[] comparacoes, long[] movimentacoes) {
        if (tamanho <= 1) return;
        
        for (int i = tamanho / 2 - 1; i >= 0; i--) {
            heapify(restaurantes, tamanho, i, comparacoes, movimentacoes);
        }
        
        for (int i = tamanho - 1; i > 0; i--) {
            Restaurante temp = restaurantes[0];
            restaurantes[0] = restaurantes[i];
            restaurantes[i] = temp;
            movimentacoes[0]++;
            
            heapify(restaurantes, i, 0, comparacoes, movimentacoes);
        }
    }
    
    private static void heapify(Restaurante[] arr, int n, int i, long[] comparacoes, long[] movimentacoes) {
        int maior = i;
        int esq = 2 * i + 1;
        int dir = 2 * i + 2;
        
        if (esq < n) {
            comparacoes[0]++;
            if (compararPorDataEmpate(arr[esq], arr[maior]) > 0) {
                maior = esq;
            }
        }
        
        if (dir < n) {
            comparacoes[0]++;
            if (compararPorDataEmpate(arr[dir], arr[maior]) > 0) {
                maior = dir;
            }
        }
        
        if (maior != i) {
            Restaurante temp = arr[i];
            arr[i] = arr[maior];
            arr[maior] = temp;
            movimentacoes[0]++;
            
            heapify(arr, n, maior, comparacoes, movimentacoes);
        }
    }
}

public class tp02q09 {
    public static void main (String[] args) throws Exception {
        Scanner sc = new Scanner (System.in);
        ColecaoRestaurantes colecao = ColecaoRestaurantes.lerCsv();
        Restaurante[] selecionados = new Restaurante[16];
        int tamanhoSelecionados = 0;
        long[] comparacoes = {0};
        long[] movimentacoes = {0};
        long inicio = System.nanoTime();

        while (sc.hasNextInt()) {
            int id = sc.nextInt();
            if (id == -1) {
                break;
            }

            Restaurante restaurante = colecao.buscarPorId(id);
            if (restaurante != null) {
                if (tamanhoSelecionados == selecionados.length) {
                    selecionados = Arrays.copyOf(selecionados, selecionados.length * 2);
                }
                selecionados[tamanhoSelecionados] = restaurante;
                tamanhoSelecionados++;
                movimentacoes[0]++;
            }
        }

        OrdenacaoHeapsort.ordenarPorDataAbertura(selecionados, tamanhoSelecionados, comparacoes, movimentacoes);

        for (int i = 0; i < tamanhoSelecionados; i++) {
            System.out.println(selecionados[i].formatar());
        }

        long fim = System.nanoTime();
        double tempo = (fim - inicio) / 1_000_000_000.0;
        try (PrintWriter writer = new PrintWriter(new FileWriter("843283_heapsort.txt"))) {
            writer.printf("843283\t%.6f\t%d\t%d%n", tempo, comparacoes[0], movimentacoes[0]);
        }

        sc.close();
    }
}
