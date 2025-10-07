#include <stdio.h>
#include "asm.h"

int get_number(char* str, int * n);


int main() {
    int value;

    char str[] = " 8--9 "; // Exemplo de entrada com espaços
    int res = get_number(str, &value);
    printf("%d: %d\n", res, value); // Exibe 1: 89

    char str2[] = "  89  " ; // Exemplo de entrada com caracteres inválidos
    res = get_number(str2, &value);
    printf("%d: %d\n", res, value); // Exibe 0: 0

    return 0;
}
