int dequeue_value(int* buffer, int length, int* tail, int* head, int* value);.section .text
    .global dequeue_value

dequeue_value:
    # Prologue, preservar os registos de %r13, %r12, %rbx e configurar um valor novo de rbp
    pushq %rbp           
    movq %rsp, %rbp      
    pushq %rbx           
    pushq %r12           
    pushq %r13           

    movl $0, %eax        # o valor de retorno começa em zero

    cmpl $1, %esi        # Compara o comprimento com 1
    jl queue_empty       # Se o comprimento for menor que 1 = fila vazia 

    movl (%rdx), %r9d    # coloca o valor no ponteiro de tail para %r9d
    cmpl %r9d, (%rcx)    # Compara o valor no ponteiro de head com o valor no ponteiro de cauda
    je queue_empty       # Se forem iguais = fila está vazia

    movl (%rdi, %r9, 4), %r9d # coloca o valor no ponteiro de tail para %r9d
    movl %r9d, (%r8)     # coloca o valor no ponteiro de tail (o valor mais antigo) no ponteiro de saída

    incl (%rdx)          # Incrementa o ponteiro de cauda

    movl $1, %eax        # Define 1 para indicar sucesso

queue_empty:
    # Epilogue, para restaurar os registos de %r13, %r12, %rbx e o antigo valor de rbp
    popq %r13            
    popq %r12            
    popq %rbx            
    popq %rbp            
    ret
int main(void) {
          int buffer[5] = {39, 59, 79, 89, 99};
          int length = 5;
          int* head = &buffer[4];
          int* tail = &buffer[0];
          int value;
         for(int i=0;i<length;i++){
                 printf(" %d ",buffer[i]);
         }
         printf("\n");
         int result = dequeue_value(buffer, length, tail, head, &value);
         for(int i=0;i<length;i++){
                 printf(" %d ",buffer[i]);
         }
         printf("\n");
         printf("head: %d \n",head);
         printf("tail: %d \n",tail);

         if (result==1) {
                 printf("Dequeued value: %d\n", value);
         } else {
                 printf("Queue is empty.\n");
         }
         return 0;
}#MAKEFILE

main: main.o asm.o
	gcc main.o asm.o -znoexecstack -o main
	
main.o : main.c asm.h
		gcc -g -Wall -Wextra -fanalyzer -c main.c -o main.o
		
asm.o : asm.s
		gcc -g -Wall -Wextra -fanalyzer -c asm.s -o asm.o
		
run : main
	./main

clean:
	rm *.o main

