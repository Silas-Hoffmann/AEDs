import java.util.*;

class Celula {
	public int elemento;
	public Celula sup;
	public Celula inf;
	public Celula esq;
	public Celula dir;

	public Celula() {
		this(0);
	}

	public Celula(int elemento) {
		this.elemento = elemento;
		this.sup = null;
		this.inf = null;
		this.esq = null;
		this.dir = null;
	}
}

class Matriz {
	private final int linhas;
	private final int colunas;
	private final Celula inicio;

	public Matriz(int linhas, int colunas) {
		this.linhas = linhas;
		this.colunas = colunas;
		this.inicio = construir(linhas, colunas);
	}

	private Celula construir(int linhas, int colunas) {
		Celula[][] celulas = new Celula[linhas][colunas];

		for (int i = 0; i < linhas; i++) {
			for (int j = 0; j < colunas; j++) {
				celulas[i][j] = new Celula();
			}
		}

		for (int i = 0; i < linhas; i++) {
			for (int j = 0; j < colunas; j++) {
				if (i > 0) {
					celulas[i][j].sup = celulas[i - 1][j];
					celulas[i - 1][j].inf = celulas[i][j];
				}
				if (j > 0) {
					celulas[i][j].esq = celulas[i][j - 1];
					celulas[i][j - 1].dir = celulas[i][j];
				}
			}
		}

		return linhas > 0 && colunas > 0 ? celulas[0][0] : null;
	}

	private Celula acessar(int linha, int coluna) {
		Celula atual = inicio;
		for (int i = 0; i < linha; i++) {
			atual = atual.inf;
		}
		for (int j = 0; j < coluna; j++) {
			atual = atual.dir;
		}
		return atual;
	}

	public void set(int linha, int coluna, int valor) {
		acessar(linha, coluna).elemento = valor;
	}

	public int get(int linha, int coluna) {
		return acessar(linha, coluna).elemento;
	}

	public Matriz somar(Matriz m) {
		Matriz resultado = new Matriz(linhas, colunas);
		for (int i = 0; i < linhas; i++) {
			for (int j = 0; j < colunas; j++) {
				resultado.set(i, j, this.get(i, j) + m.get(i, j));
			}
		}
		return resultado;
	}

	public Matriz multiplicar(Matriz m) {
		Matriz resultado = new Matriz(linhas, m.colunas);
		for (int i = 0; i < linhas; i++) {
			for (int j = 0; j < m.colunas; j++) {
				int soma = 0;
				for (int k = 0; k < colunas; k++) {
					soma += this.get(i, k) * m.get(k, j);
				}
				resultado.set(i, j, soma);
			}
		}
		return resultado;
	}

	public void mostrarDiagonalPrincipal() {
		int limite = Math.min(linhas, colunas);
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < limite; i++) {
			if (i > 0) {
				sb.append(' ');
			}
			sb.append(get(i, i));
		}
		System.out.print(sb.toString() + "\r\n");
	}

	public void mostrarDiagonalSecundaria() {
		int limite = Math.min(linhas, colunas);
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < limite; i++) {
			if (i > 0) {
				sb.append(' ');
			}
			sb.append(get(i, colunas - 1 - i));
		}
		System.out.print(sb.toString() + "\r\n");
	}

	public void mostrar() {
		for (int i = 0; i < linhas; i++) {
			StringBuilder sb = new StringBuilder();
			for (int j = 0; j < colunas; j++) {
				if (j > 0) {
					sb.append(' ');
				}
				sb.append(get(i, j));
			}
			System.out.print(sb.toString() + "\r\n");
		}
	}
}

public class tp3q09 {
	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> tokens = new ArrayList<>();
		while (sc.hasNextInt()) {
			tokens.add(sc.nextInt());
		}
		sc.close();

		if (tokens.isEmpty()) {
			return;
		}

		int[] dados = new int[tokens.size()];
		for (int i = 0; i < tokens.size(); i++) {
			dados[i] = tokens.get(i);
		}

		ParseResultado resultado = parseFormatoGuia(dados);
		if (!resultado.sucesso) {
			resultado = parseFormatoSimplificado(dados);
		}
		if (!resultado.sucesso || resultado.proximoIndice != dados.length) {
			throw new IllegalStateException("Entrada invalida para Q09");
		}

		for (Caso caso : resultado.casos) {
			caso.a.mostrarDiagonalPrincipal();
			caso.b.mostrarDiagonalSecundaria();
			caso.a.somar(caso.b).mostrar();
			caso.a.multiplicar(caso.b).mostrar();
		}
	}

	private static ParseResultado parseFormatoGuia(int[] dados) {
		if (dados.length == 0) {
			return ParseResultado.falha();
		}

		int indice = 0;
		int casos = dados[indice++];
		ArrayList<Caso> lista = new ArrayList<>();

		for (int caso = 0; caso < casos; caso++) {
			if (indice + 2 > dados.length) {
				return ParseResultado.falha();
			}

			int l1 = dados[indice++];
			int c1 = dados[indice++];
			if (l1 < 0 || c1 < 0 || indice + (l1 * c1) > dados.length) {
				return ParseResultado.falha();
			}

			Matriz a = new Matriz(l1, c1);
			for (int i = 0; i < l1; i++) {
				for (int j = 0; j < c1; j++) {
					a.set(i, j, dados[indice++]);
				}
			}

			if (indice + 2 > dados.length) {
				return ParseResultado.falha();
			}

			int l2 = dados[indice++];
			int c2 = dados[indice++];
			if (l2 < 0 || c2 < 0 || indice + (l2 * c2) > dados.length) {
				return ParseResultado.falha();
			}

			Matriz b = new Matriz(l2, c2);
			for (int i = 0; i < l2; i++) {
				for (int j = 0; j < c2; j++) {
					b.set(i, j, dados[indice++]);
				}
			}

			lista.add(new Caso(a, b));
		}

		return indice == dados.length ? new ParseResultado(true, indice, lista) : ParseResultado.falha();
	}

	private static ParseResultado parseFormatoSimplificado(int[] dados) {
		if (dados.length == 0) {
			return ParseResultado.falha();
		}

		int indice = 0;
		int casos = dados[indice++];
		ArrayList<Caso> lista = new ArrayList<>();

		for (int caso = 0; caso < casos; caso++) {
			if (indice + 2 > dados.length) {
				return ParseResultado.falha();
			}

			int l1 = dados[indice++];
			int c1 = dados[indice++];
			if (l1 < 0 || c1 < 0 || indice + (l1 * c1) > dados.length) {
				return ParseResultado.falha();
			}

			Matriz a = new Matriz(l1, c1);
			for (int i = 0; i < l1; i++) {
				for (int j = 0; j < c1; j++) {
					a.set(i, j, dados[indice++]);
				}
			}

			if (indice + (l1 * c1) > dados.length) {
				return ParseResultado.falha();
			}

			Matriz b = new Matriz(l1, c1);
			for (int i = 0; i < l1; i++) {
				for (int j = 0; j < c1; j++) {
					b.set(i, j, dados[indice++]);
				}
			}

			lista.add(new Caso(a, b));
		}

		return indice == dados.length ? new ParseResultado(true, indice, lista) : ParseResultado.falha();
	}

	private static class Caso {
		final Matriz a;
		final Matriz b;

		Caso(Matriz a, Matriz b) {
			this.a = a;
			this.b = b;
		}
	}

	private static class ParseResultado {
		final boolean sucesso;
		final int proximoIndice;
		final ArrayList<Caso> casos;

		private ParseResultado(boolean sucesso, int proximoIndice, ArrayList<Caso> casos) {
			this.sucesso = sucesso;
			this.proximoIndice = proximoIndice;
			this.casos = casos;
		}

		static ParseResultado falha() {
			return new ParseResultado(false, -1, new ArrayList<Caso>());
		}
	}
}
