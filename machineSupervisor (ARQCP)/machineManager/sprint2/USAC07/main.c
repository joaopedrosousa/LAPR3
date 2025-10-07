#include <stdio.h>
#include "asm.h"

int get_n_element(int* buffer, int length, int* tail, int* head);

int main() {
	int buffer[5] = {1, 0, 3, 4, 5};
    int length = 5;
    int tail = 1;
    int head = 10;

    int elements = get_n_element(buffer, length, &tail, &head);
    printf("Number of elements: %d\n", elements);

    return 0;
}
