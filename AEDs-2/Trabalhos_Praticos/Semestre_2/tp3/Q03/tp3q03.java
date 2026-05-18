import java.util.*;
import java.io.*;

class ColecaoRestaurantesQ3 {
	private RestauranteQ3[] restaurantes;
	private int tamanho;

	public ColecaoRestaurantesQ3() {
		this.restaurantes = new RestauranteQ3[0];
		this.tamanho = 0;
	}

	public void lerCsv(String path) throws IOException {
		BufferedReader br = new BufferedReader(new FileReader(path));
		String linha = br.readLine();

		if (linha == null) {
			br.close();
			this.restaurantes = new RestauranteQ3[0];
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

		this.restaurantes = new RestauranteQ3[quantidade];
		this.tamanho = quantidade;

		br = new BufferedReader(new FileReader(path));
		br.readLine();
		int i = 0;
		while ((linha = br.readLine()) != null) {
			if (!linha.trim().isEmpty()) {
				this.restaurantes[i++] = RestauranteQ3.parseRestaurante(linha);
			}
		}
		br.close();
	}

	public static ColecaoRestaurantesQ3 lerCsv() throws IOException {
		String[] caminhos = {
			"../restaurantes.csv",
			"../../restaurantes.csv",
			"AEDs-2/Trabalhos_Praticos/Semestre_2/tp3/restaurantes.csv",
			"../CSV/restaurantes.csv",
			"CSV/restaurantes.csv",
			"restaurantes.csv",
			"/tmp/restaurantes.csv"
		};

		ColecaoRestaurantesQ3 colecao = new ColecaoRestaurantesQ3();
		for (String caminho : caminhos) {
			File arquivo = new File(caminho);
			if (arquivo.exists() && arquivo.isFile()) {
				colecao.lerCsv(caminho);
				return colecao;
			}
		}

		throw new FileNotFoundException("Arquivo CSV nao encontrado.");
	}

	public RestauranteQ3 buscarPorId(int id) {
		for (int i = 0; i < tamanho; i++) {
			if (restaurantes[i].getId() == id) {
				return restaurantes[i];
			}
		}
		return null;
	}
}

class RestauranteQ3 {
	private int id;
	private String nome;
	private String cidade;
	private int capacidade;
	private double avaliacao;
	private String[] tiposCozinha;
	private String faixaPreco;
	private HoraQ3 horarioAbertura;
	private HoraQ3 horarioFechamento;
	private DataQ3 dataAbertura;
	private boolean aberto;

	public RestauranteQ3(int id, String nome, String cidade, int capacidade, double avaliacao,
					   String[] tiposCozinha, String faixaPreco, HoraQ3 horarioAbertura,
					   HoraQ3 horarioFechamento, DataQ3 dataAbertura, boolean aberto) {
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

	public double getAvaliacao() {
		return avaliacao;
	}

	public static RestauranteQ3 parseRestaurante(String s) {
		String[] partes = s.split(",", -1);
		int id = Integer.parseInt(partes[0]);
		String nome = partes[1];
		String cidade = partes[2];
		int capacidade = Integer.parseInt(partes[3]);
		double avaliacao = Double.parseDouble(partes[4]);
		String[] tiposCozinha = partes[5].split(";", -1);
		String faixaPreco = partes[6];

		String[] horario = partes[7].split("-", -1);
		HoraQ3 horarioAbertura = HoraQ3.parseHora(horario[0]);
		HoraQ3 horarioFechamento = HoraQ3.parseHora(horario[1]);

		DataQ3 dataAbertura = DataQ3.parseData(partes[8]);
		boolean aberto = Boolean.parseBoolean(partes[9]);

		return new RestauranteQ3(id, nome, cidade, capacidade, avaliacao, tiposCozinha, faixaPreco,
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

class DataQ3 {
	private int ano;
	private int mes;
	private int dia;

	public DataQ3(int ano, int mes, int dia) {
		this.ano = ano;
		this.mes = mes;
		this.dia = dia;
	}

	public static DataQ3 parseData(String s) {
		String[] partes = s.split("-", -1);
		int ano = Integer.parseInt(partes[0]);
		int mes = Integer.parseInt(partes[1]);
		int dia = Integer.parseInt(partes[2]);
		return new DataQ3(ano, mes, dia);
	}

	public String formatar() {
		return String.format("%02d/%02d/%04d", dia, mes, ano);
	}
}

class HoraQ3 {
	private int hora;
	private int minuto;

	public HoraQ3(int hora, int minuto) {
		this.hora = hora;
		this.minuto = minuto;
	}

	public static HoraQ3 parseHora(String s) {
		String[] partes = s.split(":", -1);
		int hora = Integer.parseInt(partes[0]);
		int minuto = Integer.parseInt(partes[1]);
		return new HoraQ3(hora, minuto);
	}

	public String formatar() {
		return String.format("%02d:%02d", hora, minuto);
	}
}

public class tp3q03 {
	private static int compararRestaurantes(RestauranteQ3 a, RestauranteQ3 b) {
		int cmpAvaliacao = Double.compare(a.getAvaliacao(), b.getAvaliacao());
		if (cmpAvaliacao != 0) {
			return cmpAvaliacao;
		}
		return a.getNome().compareTo(b.getNome());
	}

	private static void swap(RestauranteQ3[] a, int i, int j, long[] movimentacoes) {
		RestauranteQ3 tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
		movimentacoes[0] += 3;
	}

	private static int partition(RestauranteQ3[] a, int left, int right, long[] comparacoes, long[] movimentacoes) {
		RestauranteQ3 pivot = a[(left + right) / 2];
		int i = left;
		int j = right;
		while (i <= j) {
			while (true) {
				comparacoes[0]++;
				if (compararRestaurantes(a[i], pivot) < 0) i++; else break;
			}
			while (true) {
				comparacoes[0]++;
				if (compararRestaurantes(a[j], pivot) > 0) j--; else break;
			}
			if (i <= j) {
				swap(a, i, j, movimentacoes);
				i++;
				j--;
			}
		}
		return i - 1;
	}

	private static void quicksortParcial(RestauranteQ3[] a, int left, int right, int k, long[] comparacoes, long[] movimentacoes) {
		if (left >= right || left >= k) return;
		int idx = partition(a, left, right, comparacoes, movimentacoes);

		// ordenar esquerda sempre (pois pode conter elementos até k)
		quicksortParcial(a, left, idx, k, comparacoes, movimentacoes);

		// só ordenar direita se o índice do pivô for menor que k-1
		if (idx + 1 < k) {
			quicksortParcial(a, idx + 1, right, k, comparacoes, movimentacoes);
		}
	}

	private static void escreverLog(String nomeArquivo, long comparacoes, long movimentacoes, double tempoSegundos) {
		try (PrintWriter pw = new PrintWriter(new FileWriter(nomeArquivo))) {
			pw.printf(Locale.US, "843283\t%.6f\t%d\t%d%n", tempoSegundos, comparacoes, movimentacoes);
		} catch (IOException ignored) {
		}
	}

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		ColecaoRestaurantesQ3 colecao = ColecaoRestaurantesQ3.lerCsv();

		ArrayList<RestauranteQ3> selecionados = new ArrayList<>();
		while (sc.hasNextInt()) {
			int id = sc.nextInt();
			if (id == -1) break;
			RestauranteQ3 r = colecao.buscarPorId(id);
			if (r != null) selecionados.add(r);
		}

		RestauranteQ3[] vetor = selecionados.toArray(new RestauranteQ3[0]);
		long[] comparacoes = new long[1];
		long[] movimentacoes = new long[1];
		long inicio = System.nanoTime();

		quicksortParcial(vetor, 0, vetor.length - 1, 10, comparacoes, movimentacoes);

		for (RestauranteQ3 r : vetor) {
			System.out.println(r.formatar());
		}

		long fim = System.nanoTime();
		double tempoSegundos = (fim - inicio) / 1_000_000_000.0;
		escreverLog("843283_quicksort_parcial.txt", comparacoes[0], movimentacoes[0], tempoSegundos);
		sc.close();
	}
}
