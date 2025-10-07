.section .text
.global extract_data

# Registers:
# %rdi - STRING pointer (input string)
# %rsi - TOKEN pointer (TEMP or HUM)
# %rdx - UNIT pointer (output buffer)
# %rcx - VALUE pointer (output integer)

extract_data:
    # Prologue                  guarda o estado dos registos e prepara o stack frame para
    pushq %rbp                   a execucao da funcao
    movq %rsp, %rbp

    pushq %rbx
    pushq %r12
    pushq %r13
    pushq %r14
    pushq %r15

    movb (%rsi), %al            verifica se o primeiro byte do token dado e 'T' ou 'H'
    cmpb $'T', %al
    je check_temp
    cmpb $'H', %al
    je check_hum
    jmp error

check_temp:
    # Verify if token is exactly "TEMP"
    movq $0, %r11
    movq %rsi, %r8
    leaq temp_str(%rip), %r9                coloca em r9 o endereco da string 'TEMP'

verify_temp:
    movb (%r8, %r11), %al
    movb (%r9, %r11), %bl
    testb %al, %al                  verifica se e o fim do token
    jz temp_end_check               se o byte = 0, termina a verificacao
    cmpb %al, %bl
    jne error
    incq %r11
    jmp verify_temp

temp_end_check:
    cmpb $0, (%r9, %r11)
    jne error
    jmp find_token

check_hum:
    # Verify if token is exactly "HUM"
    movq $0, %r11
    movq %rsi, %r8
    leaq hum_str(%rip), %r9                 coloca em r9 o endereco da string 'HUM'

verify_hum:
    movb (%r8, %r11), %al
    movb (%r9, %r11), %bl
    testb %al, %al
    jz hum_end_check
    cmpb %al, %bl
    jne error
    incq %r11
    jmp verify_hum

hum_end_check:
    cmpb $0, (%r9, %r11)
    jne error

find_token:
    xor %r10, %r10                  limpa os registos dos contadores de indices e de aramazenamento de valores
    xor %r12d, %r12d
    xor %r11, %r11

search_token:
    movb (%rdi, %r10), %al      Carrega um byte da string de entrada
    testb %al, %al              Verifica se chegou ao final da string
    je error

    # Start token comparison
    xor %r11, %r11
    movq %rsi, %r8                  o pointer do token dado fica em r8

compare_token:                          Procura o token especificado (TEMP ou HUM) na string de entrada %rdi.
    movb (%r8, %r11), %bl               Carrega um byte do token
    testb %bl, %bl
    je token_found

    movb (%rdi, %r10), %al              Carrega o proximo byte da string de entrada
    cmpb %bl, %al
    jne token_mismatch

    incq %r10
    incq %r11
    jmp compare_token

token_mismatch:
    subq %r11, %r10                 volta a repor o indice anterior a comparacao
    incq %r10
    jmp search_token

token_found:
    # Found token, now look for &unit:
    movb (%rdi, %r10), %al              carrega o byte da string de entrada no indice de r10  em al
    cmpb $'&', %al
    jne error

    addq $6, %r10                      # Skip "&unit:"

    # Extract unit
    xor %r11, %r11
copy_unit:
    movb (%rdi, %r10), %al
    cmpb $'&', %al
    je unit_done

    movb %al, (%rdx, %r11)          coloca o byte da string de entrada no registo que e para guardar 'unit'
    incq %r10
    incq %r11
    jmp copy_unit

unit_done:
    movb $0, (%rdx, %r11)
    addq $7, %r10                      # Skip "&value:"

    # Extract value
    xor %r12d, %r12d
extract_value:
    movb (%rdi, %r10), %al
    cmpb $'#', %al
    je value_done
    testb %al, %al
    je value_done

    # Convert ASCII to number
    subb $'0', %al
    cmpb $9, %al
    ja error

    imull $10, %r12d
    movzbl %al, %eax
    addl %eax, %r12d            aramazena o valor de 'value'

    incq %r10
    jmp extract_value

value_done:
    movl %r12d, (%rcx)          coloca em rcx o valor do 'value'
    movq $1, %rax               1 = sucesso
    jmp cleanup

error:
    xor %rax, %rax              0 = insucesso
    movb $0, (%rdx)
    movl $0, (%rcx)

cleanup:
    popq %r15                   restaura os registos e restaura o stack e o base pointer
    popq %r14
    popq %r13
    popq %r12
    popq %rbx

    # Epilogue
    movq %rbp, %rsp
    popq %rbp
    ret

.section .rodata                strings criadas como .rodata porque sao apenas de leitura
temp_str:                       se fosse .data podiam tomar valores durante a execucao da funcao
    .string "TEMP"
hum_str:
    .string "HUM"
