#include <stdio.h>
#include "asm.h"

int main(void) {
    printf("USAC09\n");
    int array[] = {34, 7, 23, 32, 5, 62};
    int length = sizeof(array) / sizeof(array[0]);

    printf("Original Array: ");
    for (int i = 0; i < length; i++) {
        printf("%d ", array[i]);
    }
    printf("\n");

    int result = sort_array(array, length, 1);
    if (result == 1) {
        printf("Sorted Array Ascending: ");
        for (int i = 0; i < length; i++) {
            printf("%d ", array[i]);
        }
        printf("\n");
    } else {
        printf("Sorting failed.\n");
    }

    int array_desc[] = {34, 7, 23, 32, 5, 62};
    result = sort_array(array_desc, length, 0);
    if (result == 1) {
        printf("Sorted Array Descending: ");
        for (int i = 0; i < length; i++) {
            printf("%d ", array_desc[i]);
        }
        printf("\n");
    } else {
        printf("Sorting failed.\n");
    }

    return 0;
}
