.section .text
.globl get_number_binary

get_number_binary:
    # Prólogo
    push %rbp
    mov %rsp, %rbp

    # Verificação de intervalo: 0 <= n <= 31
    cmp $0, %rdi            # Compara n com 0
    jl out_of_range         # Se n < 0, retorna erro
    cmp $31, %rdi           # Compara n com 31
    jg out_of_range         # Se n > 31, retorna erro

    # Inicializa o índice para preencher o array (bits[0])
    xor %rcx, %rcx          # Zera %rcx (índice para o array, começando em 0)

convert_loop:
    mov %rdi, %rax          # Copia o valor de n para %rax
    and $1, %rax            # Extrai o bit menos significativo
    mov %al, (%rsi, %rcx)   # Armazena o bit no array, posição %rcx
    shr $1, %rdi            # Desloca n para a direita (próximo bit)
    inc %rcx                # Incrementa o índice do array
    cmp $5, %rcx            # Verifica se processamos 5 bits
    jne convert_loop        # Se não, continua o loop

    # Retorna sucesso (1)
    mov $1, %rax            # Define o retorno como sucesso (1)

    # Epílogo
    mov %rbp, %rsp
    pop %rbp
    ret

out_of_range:
    # Retorna erro (0)
    mov $0, %rax
    mov %rbp, %rsp
    pop %rbp
    ret
