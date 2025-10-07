#ifndef ASM_H
#define ASM_H

#include <stdint.h> 

int get_n_element(int* buffer, int length, int *tail, int *head);
int enqueue_value(int *buffer, int length, int *head, int *tail, int value);
int extract_data(char *input_string, char *token, char *unit, int *value);
int get_number_binary(int value, char *bits);
int get_number(char* str, int * n);
int dequeue_value(int* buffer, int length, int* tail, int* head, int* value);
int move_n_to_array(int* buffer, int lenght, int* tail, int* head, int n, int* array);
int median(int* vec, int length, int* me);
int sort_array(int* vec, int length, char order);

#endif 
