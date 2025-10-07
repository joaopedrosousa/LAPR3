#include <stdio.h>
#include "asm.h"

extern int enqueue_value(int* buffer, int length, int* tail, int* head, int value);

int main() {
    int buffer[5];
    int length = 5;
    int head = 0;
    int tail = 0;

    int values_to_insert[] = {10, 20, 30, 40, 50, 60};
    int num_values = sizeof(values_to_insert) / sizeof(values_to_insert[0]);

    for (int i = 0; i < num_values; i++) {
        int result = enqueue_value(buffer, length, &tail, &head, values_to_insert[i]);
        printf("Inserted %d, if the buffer is full after insertion(1), otherwise(0): %d\n", values_to_insert[i], result);

        printf("Buffer contents: ");
        for (int j = 0; j < length; j++) {
            printf("%d ", buffer[j]);
        }
        printf("\n");
    }

    return 0;
}

