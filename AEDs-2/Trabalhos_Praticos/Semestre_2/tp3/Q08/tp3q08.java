import java.io.*;
import java.util.*;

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

class CelulaDupla {
	public Restaurante elemento;
	public CelulaDupla ant;
	public CelulaDupla prox;

	public CelulaDupla() {
		this(null);
	}

	public CelulaDupla(Restaurante elemento) {
		this.elemento = elemento;
		this.ant = null;
		this.prox = null;
	}
}

class ListaDuplaRestaurantes {
	private CelulaDupla primeiro;
	private CelulaDupla ultimo;
	private int tamanho;

	public ListaDuplaRestaurantes() {
		primeiro = new CelulaDupla();
		ultimo = primeiro;
		tamanho = 0;
	}

	public void inserirInicio(Restaurante restaurante) {
		CelulaDupla nova = new CelulaDupla(restaurante);
		nova.prox = primeiro.prox;
		nova.ant = primeiro;

		if (primeiro.prox != null) {
			primeiro.prox.ant = nova;
		} else {
			ultimo = nova;
		}

		primeiro.prox = nova;
		tamanho++;
	}

	public void inserirFim(Restaurante restaurante) {
		CelulaDupla nova = new CelulaDupla(restaurante);
		nova.ant = ultimo;
		ultimo.prox = nova;
		ultimo = nova;
		tamanho++;
	}

	public void inserir(Restaurante restaurante, int posicao) {
		if (posicao < 0 || posicao > tamanho) {
			throw new IndexOutOfBoundsException("Posição inválida");
		}
		if (posicao == 0) {
			inserirInicio(restaurante);
			return;
		}
		if (posicao == tamanho) {
			inserirFim(restaurante);
			return;
		}

		CelulaDupla anterior = obterCelula(posicao - 1);
		CelulaDupla nova = new CelulaDupla(restaurante);
		nova.prox = anterior.prox;
		nova.ant = anterior;
		anterior.prox.ant = nova;
		anterior.prox = nova;
		tamanho++;
	}

	public Restaurante removerInicio() {
		if (tamanho == 0) {
			return null;
		}

		CelulaDupla removida = primeiro.prox;
		primeiro.prox = removida.prox;

		if (removida.prox != null) {
			removida.prox.ant = primeiro;
		} else {
			ultimo = primeiro;
		}

		tamanho--;
		return removida.elemento;
	}

	public Restaurante removerFim() {
		if (tamanho == 0) {
			return null;
		}

		CelulaDupla removida = ultimo;
		ultimo = ultimo.ant;
		ultimo.prox = null;
		tamanho--;
		return removida.elemento;
	}

	public Restaurante remover(int posicao) {
		if (posicao < 0 || posicao >= tamanho) {
			return null;
		}
		if (posicao == 0) {
			return removerInicio();
		}
		if (posicao == tamanho - 1) {
			return removerFim();
		}

		CelulaDupla removida = obterCelula(posicao);
		removida.ant.prox = removida.prox;
		removida.prox.ant = removida.ant;
		tamanho--;
		return removida.elemento;
	}

	private CelulaDupla obterCelula(int posicao) {
		if (posicao < 0 || posicao >= tamanho) {
			return null;
		}

		CelulaDupla atual;
		if (posicao <= tamanho / 2) {
			atual = primeiro.prox;
			for (int i = 0; i < posicao; i++) {
				atual = atual.prox;
			}
		} else {
			atual = ultimo;
			for (int i = tamanho - 1; i > posicao; i--) {
				atual = atual.ant;
			}
		}
		return atual;
	}

	public void mostrar() {
		for (CelulaDupla atual = primeiro.prox; atual != null; atual = atual.prox) {
			System.out.println(atual.elemento.formatar());
		}
	}
}

public class tp3q08 {
	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		ColecaoRestaurantes colecao = ColecaoRestaurantes.lerCsv();
		ListaDuplaRestaurantes lista = new ListaDuplaRestaurantes();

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

		if (sc.hasNextLine()) {
			sc.nextLine();
		}

		int n = sc.nextInt();
		if (sc.hasNextLine()) {
			sc.nextLine();
		}

		for (int i = 0; i < n; i++) {
			String linha = sc.nextLine();
			String[] partes = linha.split(" ");
			String comando = partes[0];

			if (comando.equals("II")) {
				int idRestaurante = Integer.parseInt(partes[1]);
				Restaurante restaurante = colecao.buscarPorId(idRestaurante);
				if (restaurante != null) {
					lista.inserirInicio(restaurante);
				}
			} else if (comando.equals("I*")) {
				int posicao = Integer.parseInt(partes[1]);
				int idRestaurante = Integer.parseInt(partes[2]);
				Restaurante restaurante = colecao.buscarPorId(idRestaurante);
				if (restaurante != null) {
					lista.inserir(restaurante, posicao);
				}
			} else if (comando.equals("IF")) {
				int idRestaurante = Integer.parseInt(partes[1]);
				Restaurante restaurante = colecao.buscarPorId(idRestaurante);
				if (restaurante != null) {
					lista.inserirFim(restaurante);
				}
			} else if (comando.equals("RI")) {
				Restaurante removido = lista.removerInicio();
				if (removido != null) {
					System.out.println("(R)" + removido.getNome());
				}
			} else if (comando.equals("R*")) {
				int posicao = Integer.parseInt(partes[1]);
				Restaurante removido = lista.remover(posicao);
				if (removido != null) {
					System.out.println("(R)" + removido.getNome());
				}
			} else if (comando.equals("RF")) {
				Restaurante removido = lista.removerFim();
				if (removido != null) {
					System.out.println("(R)" + removido.getNome());
				}
			}
		}

		lista.mostrar();
		sc.close();
	}
}
