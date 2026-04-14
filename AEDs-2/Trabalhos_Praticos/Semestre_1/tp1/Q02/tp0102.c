#include <stdio.h>
#include <wchar.h> // leitura de caracteres especiais
#include <locale.h> // UTF-8
#include <string.h> // apenas para comparar string com "FIM"

int palindrome(wchar_t string[450], int tamanho, int pos) {
    if (pos >= tamanho){ // fim da comparacao
        return 1;
    } else if (string[pos] != string[tamanho]){
        return 0;
    }
    return palindrome(string, tamanho - 1, pos + 1); // recursividade
}

int main() {
    setlocale(LC_ALL, ""); // habilita suporte a UTF-8 no sistema
    wchar_t string[450];
    while (fgetws(string, 450, stdin) != NULL && wcscmp(string, L"FIM\n") != 0) {
        int tamanho = wcslen(string) - 1; 
        if (tamanho > 0 && string[tamanho] == L'\n') { // tratamento de erro
            string[tamanho] = L'\0';
            tamanho--;
        }
        if (palindrome(string, tamanho, 0)) {
            wprintf(L"SIM\n");
        } else {
            wprintf(L"NAO\n");
        }
    }
    return 0;
}
