.section .text
.global extract_data

# Registers:
# %rdi - STRING pointer (input string)
# %rsi - TOKEN pointer (TEMP or HUM)
# %rdx - UNIT pointer (output buffer)
# %rcx - VALUE pointer (output integer)

extract_data:
    # Prologue
    pushq %rbp
    movq %rsp, %rbp
    
    # Save registers
    pushq %rbx
    pushq %r12
    pushq %r13
    pushq %r14
    pushq %r15
    
    # Validate token first
    movb (%rsi), %al                   # Get first character of token
    cmpb $'T', %al                     # Check if it starts with 'T'
    je check_temp
    cmpb $'H', %al                     # Check if it starts with 'H'
    je check_hum
    jmp error                          # Neither TEMP nor HUM

check_temp:
    # Verify if token is exactly "TEMP"
    movq $0, %r11                      # Counter
    movq %rsi, %r8                     # Token pointer
    leaq temp_str(%rip), %r9          # Load "TEMP" reference

verify_temp:
    movb (%r8, %r11), %al             # Get character from token
    movb (%r9, %r11), %bl             # Get character from "TEMP"
    testb %al, %al                     # Check end of token
    jz temp_end_check
    cmpb %al, %bl                      # Compare characters
    jne error
    incq %r11
    jmp verify_temp

temp_end_check:
    cmpb $0, (%r9, %r11)              # Ensure we reached end of "TEMP"
    jne error
    jmp find_token

check_hum:
    # Verify if token is exactly "HUM"
    movq $0, %r11                      # Counter
    movq %rsi, %r8                     # Token pointer
    leaq hum_str(%rip), %r9           # Load "HUM" reference

verify_hum:
    movb (%r8, %r11), %al             # Get character from token
    movb (%r9, %r11), %bl             # Get character from "HUM"
    testb %al, %al                     # Check end of token
    jz hum_end_check
    cmpb %al, %bl                      # Compare characters
    jne error
    incq %r11
    jmp verify_hum

hum_end_check:
    cmpb $0, (%r9, %r11)              # Ensure we reached end of "HUM"
    jne error

    # Initialize main search
find_token:
    xor %r10, %r10                     # String index
    xor %r12d, %r12d                   # Value accumulator
    xor %r11, %r11                     # Token index

search_token:
    # Load character from string
    movb (%rdi, %r10), %al
    testb %al, %al                     # Check for end of string
    je error
    
    # Start token comparison
    xor %r11, %r11                     # Reset token index
    movq %rsi, %r8                     # Token pointer

compare_token:
    movb (%r8, %r11), %bl             # Get token character
    testb %bl, %bl                     # Check for end of token
    je token_found
    
    movb (%rdi, %r10), %al            # Get string character
    cmpb %bl, %al                      # Compare characters
    jne token_mismatch
    
    incq %r10
    incq %r11
    jmp compare_token

token_mismatch:
    subq %r11, %r10                    # Reset position
    incq %r10
    jmp search_token

token_found:
    # Found token, now look for &unit:
    movb (%rdi, %r10), %al
    cmpb $'&', %al
    jne error
    
    # Skip "&unit:"
    addq $6, %r10                      # Skip "&unit:"

    # Extract unit
    xor %r11, %r11                     # Reset counter for unit
copy_unit:
    movb (%rdi, %r10), %al
    cmpb $'&', %al                     # Check for end of unit
    je unit_done
    
    movb %al, (%rdx, %r11)            # Copy character to unit buffer
    incq %r10
    incq %r11
    jmp copy_unit

unit_done:
    movb $0, (%rdx, %r11)             # Null terminate unit string
    
    # Skip "&value:"
    addq $7, %r10                      # Skip "&value:"
    
    # Extract value
    xor %r12d, %r12d                   # Clear value accumulator
extract_value:
    movb (%rdi, %r10), %al
    cmpb $'#', %al                     # Check for end marker
    je value_done
    testb %al, %al                     # Check for end of string
    je value_done
    
    # Convert ASCII to number
    subb $'0', %al
    cmpb $9, %al                       # Verify it's a valid digit
    ja error
    
    # Multiply current value by 10 and add new digit
    imull $10, %r12d
    movzbl %al, %eax                   # Zero extend AL to EAX
    addl %eax, %r12d
    
    incq %r10
    jmp extract_value

value_done:
    movl %r12d, (%rcx)                 # Store final value
    movq $1, %rax                      # Return success
    jmp cleanup

error:
    xor %rax, %rax                     # Return 0
    movb $0, (%rdx)                    # Clear unit string
    movl $0, (%rcx)                    # Clear value

cleanup:
    # Restore registers
    popq %r15
    popq %r14
    popq %r13
    popq %r12
    popq %rbx
    
    # Epilogue
    movq %rbp, %rsp
    popq %rbp
    ret

.section .rodata
temp_str:
    .string "TEMP"
hum_str:
    .string "HUM"
