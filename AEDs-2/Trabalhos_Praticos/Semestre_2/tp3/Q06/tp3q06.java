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
				this.restaurantes[i] = Restaurante.parseRestaurante(linha);
				i++;
			}
		}
		br.close();
	}

	public static ColecaoRestaurantes lerCsv() throws IOException {
		String[] caminhos = {
			"../restaurantes.csv",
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

	public Data getDataAbertura() {
		return dataAbertura;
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

	public int getAno() {
		return ano;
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

class PilhaRestaurantes {
	private Restaurante[] elementos;
	private int topo;

	public PilhaRestaurantes() {
		this.elementos = new Restaurante[10];
		this.topo = -1;
	}

	private void redimensionar() {
		if (topo + 1 == elementos.length) {
			Restaurante[] novoArray = new Restaurante[elementos.length * 2];
			System.arraycopy(elementos, 0, novoArray, 0, elementos.length);
			elementos = novoArray;
		}
	}

	public void empilhar(Restaurante restaurante) {
		redimensionar();
		elementos[++topo] = restaurante;
	}

	public Restaurante desempilhar() {
		if (topo < 0) {
			return null;
		}
		Restaurante removido = elementos[topo];
		elementos[topo] = null;
		topo--;
		return removido;
	}

	public void mostrar() {
		for (int i = topo; i >= 0; i--) {
			System.out.print(elementos[i].formatar() + "\r\n");
		}
	}
}

public class tp3q06 {
	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		ColecaoRestaurantes colecao = ColecaoRestaurantes.lerCsv();
		PilhaRestaurantes pilha = new PilhaRestaurantes();

		int id;
		while (sc.hasNextInt()) {
			id = sc.nextInt();
			if (id == -1) {
				break;
			}
			Restaurante restaurante = colecao.buscarPorId(id);
			if (restaurante != null) {
				pilha.empilhar(restaurante);
			}
		}

		if (sc.hasNextLine()) {
			sc.nextLine();
		}

		int n = sc.nextInt();
		if (sc.hasNextLine()) {
			sc.nextLine();
		}

		for (int i = 0; i < n; i++) {
			String linha = sc.nextLine();
			if (linha.trim().isEmpty()) {
				i--;
				continue;
			}

			String[] partes = linha.split(" ");
			String comando = partes[0];

			if (comando.equals("I")) {
				int idRestaurante = Integer.parseInt(partes[1]);
				Restaurante restaurante = colecao.buscarPorId(idRestaurante);
				if (restaurante != null) {
					pilha.empilhar(restaurante);
				}
			} else if (comando.equals("R")) {
				Restaurante removido = pilha.desempilhar();
				if (removido != null) {
					System.out.print("(R)" + removido.getNome() + "\r\n");
				}
			}
		}

		pilha.mostrar();
		sc.close();
	}
}
