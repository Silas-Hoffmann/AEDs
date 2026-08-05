import java.util.*;
import java.io.*;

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
				this.restaurantes[i++] = Restaurante.parseRestaurante(linha);
			}
		}
		br.close();
	}

	public static ColecaoRestaurantes lerCsv() throws IOException {
		String[] caminhos = {
			"../restaurantes.csv",
			"../../restaurantes.csv",
			"AEDs-2/Trabalhos_Praticos/Semestre_2/tp3/restaurantes.csv",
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

	public static Restaurante parseRestaurante(String s) {
		String[] partes = s.split(",", -1);
		int id = Integer.parseInt(partes[0].trim());
		String nome = partes[1].trim();
		String cidade = partes[2].trim();
		int capacidade = Integer.parseInt(partes[3].trim());
		double avaliacao = Double.parseDouble(partes[4].trim());
		String[] tiposCozinhaRaw = partes[5].split(";", -1);
		String[] tiposCozinha = new String[tiposCozinhaRaw.length];
		for (int i = 0; i < tiposCozinhaRaw.length; i++) tiposCozinha[i] = tiposCozinhaRaw[i].trim();
		String faixaPreco = partes[6].trim();

		String[] horario = partes[7].split("-", -1);
		Hora horarioAbertura = Hora.parseHora(horario[0].trim());
		Hora horarioFechamento = Hora.parseHora(horario[1].trim());

		Data dataAbertura = Data.parseData(partes[8].trim());
		boolean aberto = Boolean.parseBoolean(partes[9].trim());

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

public class tp3q01 {
	private static void ordenarSelecaoParcialPorNome(Restaurante[] vet, int n, int k,
													 long[] comparacoes, long[] movimentacoes) {
		int limite = Math.min(k, n);

		for (int i = 0; i < limite - 1; i++) {
			int menor = i;

			for (int j = i + 1; j < n; j++) {
				comparacoes[0]++;
				if (vet[j].getNome().compareTo(vet[menor].getNome()) < 0) {
					menor = j;
				}
			}

			if (menor != i) {
				Restaurante tmp = vet[i];
				vet[i] = vet[menor];
				vet[menor] = tmp;
				movimentacoes[0] += 3;
			}
		}
	}

	private static void escreverLog(String nomeArquivo, long comparacoes, long movimentacoes,
									double tempoSegundos) {
		try (PrintWriter pw = new PrintWriter(new FileWriter(nomeArquivo))) {
			pw.printf(Locale.US, "843283\t%.6f\t%d\t%d%n", tempoSegundos, comparacoes, movimentacoes);
		} catch (IOException ignored) {
		}
	}

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		ColecaoRestaurantes colecao = ColecaoRestaurantes.lerCsv();

		ArrayList<Restaurante> selecionados = new ArrayList<>();
		while (sc.hasNextInt()) {
			int id = sc.nextInt();
			if (id == -1) {
				break;
			}

			Restaurante restaurante = colecao.buscarPorId(id);
			if (restaurante != null) {
				selecionados.add(restaurante);
			}
		}

		Restaurante[] vetor = selecionados.toArray(new Restaurante[0]);
		long[] comparacoes = new long[1];
		long[] movimentacoes = new long[1];
		long inicio = System.nanoTime();

		ordenarSelecaoParcialPorNome(vetor, vetor.length, 10, comparacoes, movimentacoes);

		for (Restaurante restaurante : vetor) {
			System.out.print(restaurante.formatar() + "\r\n");
		}

		long fim = System.nanoTime();
		double tempoSegundos = (fim - inicio) / 1_000_000_000.0;
		escreverLog("843283_selecao_parcial.txt", comparacoes[0], movimentacoes[0], tempoSegundos);
		sc.close();
	}
}
