#include <stdio.h>
#include <string.h>
#include "asm.h"

int main(void) {

    printf("USAC04\n");
    char op[] = "op";
    int n = 13;
    char cmd[50] = {0};

    int res = format_command(op,n, cmd);

    if (res == 1) {
        printf("Formatted Command: %s\n", cmd);
    } else {
        printf("Failed to format command.\n");
    }

    return 0;
}
