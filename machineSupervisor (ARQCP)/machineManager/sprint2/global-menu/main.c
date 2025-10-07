#include <stdio.h>
#include <string.h>
#include "asm.h"
#include "median.h"

#define BUFFER_SIZE 5

void menu_USAC01();
void menu_USAC02();
void menu_USAC03();
void menu_USAC04();
void menu_USAC05();
void menu_USAC06();
void menu_USAC07();
void menu_USAC08();
void menu_USAC09();
void menu_USAC10();

int main() {
    int option;
    do {
        printf("\n======= MENU =======\n");
        printf("1. USAC01 - Extract Data\n");
        printf("2. USAC02 - Binary Conversion\n");
        printf("3. USAC03 - Get Number from String\n");
        printf("4. USAC04 - Format Command\n");
        printf("5. USAC05 - Enqueue Value to Circular Buffer\n");
        printf("6. USAC06 - Dequeue from Circular Buffer\n");
        printf("7. USAC07 - Get Number of Elements in Circular Buffer\n");
        printf("8. USAC08 - Move N Elements to Array\n");
        printf("9. USAC09 - Sort Array\n");
        printf("10. USAC10 - Calculate Median\n");
        printf("0. Exit\n");
        printf("====================\n");
        printf("Choose an option: ");
        scanf("%d", &option);
        getchar(); // Limpar o buffer de entrada

        switch (option) {
            case 1:
                menu_USAC01();
                break;
            case 2:
                menu_USAC02();
                break;
            case 3:
                menu_USAC03();
                break;
            case 4:
                menu_USAC04();
                break;
            case 5:
                menu_USAC05();
                break;
            case 6:
                menu_USAC06();
                break;
            case 7:
                menu_USAC07();
                break;
            case 8:
                menu_USAC08();
                break;
            case 9:
                menu_USAC09();
                break;
            case 10:
                menu_USAC10();
                break;
            case 0:
                printf("Exiting program.\n");
                break;
            default:
                printf("Invalid option. Please try again.\n");
                break;
        }
    } while (option != 0);

    return 0;
}

void menu_USAC01() {
    char str[] = "TEMP&unit:celsius&value:20#HUM&unit:percentage&value:80";
    char token1[] = "TEMP";
    char unit[20];
    int value;
    int res = extract_data(str, token1, unit, &value);
    printf("%d : %s, %d\n", res, unit, value);
}

void menu_USAC02() {
    int value = 26;  // 0b11010
    char bits[5];
    int res = get_number_binary(value, bits);
    printf("%d: %d, %d, %d, %d, %d\n", res, bits[4], bits[3], bits[2], bits[1], bits[0]);
}

void menu_USAC03() {
    int value;
    char str[] = " 89 ";
    int res = get_number(str, &value);
    printf("%d: %d\n", res, value);
}

void menu_USAC04() {
    char op[] = "op";
    int n = 13;
    char cmd[50] = {0};

    printf("USAC04\n");
    int res = format_command(op, n, cmd);

    if (res == 1) {
        printf("Formatted Command: %s\n", cmd);
    } else {
        printf("Failed to format command.\n");
    }
}

void menu_USAC05() {
    int buffer[BUFFER_SIZE] = {0};
    int length = BUFFER_SIZE;
    int tail = 0;
    int head = 0;

    printf("USAC05\n");
    int values[] = {10, 50, 30, 40, 60, 70};
    for (int i = 0; i < 6; i++) {
        int r = enqueue_value(buffer, length, &head, &tail, values[i]);
        printf("Buffer after enqueue %d: {%d, %d, %d, %d, %d}\n", values[i], buffer[0], buffer[1], buffer[2], buffer[3], buffer[4]);
        printf("Head: %d, Tail: %d, Result: %d\n", head, tail, r);
    }
}

void menu_USAC06() {
    int buffer[5] = {39, 59, 79, 89, 99};
    int length = 5;
    int *head = &buffer[4];
    int *tail = &buffer[0];
    int value;

    printf("Before dequeue: ");
    for (int i = 0; i < length; i++) {
        printf("%d ", buffer[i]);
    }
    printf("\n");

    int result = dequeue_value(buffer, length, tail, head, &value);

    printf("After dequeue: ");
    for (int i = 0; i < length; i++) {
        printf("%d ", buffer[i]);
    }
    printf("\n");

    if (result == 1) {
        printf("Dequeued value: %d\n", value);
    } else {
        printf("Queue is empty.\n");
    }
}

void menu_USAC07() {
    int buffer[BUFFER_SIZE] = {1, 0, 2, 3, 4};
    int length = BUFFER_SIZE;
    int tail = 0;
    int head = 5;

    printf("USAC07\n");
    int elements = get_n_element(buffer, length, &tail, &head);
    printf("Number of elements: %d\n", elements);
}

void menu_USAC08() {
    int buffer[5] = {10, 20, 30, 40, 50};
    int length = 5;
    int tail = 0;
    int head = 4;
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
        printf("Not enough elements to move.\n");
    }
}

void menu_USAC09() {
    int array[] = {34, 7, 23, 32, 5, 62};
    int length = sizeof(array) / sizeof(array[0]);

    printf("Original Array: ");
    for (int i = 0; i < length; i++) {
        printf("%d ", array[i]);
    }
    printf("\n");

    if (sort_array(array, length, 1)) {
        printf("Sorted Array Ascending: ");
        for (int i = 0; i < length; i++) {
            printf("%d ", array[i]);
        }
        printf("\n");
    }

    if (sort_array(array, length, 0)) {
        printf("Sorted Array Descending: ");
        for (int i = 0; i < length; i++) {
            printf("%d ", array[i]);
        }
        printf("\n");
    }
}

void menu_USAC10() {
    int arr[] = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5};
    int length = sizeof(arr) / sizeof(arr[0]);
    int median_value = 0;

    if (median(arr, length, &median_value)) {
        printf("The median value is: %d\n", median_value);
    } else {
        printf("Failed to calculate the median.\n");
    }
}

