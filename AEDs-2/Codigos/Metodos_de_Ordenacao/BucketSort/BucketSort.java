package BucketSort;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BucketSort {
	public static void bucketSort(int[] array) {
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
		int quantidade = array.length;
		List<List<Integer>> baldes = new ArrayList<>();
		for (int i = 0; i < quantidade; i++) {
			baldes.add(new ArrayList<>());
		}

		for (int valor : array) {
			int indice = (int) (((long) valor - menor) * quantidade / intervalo);
			baldes.get(indice).add(valor);
		}

		int posicao = 0;
		for (List<Integer> balde : baldes) {
			for (int i = 1; i < balde.size(); i++) {
				int atual = balde.get(i);
				int j = i - 1;
				while (j >= 0 && balde.get(j) > atual) {
					balde.set(j + 1, balde.get(j));
					j--;
				}
				balde.set(j + 1, atual);
			}
			for (int valor : balde) {
				array[posicao++] = valor;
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

		bucketSort(array);
		for (int valor : array) {
			System.out.print(valor + " ");
		}
		System.out.println();
	}
}
