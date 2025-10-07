.section .text
.global get_n_element

get_n_element:
     # --- Prologue ---
    pushq %rbp                      inicia o stack frame para a execucao da funcao
    movq %rsp, %rbp

    cmpl $0, %esi
    je is_empty

    movl (%rdx), %r8d       # %r8d = *tail
    movl (%rcx), %r9d       # %r9d = *head

    cmpl %r8d, %r9d        # tail = head
    je is_empty             # Buffer vazio: retorna 0

    cmpl %r9d, %r8d         # tail > head
    jg wrap_around          # Se tail > head, calcular wrap-around

    subl %r8d, %r9d             obter o nr de elementos, head - tail
    movl %r9d, %eax
    jmp end

wrap_around:
    # Caso com wrap-around: (length - tail) + head
    movl %esi, %eax
    subl %r8d, %eax
    addl %r9d, %eax

end:
    # --- Epilogue ---          restaura o stack e o base pointer
    mov %rbp, %rsp
    popq %rbp
    ret

is_empty:
    movl $0, %eax
    ret
