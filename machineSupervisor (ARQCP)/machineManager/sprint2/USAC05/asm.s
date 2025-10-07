.section .text
    .global enqueue_value

enqueue_value:
    # Function signature:
    # int enqueue_value(int* buffer, int length, int* head, int* tail, int value)

    # Arguments:
    # buffer (int*):  %rdi
    # length (int):   %esi
    # head (int*):    %rdx
    # tail (int*):    %rcx
    # value (int):    %r8d

    # --- Prologue ---
    pushq %rbp                  guarda o estado dos registos e prepara o stack frame para a execucao da funcao
    movq %rsp, %rbp
    pushq %rbx
    pushq %r9

    movl (%rcx), %eax           valor apontado de tail = eax
    movl (%rdx), %ebx           valor apontado de head = ebx

    movl %r8d, (%rdi, %rax, 4)          coloca o 'value' no buffer

    movl %eax, %r9d             tail = r9d
    addl $1, %r9d
    cmpl %esi, %r9d             lenght > tail
    jl no_wrap_tail
    xorl %r9d, %r9d         limpa o registo da tail

no_wrap_tail:
    movl %r9d, (%rcx)           atualiza tail para tail = valor appontado por rcx
    cmpl %r9d, %ebx             tail = head
    jne not_full

buffer_full:
    addl $1, %ebx               incrementa a head para dar overwrite no valor mais antigo
    cmpl %esi, %ebx             head > lenght
    jl no_wrap_head
    xorl %ebx, %ebx         limpa o registo da head

no_wrap_head:
    movl %ebx, (%rdx)           head = valor apontado por rdx
    movl $1, %eax               1 = buffer cheio
    jmp end

not_full:
    movl $0, %eax           0 = buffer vazio

end:
    popq %r9                    restaura os registos e o stack e o base pointer
    popq %rbx

    # --- Epilogue ---
    mov %rbp, %rsp
    popq %rbp

    ret
