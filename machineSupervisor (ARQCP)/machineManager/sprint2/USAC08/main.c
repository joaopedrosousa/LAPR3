#include <stdio.h>
#include "asm.h"

int main(void) {
    printf("USAC08\n");
    int buffer[5] = {10, 20, 30, 40, 50};
    int length = 5;
    int tail = 0;  // Start at the beginning of the buffer
    int head = 4;  // End of the buffer
    int n = 4;
    int array[4];

    int result = move_n_to_array(buffer, length, &tail, &head, n, array);

    if (result == 1) {
        printf("Moved elements: ");
        for (int i = 0; i < n; i++) {
            printf("%d ", array[i]);
        }
        printf("\nNew tail position: %d\n", tail);
    } else {
        printf("%d",result);
        printf("Not enough elements to move.\n");
    }

    return 0;
}
