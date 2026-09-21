import java.util.Scanner;

public class RadixSort {
	public static void radixSort(int[] array) {
		if (array == null || array.length < 2) {
			return;
		}

		int[] auxiliar = new int[array.length];
		for (int deslocamento = 0; deslocamento < Integer.SIZE; deslocamento += 8) {
			int[] contagem = new int[256];
			for (int i = 0; i < array.length; i++) {
				int chave = (array[i] ^ Integer.MIN_VALUE) >>> deslocamento;
				contagem[chave & 0xFF]++;
			}
			for (int i = 1; i < contagem.length; i++) {
				contagem[i] += contagem[i - 1];
			}
			for (int i = array.length - 1; i >= 0; i--) {
				int chave = (array[i] ^ Integer.MIN_VALUE) >>> deslocamento;
				auxiliar[--contagem[chave & 0xFF]] = array[i];
			}
			System.arraycopy(auxiliar, 0, array, 0, array.length);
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

		radixSort(array);
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println();
	}
}
