
.section .text
.global move_n_to_array

move_n_to_array:
    # Load head and tail values and calculate the number of available elements
    movl (%rcx), %eax           # Load *head in %eax
    subl (%rdx), %eax           # %eax = head - tail
    addl %esi, %eax             # %eax = head - tail + length

    # Calculate the number of elements available by adjusting the module manually
    cmpl %esi, %eax             # Check if %eax >= length
    jb no_adjustment            # If %eax < length, skip the setting
    subl %esi, %eax             # If %eax >= length, adjust by modulus: %eax -= length

no_adjustment:
    # Check that there are at least ‘n’ elements available to move
    cmpl %r8d, %eax             # Compare the number of elements (%eax) with ‘n’ (%r8d)
    jl not_enough_elements      # If %eax < %r8d, go to failure (not enough elements)

    # Start moving ‘n’ elements from the buffer to the array
    movl (%rdx), %r10d          # Load *tail in %r10d (start position for reading)
    movl $0, %ecx               # Zero %ecx to use it as a loop counter

move_loop:
    cmpl %r8d, %ecx             # Check if we have already moved ‘n’ elements
    jge move_done               # If %ecx >= %r8d, exit the loop

    # Move buffer[tail] to array[i]
    movl (%rdi, %r10, 4), %eax  # Load buffer[tail] into %eax
    movl %eax, (%r9, %rcx, 4)   # Write %eax to array[i]

    # Incrementally and circularly update the tail
    incl %r10d                  # tail++
    cmpl %esi, %r10d            # If tail == length
    jb skip_reset_tail          # If tail < length, skip the reset
    movl $0, %r10d              # Reset tail to 0

skip_reset_tail:
    incl %ecx                   # Increment counter (i++)
    jmp move_loop               # Repeat the loop

move_done:
    # Update *tail with the new tail value
    movl %r10d, (%rdx)          # Save the nw tail in *tail

    # Retorn success (1)
    movl $1, %eax
    ret

not_enough_elements:
    # Return failure (0) if there are not enough elements
    movl $0, %eax               # %eax = 0
    ret
