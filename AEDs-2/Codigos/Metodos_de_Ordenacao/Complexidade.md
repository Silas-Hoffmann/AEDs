## Complexidade dos métodos de ordenação

| Método | Melhor caso | Caso médio | Pior caso |
|:---|:---:|:---:|:---:|
| **Bubble Sort** | `Θ(N)`, com `N - 1` comparações | `Θ(N²)` | `Θ(N²)`, com `N(N - 1)/2` comparações |
| **Bucket Sort** | `Θ(N + K)` | esperado `Θ(N + K)` com distribuição uniforme | `Θ(N² + K)` com todos os elementos no mesmo bucket |
| **Counting Sort** | `Θ(N + K)` | `Θ(N + K)` | `Θ(N + K)` |
| **Heap Sort** | `Θ(N log N)` | `Θ(N log N)` | `Θ(N log N)` |
| **Insertion Sort** | `Θ(N)`, com `N - 1` comparações | `Θ(N²)` | `Θ(N²)`, com `N(N - 1)/2` deslocamentos no limite |
| **Merge Sort** | `Θ(N log N)` | `Θ(N log N)` | `Θ(N log N)` |
| **Quick Sort** | `Θ(N log N)` | esperado `Θ(N log N)` | `Θ(N²)` |
| **Radix Sort** | `Θ(d(N + K))` | `Θ(d(N + K))` | `Θ(d(N + K))` |
| **Selection Sort** | `Θ(N²)`, com `N(N - 1)/2` comparações | `Θ(N²)` | `Θ(N²)`, com `N(N - 1)/2` comparações |
| **Shell Sort** | depende da sequência de gaps | depende da sequência de gaps | depende da sequência de gaps |

### Legenda

- `N`: quantidade de elementos a serem ordenados.
- `K`: intervalo de valores possíveis.
- `d`: quantidade de dígitos ou posições analisadas.

Nas expressões acima, `Θ` indica um limite assintótico apertado: o tempo cresce na mesma ordem da função apresentada. Por exemplo, em Radix Sort, `d(N + K)` significa `d` passagens, cada uma com custo `Θ(N + K)`. Em Bucket Sort, `K` representa a quantidade de buckets; o caso médio depende da hipótese de distribuição uniforme e o pior caso considera a ordenação interna de um bucket com `N` elementos.

As contagens de comparações e deslocamentos são referências para implementações convencionais. O número exato de operações pode mudar conforme a condição de parada, a escolha do pivô, a estrutura dos buckets e a sequência de gaps utilizada.

> As complexidades podem variar conforme a implementação e as características dos dados de entrada.
