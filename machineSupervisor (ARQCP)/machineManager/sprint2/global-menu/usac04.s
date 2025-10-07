.section .data

.section .text
    .global format_command

format_command:
    # Prologue
    pushq %rbp                 # Save base pointer
    movq %rsp, %rbp            # Set up new base pointer
    subq $8, %rsp              # Allocate space on the stack for a local variable (bit array)

    # Inputs: %rdi = op, %esi = n, %rdx = cmd
    mov %rdi, %r8              # %r8 points to the string 'op'

clear_command:
    movq %rdx, %r9             # %r9 points to the beginning of 'cmd'
clear_loop:
    movb (%r9), %al            # Load a byte from 'cmd'
    cmpb $0, %al               # Check for null terminator ('\0')
    je remove_leading_spaces

    movb $0, (%r9)             # Replace with null
    inc %r9                    # Advance to the next byte
    jmp clear_loop             # Continue until the end of the string

# Trim and capitalize op
remove_leading_spaces:
    movb (%r8), %al
    cmp $' ', %al
    jne start_capitalization   # If not a space, start capitalization
    inc %r8
    jmp remove_leading_spaces

start_capitalization:
    mov %r8, %rcx              # %rcx points to the start of 'op' without leading spaces
    pushq %rcx                 # Save this position on the stack

capitalize_loop:
    movb (%r8), %al
    test %al, %al
    je remove_trailing_spaces  # If end of string, start removing trailing spaces
    cmp $'a', %al
    jb next_char               # If char < 'a', no need to capitalize
    cmp $'z', %al
    ja next_char               # If char > 'z', no need to capitalize
    subb $32, %al              # Convert to uppercase
    movb %al, (%r8)

next_char:
    inc %r8
    jmp capitalize_loop

remove_trailing_spaces:
    mov %r8, %rcx
    dec %rcx                   # %rcx points to the last character of 'op'
check_trailing_spaces:
    movb (%rcx), %al
    cmp $' ', %al
    jne validate_op
    movb $0, (%rcx)            # Replace trailing space with null terminator
    dec %rcx
    jmp check_trailing_spaces

# Validate 'op' command
validate_op:
    mov $0, %eax               # Initial return value (0)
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
    movl $0, %eax              # Invalid command, return 0
    jmp finalize_function

verify_end_of_string:
    inc %rcx
    cmpb $0, (%rcx)            # Check if string ends
    jne invalid_op

# Build output cmd as CMD,x,x,x,x,x
validate_number:
    movl %esi, %edi            # Pass 'n' to 'get_number_binary'
    leaq -8(%rbp), %rsi        # Location to store binary bits of 'n'
    pushq %rdx
    call get_number_binary

    popq %rdx
    popq %rcx
    # Check the return value of convert_to_binary
    cmpl $0, %eax              # If invalid, return 0
    je finalize_function       # If 0, jump to finalize_function

# If the number is valid, proceed to construct the command
build_command:
    cmpb $0, (%rcx)
    je append_command_body

    movb (%rcx), %r9b
    movb %r9b, (%rdx)          # Copy each byte from 'op' to 'cmd'
    inc %rcx
    inc %rdx
    jmp build_command

append_command_body:
    movb $',', (%rdx)
    inc %rdx

    # Call function to get the binary representation of 'n'
    movl %esi, %edi            # Pass 'n' to 'get_number_binary'
    leaq -8(%rbp), %rsi
    pushq %rdx
    call get_number_binary

    popq %rdx
    movq $5, %rcx
    movq $4, %rsi

format_binary_with_commas:
    cmpq $0, %rcx
    je finalize_format         # If all bits processed, finish

    movb -8(%rbp, %rsi, 1), %al
    cmpb $0, %al
    je write_zero              # If the bit is 0, write 0
    movb $'1', (%rdx)          # Otherwise, write 1
    jmp continue_next_bit

write_zero:
    movb $'0', (%rdx)          # Write 0

continue_next_bit:
    inc %rdx
    dec %rsi
    dec %rcx

    cmpq $0, %rcx
    je finalize_format

    movb $',', (%rdx)          # Add comma between bits
    inc %rdx

    jmp format_binary_with_commas

finalize_format:
    movb $0, (%rdx)            # Add null terminator
    movl $1, %eax              # Return 1 (success)

finalize_function:
    # Epilogue
    movq %rbp, %rsp
    popq %rbp

    ret                        # Return from the function
