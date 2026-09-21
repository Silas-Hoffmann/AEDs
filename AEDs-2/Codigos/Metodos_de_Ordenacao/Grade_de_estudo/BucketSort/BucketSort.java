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
		for (int i = 0; i < array.length; i++) {
			menor = Math.min(menor, array[i]);
			maior = Math.max(maior, array[i]);
		}

		int intervalo = maior - menor + 1;
		int quantidade = array.length;
		List<List<Integer>> baldes = new ArrayList<>();
		for (int i = 0; i < quantidade; i++) {
			baldes.add(new ArrayList<>());
		}

		for (int i = 0; i < array.length; i++) {
			int indice = (array[i] - menor) * quantidade / intervalo;
			baldes.get(indice).add(array[i]);
		}

		int posicao = 0;
		for (int indiceBalde = 0; indiceBalde < baldes.size(); indiceBalde++) {
			List<Integer> balde = baldes.get(indiceBalde);
			for (int i = 1; i < balde.size(); i++) {
				int atual = balde.get(i);
				int j = i - 1;
				while (j >= 0 && balde.get(j) > atual) {
					balde.set(j + 1, balde.get(j));
					j--;
				}
				balde.set(j + 1, atual);
			}
			for (int i = 0; i < balde.size(); i++) {
				array[posicao++] = balde.get(i);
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
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
	}
}
