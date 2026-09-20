## Complexidade dos métodos de ordenação

| Método | Melhor caso | Caso médio | Pior caso |
|:---|:---:|:---:|:---:|
| **Bubble Sort** | O(N) | O(N²) | O(N²) |
| **Bucket Sort** | O(N + K) | O(N + K) | O(N²) |
| **Counting Sort** | O(N + K) | O(N + K) | O(N + K) |
| **Heap Sort** | O(N log N) | O(N log N) | O(N log N) |
| **Insertion Sort** | O(N) | O(N²) | O(N²) |
| **Merge Sort** | O(N log N) | O(N log N) | O(N log N) |
| **Quick Sort** | O(N log N) | O(N log N) | O(N²) |
| **Radix Sort** | O(d(N + K)) | O(d(N + K)) | O(d(N + K)) |
| **Selection Sort** | O(N²) | O(N²) | O(N²) |
| **Shell Sort** | O(N log N) | variável | variável |

### Legenda

- `N`: quantidade de elementos a serem ordenados.
- `K`: intervalo de valores possíveis.
- `d`: quantidade de dígitos ou posições analisadas.

> As complexidades podem variar conforme a implementação e as características dos dados de entrada.
