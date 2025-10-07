#include <stdio.h>
#include "median.h"

int main() {
    // Example array
    int arr[] = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5};
    int length = sizeof(arr) / sizeof(arr[0]);  // Calculate the length of the array
    int median_value = 0;

    // Call the median function
    if (median(arr, length, &median_value)) {
        printf("The median value is: %d\n", median_value);
    } else {
        printf("Failed to calculate the median. Invalid length.\n");
    }

    return 0;
}
