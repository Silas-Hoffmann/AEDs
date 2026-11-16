#include <stdio.h>

typedef struct Cell {
    char title[100];
    int year;
    int amount;
} Cell;

void swap(Cell* a, Cell* b) {
    Cell temp = *a;
    *a = *b;
    *b = temp;
}

int is_better(Cell a, Cell b) {
    if (a.amount != b.amount) {
        return a.amount > b.amount; 
    }
    if (a.year != b.year) {
        return a.year < b.year; 
    }
    
    int k = 0;
    while (a.title[k] != '\0' && b.title[k] != '\0') {
        if (a.title[k] != b.title[k]) {
            return a.title[k] < b.title[k]; 
        }
        k++;
    }
    if (a.title[k] == '\0' && b.title[k] != '\0') {
        return 1;
    }
    return 0;
}

void construct(Cell* movies, int i) {
    int f = i;
    while (f > 0 && is_better(movies[f], movies[(f - 1) / 2])) {
        swap(&movies[f], &movies[(f - 1) / 2]);
        f = (f - 1) / 2;
    }
}

void reconstruct(Cell* movies, int tam) {
    int i = 0;
    int f = 1;
    while (f < tam) {
        if (f < tam - 1 && is_better(movies[f + 1], movies[f])) {
            f++;
        }
        if (!is_better(movies[f], movies[i])) {
            break;
        }
        swap(&movies[i], &movies[f]);
        i = f;
        f = 2 * i + 1;
    }
}

void partial_heapsort(Cell* movies, int N, int K) {
    for (int i = 1; i < N; i++) {
        construct(movies, i);
    }

    for (int tam = N; tam > N - K; tam--) {
        swap(&movies[0], &movies[tam - 1]);
        reconstruct(movies, tam - 1);
    }
}

void show(Cell* movies, int N, int K) {
    for (int i = N - 1; i >= N - K; i--) {
        printf("%d %d %s\n", movies[i].amount, movies[i].year, movies[i].title);
    }
}

int main() {
    int N;
    int K;
    
    while (scanf("%d %d", &N, &K) != EOF) {
        getchar(); 

        Cell movies[N];

        for (int i = 0; i < N; i++) {
            scanf("%d %d", &movies[i].amount, &movies[i].year); 
            getchar(); 

            int j = 0;
            char c = getchar();
            while (c != '\n' && c != '\r' && c != EOF) { 
                movies[i].title[j] = c;
                j++;
                c = getchar();
            }
            movies[i].title[j] = '\0';
        }
        partial_heapsort(movies, N, K);
        show(movies, N, K);
    }
    
    return 0;
}