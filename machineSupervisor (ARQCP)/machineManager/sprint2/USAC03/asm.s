.section .text
.global get_number

get_number:
    # ---Prologue-----
    pushq %rbp
    movq %rsp, %rbp

    pushq %rbx
    pushq %r12

    xor %eax, %eax
    xor %ecx, %ecx

    testq %rdi, %rdi
    jz error
    testq %rsi, %rsi
    jz error

    cmpb $0, (%rdi)
    je error

skip_spaces:
    movzbl (%rdi), %ebx
    testb %bl, %bl
    jz error

    cmpb $' ', %bl
    jne check_digit

    incq %rdi
    jmp skip_spaces

check_digit:
    cmpb $'0', %bl
    jl error
    cmpb $'9', %bl
    jg error

process_number:
    movzbl (%rdi), %ebx
    testb %bl, %bl
    jz done

    cmpb $' ', %bl
    je check_trailing

    cmpb $'0', %bl
    jl error
    cmpb $'9', %bl
    jg error

    subb $'0', %bl

    movl %ecx, %r12d
    imull $10, %ecx
    jo error

    movzbl %bl, %ebx
    addl %ebx, %ecx
    jc error

    incq %rdi
    jmp process_number

check_trailing:

trailing_loop:
    incq %rdi
    movzbl (%rdi), %ebx
    testb %bl, %bl
    jz done

    cmpb $' ', %bl
    jne error
    jmp trailing_loop

done:
    movl %ecx, (%rsi)
    movl $1, %eax
    jmp cleanup

error:
    movl $-1, (%rsi)
    xor %eax, %eax

cleanup:
    popq %r12
    popq %rbx
    # ---Epilogue ---
    movq %rbp, %rsp
    popq %rbp
    ret
