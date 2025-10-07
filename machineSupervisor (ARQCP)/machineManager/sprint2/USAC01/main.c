#include <stdio.h>
#include <string.h>
#include "asm.h"

int extract_data(char *str, char *token, char *unit, int *value);

int main() {
    char str[] = "TEMP&unit:celsius&value:20#HUM&unit:percentage&value:80";
    char token[] = "TEMP";
    char unit[20];  // Para armazenar a unidade extraída
    int value;      // Para armazenar o valor extraído
    int res;        // Resultado da função

    res = extract_data(str, token, unit, &value);
    printf("%d :%s ,%d\n", res, unit, value); // Esperado: 1:celsius,20

    char token2[] = "AAA";
    res = extract_data(str, token2, unit, &value);
    printf("%d :%s ,%d\n", res, unit, value); // Esperado: 0:,0

    return 0;
}
