import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

class ColecaoRestaurantes {
	private Restaurante[] restaurantes;
	private int tamanho;

	public ColecaoRestaurantes() {}

	public void lerCsv(String path) throws IOException {
		Scanner sc = new Scanner(new File(path));
		if (!sc.hasNextLine()) {
			sc.close();
			this.restaurantes = new Restaurante[0];
			this.tamanho = 0;
			return;
		}
		String linha = sc.nextLine();

		int quantidade = 0;
		while (sc.hasNextLine()) {
			linha = sc.nextLine();
			if (!linha.trim().isEmpty()) {
				quantidade++;
			}
		}
		sc.close();

		this.restaurantes = new Restaurante[quantidade];
		this.tamanho = quantidade;

		sc = new Scanner(new File(path));
		sc.nextLine();
		int i = 0;
		while (sc.hasNextLine()) {
			linha = sc.nextLine();
			if (!linha.trim().isEmpty()) {
				this.restaurantes[i] = Restaurante.parseRestaurante(linha);
				i++;
			}
		}
		sc.close();
	}

	public static ColecaoRestaurantes lerCsv() throws IOException {
		ColecaoRestaurantes colecao = new ColecaoRestaurantes();
		colecao.lerCsv("../tmp/restaurantes.csv");
		return colecao;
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

	public int getId() { return id; }
	public String getNome() { return nome; }
	public double getAvaliacao() { return avaliacao; }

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

	public Data(int ano, int mes, int dia) { this.ano = ano; this.mes = mes; this.dia = dia; }

	public static Data parseData(String s) {
		String[] partes = s.split("-", -1);
		int ano = Integer.parseInt(partes[0]);
		int mes = Integer.parseInt(partes[1]);
		int dia = Integer.parseInt(partes[2]);
		return new Data(ano, mes, dia);
	}

	public String formatar() { return String.format("%02d/%02d/%04d", dia, mes, ano); }
}

class Hora {
	private int hora;
	private int minuto;

	public Hora(int hora, int minuto) { this.hora = hora; this.minuto = minuto; }

	public static Hora parseHora(String s) {
		String[] partes = s.split(":", -1);
		int hora = Integer.parseInt(partes[0]);
		int minuto = Integer.parseInt(partes[1]);
		return new Hora(hora, minuto);
	}

	public String formatar() { return String.format("%02d:%02d", hora, minuto); }
}

class TabelaHashRehash {
    private Restaurante[] tabela;
    private int tamanho;

    public TabelaHashRehash() {
        this.tamanho = 83;
        this.tabela = new Restaurante[tamanho];
        for (int i = 0; i < tamanho; i++) {
            tabela[i] = null;
        }
    }

    private int calcularSomaAscii(String nome) {
        int soma = 0;
        for (int i = 0; i < nome.length(); i++) {
            soma += (int) nome.charAt(i);
        }
        return soma;
    }

    private int hash1(int soma) {
        return soma % tamanho;
    }

    private int hash2(int soma) {
        return (soma + 1) % tamanho;
    }

    public void inserir(Restaurante r) {
        int soma = calcularSomaAscii(r.getNome());
        int pos = hash1(soma);

        if (tabela[pos] == null) {
            tabela[pos] = r;
        } else {
            pos = hash2(soma);
            if (tabela[pos] == null) {
                tabela[pos] = r;
            } else {
                System.out.print(r.getNome() + "\r\n");
            }
        }
    }

    public long pesquisar(String nome) {
        long comparacoes = 0;
        int soma = calcularSomaAscii(nome);
        int pos = hash1(soma);
        int encontrada = -1;

        if (tabela[pos] != null) {
            comparacoes++;
            if (tabela[pos].getNome().equals(nome)) {
                encontrada = pos;
            }
        }

        if (encontrada == -1) {
            pos = hash2(soma);
            if (tabela[pos] != null) {
                comparacoes++;
                if (tabela[pos].getNome().equals(nome)) {
                    encontrada = pos;
                }
            }
        }

        if (encontrada != -1) {
            System.out.print(encontrada + " " + tabela[encontrada].formatar() + "\r\n");
        } else {
            System.out.print("-1\r\n");
        }
        
        return comparacoes;
    }
}

public class tp4q04 {
	private static void escreverLog(long comparacoes, double tempoSegundos) {
		try {
			FileWriter writer = new FileWriter("843283_hash_rehash.txt");
			writer.write("843283\t" + comparacoes + "\t" + String.format(Locale.US, "%.6f", tempoSegundos) + "\n");
			writer.close();
		} catch (Exception ignored) {}
	}

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		ColecaoRestaurantes colecao = ColecaoRestaurantes.lerCsv();
		TabelaHashRehash th = new TabelaHashRehash();

		while (sc.hasNextInt()) {
			int id = sc.nextInt();
			if (id == -1) break;
			Restaurante r = colecao.buscarPorId(id);
			if (r != null) {
				th.inserir(r);
			}
		}

		sc.nextLine();

		long comparacoes = 0;
		long inicio = System.nanoTime();

		String linha;
		while (sc.hasNextLine()) {
			linha = sc.nextLine();
			if (linha.equals("FIM")) break;
			comparacoes += th.pesquisar(linha);
		}

		long fim = System.nanoTime();
		double tempoSegundos = (fim - inicio) / 1_000_000_000.0;

		escreverLog(comparacoes, tempoSegundos);
		sc.close();
	}
}
