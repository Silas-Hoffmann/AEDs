import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;
import java.util.Scanner;

class ColecaoRestaurantes12 {
	private Restaurante12[] restaurantes;
	private int tamanho;

	public ColecaoRestaurantes12() {}

	public void lerCsv(String path) throws IOException {
		BufferedReader br = new BufferedReader(new FileReader(path));
		String linha = br.readLine();

		if (linha == null) {
			br.close();
			this.restaurantes = new Restaurante12[0];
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

		this.restaurantes = new Restaurante12[quantidade];
		this.tamanho = quantidade;

		br = new BufferedReader(new FileReader(path));
		br.readLine();
		int i = 0;
		while ((linha = br.readLine()) != null) {
			if (!linha.trim().isEmpty()) {
				this.restaurantes[i] = Restaurante12.parseRestaurante(linha);
				i++;
			}
		}
		br.close();
	}

	public static ColecaoRestaurantes12 lerCsv() throws IOException {
		String[] caminhos = {
			"../restaurantes.csv",
			"../../CSV/restaurantes.csv",
			"../CSV/restaurantes.csv",
			"CSV/restaurantes.csv",
			"restaurantes.csv",
			"/tmp/restaurantes.csv"
		};

		ColecaoRestaurantes12 colecao = new ColecaoRestaurantes12();
		for (String caminho : caminhos) {
			File arquivo = new File(caminho);
			if (arquivo.exists() && arquivo.isFile()) {
				colecao.lerCsv(caminho);
				return colecao;
			}
		}

		throw new FileNotFoundException("Arquivo CSV nao encontrado.");
	}

	public Restaurante12 buscarPorId(int id) {
		for (int i = 0; i < tamanho; i++) {
			if (restaurantes[i].getId() == id) {
				return restaurantes[i];
			}
		}
		return null;
	}
}

class Restaurante12 {
	private int id;
	private String nome;
	private String cidade;
	private int capacidade;
	private double avaliacao;
	private String[] tiposCozinha;
	private String faixaPreco;
	private Hora12 horarioAbertura;
	private Hora12 horarioFechamento;
	private Data12 dataAbertura;
	private boolean aberto;

	public Restaurante12(int id, String nome, String cidade, int capacidade, double avaliacao,
					   String[] tiposCozinha, String faixaPreco, Hora12 horarioAbertura,
					   Hora12 horarioFechamento, Data12 dataAbertura, boolean aberto) {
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

	public int getId() { return id; }
	public String getNome() { return nome; }
	public double getAvaliacao() { return avaliacao; }

	public static Restaurante12 parseRestaurante(String s) {
		String[] partes = s.split(",", -1);
		int id = Integer.parseInt(partes[0]);
		String nome = partes[1];
		String cidade = partes[2];
		int capacidade = Integer.parseInt(partes[3]);
		double avaliacao = Double.parseDouble(partes[4]);
		String[] tiposCozinha = partes[5].split(";", -1);
		String faixaPreco = partes[6];

		String[] horario = partes[7].split("-", -1);
		Hora12 horarioAbertura = Hora12.parseHora(horario[0]);
		Hora12 horarioFechamento = Hora12.parseHora(horario[1]);

		Data12 dataAbertura = Data12.parseData(partes[8]);
		boolean aberto = Boolean.parseBoolean(partes[9]);

		return new Restaurante12(id, nome, cidade, capacidade, avaliacao, tiposCozinha, faixaPreco,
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

class Data12 {
	private int ano;
	private int mes;
	private int dia;

	public Data12(int ano, int mes, int dia) { this.ano = ano; this.mes = mes; this.dia = dia; }

	public static Data12 parseData(String s) {
		String[] partes = s.split("-", -1);
		int ano = Integer.parseInt(partes[0]);
		int mes = Integer.parseInt(partes[1]);
		int dia = Integer.parseInt(partes[2]);
		return new Data12(ano, mes, dia);
	}

	public String formatar() { return String.format("%02d/%02d/%04d", dia, mes, ano); }
}

class Hora12 {
	private int hora;
	private int minuto;

	public Hora12(int hora, int minuto) { this.hora = hora; this.minuto = minuto; }

	public static Hora12 parseHora(String s) {
		String[] partes = s.split(":", -1);
		int hora = Integer.parseInt(partes[0]);
		int minuto = Integer.parseInt(partes[1]);
		return new Hora12(hora, minuto);
	}

	public String formatar() { return String.format("%02d:%02d", hora, minuto); }
}

class NoArvore {
	public Restaurante12 elemento;
	public NoArvore esq;
	public NoArvore dir;

	public NoArvore(Restaurante12 elemento) {
		this.elemento = elemento;
		this.esq = null;
		this.dir = null;
	}
}

class ArvoreBinaria {
	private NoArvore raiz;

	public ArvoreBinaria() { raiz = null; }

	public void inserir(Restaurante12 r) {
		raiz = inserirRec(raiz, r);
	}

	private NoArvore inserirRec(NoArvore no, Restaurante12 r) {
		if (no == null) {
			return new NoArvore(r);
		}
		int cmp = r.getNome().compareTo(no.elemento.getNome());
		if (cmp < 0) {
			no.esq = inserirRec(no.esq, r);
		} else if (cmp > 0) {
			no.dir = inserirRec(no.dir, r);
		} // se igual, não insere
		return no;
	}

	public boolean pesquisarComCaminho(String chave, StringBuilder caminho, long[] comparacoes) {
		NoArvore atual = raiz;
		if (atual == null) {
			caminho.append("raiz ");
			comparacoes[0]++;
			caminho.append("NAO");
			return false;
		}

		caminho.append("raiz");
		while (atual != null) {
			comparacoes[0]++;
			int cmp = chave.compareTo(atual.elemento.getNome());
			if (cmp == 0) {
				caminho.append(" ");
				caminho.append("SIM");
				return true;
			} else if (cmp < 0) {
				caminho.append(" esq");
				atual = atual.esq;
			} else {
				caminho.append(" dir");
				atual = atual.dir;
			}
		}

		caminho.append(" ");
		caminho.append("NAO");
		return false;
	}

	public void imprimirEmOrdem() {
		imprimirRec(raiz);
	}

	private void imprimirRec(NoArvore no) {
		if (no == null) return;
		imprimirRec(no.esq);
		System.out.print(no.elemento.formatar() + "\r\n");
		imprimirRec(no.dir);
	}
}

public class tp3q12 {
	private static void escreverLog(long comparacoes, double tempoSegundos) {
		try (PrintWriter writer = new PrintWriter("matrícula_arvore_binaria.txt")) {
			writer.printf(Locale.US, "843283\t%d\t%.6f%n", comparacoes, tempoSegundos);
		} catch (IOException ignored) {}
	}

	private static void registrarIds(Scanner sc, ColecaoRestaurantes12 colecao, ArvoreBinaria arvore) {
		while (sc.hasNextInt()) {
			int id = sc.nextInt();
			if (id == -1) break;
			Restaurante12 r = colecao.buscarPorId(id);
			if (r != null) {
				arvore.inserir(r);
			}
		}
	}

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		ColecaoRestaurantes12 colecao = ColecaoRestaurantes12.lerCsv();
		ArvoreBinaria arvore = new ArvoreBinaria();

		registrarIds(sc, colecao, arvore);

		// consumir remainder da linha antes das pesquisas
		sc.nextLine();

		long comparacoes = 0;
		long inicio = System.nanoTime();

		String linha;
		while (sc.hasNextLine()) {
			linha = sc.nextLine();
			if (linha.equals("FIM")) break;
			StringBuilder caminho = new StringBuilder();
			long[] comps = new long[1];
			arvore.pesquisarComCaminho(linha, caminho, comps);
			comparacoes += comps[0];
			System.out.print(caminho.toString() + "\r\n");
		}

		long fim = System.nanoTime();
		double tempoSegundos = (fim - inicio) / 1_000_000_000.0;

		arvore.imprimirEmOrdem();
		escreverLog(comparacoes, tempoSegundos);
		sc.close();
	}
}

