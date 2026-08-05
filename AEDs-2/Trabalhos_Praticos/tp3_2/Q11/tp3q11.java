import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;
import java.util.Scanner;

class ColecaoRestaurantes {
	private Restaurante[] restaurantes;
	private int tamanho;

	public ColecaoRestaurantes() {
		this.restaurantes = new Restaurante[0];
		this.tamanho = 0;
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
			"../restaurantes.csv",
			"../../CSV/restaurantes.csv",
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

	public int getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public double getAvaliacao() {
		return avaliacao;
	}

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

	public Data(int ano, int mes, int dia) {
		this.ano = ano;
		this.mes = mes;
		this.dia = dia;
	}

	public static Data parseData(String s) {
		String[] partes = s.split("-", -1);
		int ano = Integer.parseInt(partes[0]);
		int mes = Integer.parseInt(partes[1]);
		int dia = Integer.parseInt(partes[2]);
		return new Data(ano, mes, dia);
	}

	public String formatar() {
		return String.format("%02d/%02d/%04d", dia, mes, ano);
	}
}

class Hora {
	private int hora;
	private int minuto;

	public Hora(int hora, int minuto) {
		this.hora = hora;
		this.minuto = minuto;
	}

	public static Hora parseHora(String s) {
		String[] partes = s.split(":", -1);
		int hora = Integer.parseInt(partes[0]);
		int minuto = Integer.parseInt(partes[1]);
		return new Hora(hora, minuto);
	}

	public String formatar() {
		return String.format("%02d:%02d", hora, minuto);
	}
}

class No {
	public Restaurante elemento;
	public No ant;
	public No prox;

	public No(Restaurante elemento) {
		this.elemento = elemento;
		this.ant = null;
		this.prox = null;
	}
}

class ListaDuplaRestaurantes {
	private final No sentinela;
	private No ultimo;
	private long comparacoes;
	private long movimentacoes;

	public ListaDuplaRestaurantes() {
		sentinela = new No(null);
		ultimo = sentinela;
		comparacoes = 0;
		movimentacoes = 0;
	}

	public void inserirFim(Restaurante restaurante) {
		No novo = new No(restaurante);
		novo.ant = ultimo;
		ultimo.prox = novo;
		ultimo = novo;
	}

	public void quicksort() {
		int tamanho = contar();
		if (tamanho <= 1) {
			return;
		}

		Restaurante[] vet = new Restaurante[tamanho];
		int i = 0;
		for (No atual = sentinela.prox; atual != null; atual = atual.prox) {
			vet[i++] = atual.elemento;
		}

		quicksort(vet, 0, vet.length - 1);

		i = 0;
		for (No atual = sentinela.prox; atual != null; atual = atual.prox) {
			atual.elemento = vet[i++];
			movimentacoes++;
		}
	}

	private int contar() {
		int total = 0;
		for (No atual = sentinela.prox; atual != null; atual = atual.prox) {
			total++;
		}
		return total;
	}

	private void quicksort(Restaurante[] vet, int esq, int dir) {
		int i = esq;
		int j = dir;
		Restaurante pivo = vet[(esq + dir) / 2];

		while (i <= j) {
			while (comparar(vet[i], pivo) < 0) {
				i++;
			}
			while (comparar(vet[j], pivo) > 0) {
				j--;
			}

			if (i <= j) {
				Restaurante tmp = vet[i];
				vet[i] = vet[j];
				vet[j] = tmp;
				movimentacoes += 3;
				i++;
				j--;
			}
		}

		if (esq < j) {
			quicksort(vet, esq, j);
		}
		if (i < dir) {
			quicksort(vet, i, dir);
		}
	}

	private int comparar(Restaurante a, Restaurante b) {
		comparacoes++;
		if (a.getAvaliacao() < b.getAvaliacao()) {
			return -1;
		}
		if (a.getAvaliacao() > b.getAvaliacao()) {
			return 1;
		}
		return a.getNome().compareTo(b.getNome());
	}

	public void mostrar() {
		for (No atual = sentinela.prox; atual != null; atual = atual.prox) {
			System.out.print(atual.elemento.formatar() + "\r\n");
		}
	}

	public long getComparacoes() {
		return comparacoes;
	}

	public long getMovimentacoes() {
		return movimentacoes;
	}
}

public class tp3q11 {
	private static void escreverLog(long comparacoes, long movimentacoes, double tempoSegundos) {
		try (PrintWriter writer = new PrintWriter("843283_quicksort_flexivel.txt")) {
			writer.printf(Locale.US, "843283\t%.6f\t%d\t%d%n", tempoSegundos, comparacoes, movimentacoes);
		} catch (IOException ignored) {
		}
	}

	private static void registrarIds(Scanner sc, ColecaoRestaurantes colecao, ListaDuplaRestaurantes lista) {
		while (sc.hasNextInt()) {
			int id = sc.nextInt();
			if (id == -1) {
				break;
			}
			Restaurante restaurante = colecao.buscarPorId(id);
			if (restaurante != null) {
				lista.inserirFim(restaurante);
			}
		}
	}

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		ColecaoRestaurantes colecao = ColecaoRestaurantes.lerCsv();
		ListaDuplaRestaurantes lista = new ListaDuplaRestaurantes();
		long inicio = System.nanoTime();

		registrarIds(sc, colecao, lista);

		lista.quicksort();
		lista.mostrar();

		long fim = System.nanoTime();
		double tempoSegundos = (fim - inicio) / 1_000_000_000.0;
		escreverLog(lista.getComparacoes(), lista.getMovimentacoes(), tempoSegundos);
		sc.close();
	}
}
