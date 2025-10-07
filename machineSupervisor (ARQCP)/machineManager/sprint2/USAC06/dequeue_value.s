.section .text
    .global dequeue_value

dequeue_value:
    # ---Prologue---
    pushq %rbp           
    movq %rsp, %rbp      
               

    movl $0, %eax

    cmpl $1, %esi
    jl queue_empty

    movl (%rdx), %r9d
    cmpl %r9d, (%rcx)
    je queue_empty

    movl (%rdi, %r9, 4), %r9d
    movl %r9d, (%r8)

    incl (%rdx)

    movl $1, %eax

queue_empty:
    # ---Epilogue---
    movq %rbp , % rsp 
    popq % rbp           
    ret
