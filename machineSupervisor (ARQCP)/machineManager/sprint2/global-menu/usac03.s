.section .text
.global get_number

get_number:
    # Prologue
    pushq %rbp
    movq %rsp, %rbp

    # Save registers
    pushq %rbx
    pushq %r12

    # Initialize
    xor %eax, %eax        # Return value = 0
    xor %ecx, %ecx        # Number accumulator = 0

    # Validate pointers
    testq %rdi, %rdi
    jz error
    testq %rsi, %rsi
    jz error

    # Check empty string
    cmpb $0, (%rdi)
    je error

    # Skip leading spaces
skip_spaces:
    movzbl (%rdi), %ebx
    testb %bl, %bl
    jz error

    cmpb $' ', %bl
    jne check_digit

    incq %rdi
    jmp skip_spaces

check_digit:
    # Must be digit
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

    # Verify it's a digit
    cmpb $'0', %bl
    jl error
    cmpb $'9', %bl
    jg error

    # Process digit
    subb $'0', %bl

    # Multiply current by 10
    movl %ecx, %r12d
    imull $10, %ecx
    jo error

    # Add new digit
    movzbl %bl, %ebx
    addl %ebx, %ecx
    jc error

    incq %rdi
    jmp process_number

check_trailing:
    # Must only have spaces until end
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
    movq %rbp, %rsp
    popq %rbp
    ret
