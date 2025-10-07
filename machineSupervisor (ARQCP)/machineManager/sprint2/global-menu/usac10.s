.section .text
.global median
median:
    # Check if vector is NULL
    testq %rdi, %rdi
    jz fail
    
    # Check if length <= 0
    cmpl $0, %esi
    jle fail
    
    # Check if me pointer is NULL
    testq %rdx, %rdx
    jz fail
    
    # Save registers we need to preserve
    pushq %rbp
    movq %rsp, %rbp
    pushq %rbx            
    pushq %r12
    pushq %r13
    
    # Save parameters to preserved registers
    movq %rdi, %r12      # Save array pointer
    movq %rdx, %r13      # Save me pointer
    movl %esi, %ebx      # Save length
    
    # Call sort_array 
    movb $1, %dl         
    call sort_array
    
    # Check if sort was successful
    cmpl $1, %eax
    jne cleanup_fail
    
    # Calculate median position
    movl %ebx, %eax      # Get length
    movl $2, %ecx
    cdq                  
    idivl %ecx          # length/2
    
    # Check if length is odd or even
    testl $1, %ebx
    jz even_length
    
odd_length:
    movslq %eax, %rcx
    movl (%r12, %rcx, 4), %edx
    movl %edx, (%r13)
    jmp success

even_length:
    movslq %eax, %rcx
    movl (%r12, %rcx, 4), %edx    # Get higher middle element
    decq %rcx
    movl (%r12, %rcx, 4), %ecx    # Get lower middle element
    addl %edx, %ecx               # Add both middle elements
    
    # Handle rounding for negative numbers
    movl %ecx, %eax
    cdq                     
    movl $2, %ecx
    idivl %ecx             # Divide by 2
    
    # Check if we need to round down for negative numbers
    testl %edx, %edx       
    jz store_result        
    testl %eax, %eax       
    jns store_result       
    decl %eax              

store_result:
    movl %eax, (%r13)      # Store final result

success:
    movl $1, %eax
    jmp cleanup_success

fail:
    xorl %eax, %eax
    ret

cleanup_fail:
    xorl %eax, %eax
    jmp cleanup_success

cleanup_success:
    popq %r13
    popq %r12
    popq %rbx
    movq %rbp, %rsp
    popq %rbp
    ret