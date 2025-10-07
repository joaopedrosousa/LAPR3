.section .text
.globl get_number_binary

get_number_binary:
    # ---Prologue---
    push %rbp
    mov %rsp, %rbp

    cmp $0, %rdi
    jl out_of_range
    cmp $31, %rdi
    jg out_of_range

    xor %rcx, %rcx

convert_loop:
    mov %rdi, %rax
    and $1, %rax
    mov %al, (%rsi, %rcx)
    shr $1, %rdi
    inc %rcx
    cmp $5, %rcx
    jne convert_loop

    mov $1, %rax

    # ---Epilogue---
    mov %rbp, %rsp
    pop %rbp
    ret

out_of_range:
    mov $0, %rax
     # ---Epilogue---
    mov %rbp, %rsp
    pop %rbp
    ret
