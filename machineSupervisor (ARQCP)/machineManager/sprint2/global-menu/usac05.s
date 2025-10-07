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
    pushq %rbp
    movq %rsp, %rbp
    pushq %rbx
    pushq %r9

    movl (%rcx), %eax          # %eax = *tail (posição de escrita)
    movl (%rdx), %ebx          # %ebx = *head (posição de leitura)

    movl %r8d, (%rdi, %rax, 4) # buffer[*tail] = value

    movl %eax, %r9d            # %r9d = *tail
    addl $1, %r9d              # r9d = *tail + 1
    cmpl %esi, %r9d            # Se tail >= length
    jl no_wrap_tail
    xorl %r9d, %r9d            # tail = 0 (wrap around)

no_wrap_tail:
    movl %r9d, (%rcx)          # *tail = r9 (atualizar tail)
    cmpl %r9d, %ebx            # tail == head?
    jne not_full

buffer_full:
    addl $1, %ebx              # head = head + 1 (sobrescreve elemento mais antigo)
    cmpl %esi, %ebx            # head >= length
    jl no_wrap_head
    xorl %ebx, %ebx            # head = 0 (wrap around)

no_wrap_head:
    movl %ebx, (%rdx)          # *head = ebx
    movl $1, %eax              # Retornar 1 (indicando sobrescrita)
    jmp end

not_full:
    movl $0, %eax              # Retornar 0 (inserção sem sobrescrita)

end:
    popq %r9
    popq %rbx

    # --- Epilogue ---
    mov %rbp, %rsp
    popq %rbp

    ret
