package CountingSort;

import java.util.Scanner;

public class CountingSort {
	public static void countingSort(int[] array) {
		if (array == null || array.length < 2) {
			return;
		}

		int menor = array[0];
		int maior = array[0];
		for (int valor : array) {
			menor = Math.min(menor, valor);
			maior = Math.max(maior, valor);
		}

		long intervalo = (long) maior - menor + 1;
		if (intervalo > Integer.MAX_VALUE - 8) {
			throw new IllegalArgumentException("Intervalo de valores muito grande");
		}

		int[] contagem = new int[(int) intervalo];
		for (int valor : array) {
			contagem[(int) ((long) valor - menor)]++;
		}

		int posicao = 0;
		for (int i = 0; i < contagem.length; i++) {
			while (contagem[i]-- > 0) {
				array[posicao++] = i + menor;
			}
		}
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int tamanho = scanner.nextInt();
		int[] array = new int[tamanho];
		for (int i = 0; i < tamanho; i++) {
			array[i] = scanner.nextInt();
		}
		scanner.close();

		countingSort(array);
		for (int valor : array) {
			System.out.print(valor + " ");
		}
		System.out.println();
	}
}
