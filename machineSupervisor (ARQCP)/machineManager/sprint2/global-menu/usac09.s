.section .text
.global sort_array

# Function: sort_array
# Parameters:
#   %rdi: Pointer to the array (vec)
#   %esi: Length of the array (num)
#   %dl: Order flag (1 = ascending, 0 = descending)
# Returns:
#   %eax: 1 if successful, 0 if failure (e.g., length = 0)

sort_array:
    # Initialize return value to 0 (failure)
    movl $0, %eax

    # Check if length (num) is 0; if so, return failure
    cmpl %esi, %eax
    je fail

# Outer loop: Iterate through each element of the array
outer_loop:
    cmpl %esi, %eax              # Check if we’ve reached the end of the array
    jge end                      # If outer loop index >= num, sorting is complete

    movslq %eax, %r10            # Convert index (eax) to 64-bit for addressing
    movl (%rdi, %r10, 4), %ecx   # Load vec[outer_index] into %ecx
    movl %eax, %r8d              # Initialize inner loop index (r8d = outer_index + 1)
    addl $1, %r8d                # Increment to start inner loop

# Inner loop: Compare and potentially swap elements
inner_loop:
    cmpl %esi, %r8d              # Check if inner loop index >= num
    jge advance_outer            # If yes, move to the next outer loop iteration

    movslq %r8d, %r11            # Convert inner index (r8d) to 64-bit for addressing
    movl (%rdi, %r11, 4), %r9d   # Load vec[inner_index] into %r9d

    # Check order flag (ascending or descending)
    cmpb $1, %dl                 # Compare order flag with 1 (ascending)
    je ascending_check           # If order == 1, jump to ascending check

    # Descending order: Check if vec[outer_index] < vec[inner_index]
    cmpl %ecx, %r9d              # Compare vec[outer_index] with vec[inner_index]
    jg swap_descending           # If vec[outer_index] < vec[inner_index], swap

no_swap:
    incl %r8d                    # Increment inner loop index
    jmp inner_loop               # Continue inner loop

swap_descending:
    movl %ecx, (%rdi, %r11, 4)   # vec[inner_index] = vec[outer_index]
    movl %r9d, (%rdi, %r10, 4)   # vec[outer_index] = vec[inner_index]
    movl %r9d, %ecx              # Update vec[outer_index] value in %ecx
    jmp inner_loop               # Continue inner loop

ascending_check:
    # Ascending order: Check if vec[outer_index] > vec[inner_index]
    cmpl %ecx, %r9d              # Compare vec[outer_index] with vec[inner_index]
    jl swap_ascending            # If vec[outer_index] > vec[inner_index], swap
    jmp no_swap                  # Otherwise, continue to next inner iteration

swap_ascending:
    movl %ecx, (%rdi, %r11, 4)   # vec[inner_index] = vec[outer_index]
    movl %r9d, (%rdi, %r10, 4)   # vec[outer_index] = vec[inner_index]
    movl %r9d, %ecx              # Update vec[outer_index] value in %ecx
    jmp inner_loop               # Continue inner loop

# Move to the next element in the outer loop
advance_outer:
    incl %eax                    # Increment outer loop index
    jmp outer_loop               # Continue outer loop

# Sorting complete, return 1
end:
    movl $1, %eax                # Set return value to 1 (success)
    ret

# Failure case: Return zero
fail:
    ret
