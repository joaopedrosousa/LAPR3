.section .text
.global get_n_element

get_n_element:
    # Verificar se o comprimento do buffer é válido
    cmpl $0, %esi
    je is_empty             # Se length == 0, o buffer está vazio

    # Carregar valores de tail e head
    movl (%rdx), %r8d       # %r8d = *tail
    movl (%rcx), %r9d       # %r9d = *head

    # Verificar se o buffer está vazio
    cmpl %r8d, %r9d         # tail == head?
    je is_empty             # Buffer vazio: retorna 0

    # Calcular o número de elementos
    cmpl %r9d, %r8d         # tail > head?
    jg wrap_around          # Se tail > head, calcular wrap-around

    # Caso sem wrap-around
    subl %r8d, %r9d         # head - tail
    movl %r9d, %eax         # %eax = número de elementos
    jmp end

wrap_around:
    # Caso com wrap-around
    movl %esi, %eax         # %eax = length
    subl %r8d, %eax         # length - tail
    addl %r9d, %eax         # (length - tail) + head

end:
    ret

is_empty:
    movl $0, %eax           # Buffer vazio: retorna 0
    ret
