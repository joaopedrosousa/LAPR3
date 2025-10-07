.section .data

.section .text
    .global format_command

format_command:
    #---Prologue---
    pushq %rbp
    movq %rsp, %rbp
    subq $8, %rsp

    movq %rdi, %r8

clear_command:
    movq %rdx, %r9
clear_loop:
    movb (%r9), %al
    cmpb $0, %al
    je remove_leading_spaces

    movb $0, (%r9)
    inc %r9
    jmp clear_loop

remove_leading_spaces:
    movb (%r8), %al
    cmp $' ', %al
    jne start_capitalization
    inc %r8
    jmp remove_leading_spaces

start_capitalization:
    movq %r8, %rcx
    pushq %rcx

capitalize_loop:
    movb (%r8), %al
    test %al, %al
    je remove_trailing_spaces
    cmp $'a', %al
    jb next_char
    cmp $'z', %al
    jg next_char
    subb $32, %al
    movb %al, (%r8)

next_char:
    inc %r8
    jmp capitalize_loop

remove_trailing_spaces:
    mov %r8, %rcx
    dec %rcx
check_trailing_spaces:
    movb (%rcx), %al
    cmp $' ', %al
    jne validate_op
    movb $0, (%rcx)
    dec %rcx
    jmp check_trailing_spaces

# Validate 'op' command
validate_op:
    popq %rcx
    pushq %rcx

check_valid_op:
    cmpb $'O', (%rcx)
    jne invalid_op

    inc %rcx
    cmpb $'P', (%rcx)
    je verify_end_of_string

    cmpb $'N', (%rcx)
    je verify_end_of_string

    cmpb $'F', (%rcx)
    jne invalid_op

    inc %rcx
    cmpb $'F', (%rcx)
    jne invalid_op

    jmp verify_end_of_string

invalid_op:
    movl $0, %eax
    jmp finalize_function

verify_end_of_string:
    inc %rcx
    cmpb $0, (%rcx)
    jne invalid_op

validate_number:
    movl %esi, %edi
    leaq -8(%rbp), %rsi
    pushq %rdx
    call get_number_binary

    popq %rdx
    popq %rcx
    cmpl $0, %eax
    je finalize_function

build_command:
    cmpb $0, (%rcx)
    je append_command_body

    movb (%rcx), %r9b
    movb %r9b, (%rdx)
    inc %rcx
    inc %rdx
    jmp build_command

append_command_body:
    movb $',', (%rdx)
    inc %rdx

    movl %esi, %edi
    leaq -8(%rbp), %rsi
    pushq %rdx
    call get_number_binary

    popq %rdx
    movq $5, %rcx
    movq $4, %rsi

format_binary_with_commas:
    cmpq $0, %rcx
    je finalize_format

    movb -8(%rbp, %rsi, 1), %al
    cmpb $0, %al
    je write_zero
    movb $'1', (%rdx)
    jmp continue_next_bit

write_zero:
    movb $'0', (%rdx)

continue_next_bit:
    inc %rdx
    dec %rsi
    dec %rcx

    cmpq $0, %rcx
    je finalize_format

    movb $',', (%rdx)
    inc %rdx

    jmp format_binary_with_commas

finalize_format:
    movb $0, (%rdx)
    movl $1, %eax

finalize_function:
    #---Epilogue---
    movq %rbp, %rsp
    popq %rbp

    ret
