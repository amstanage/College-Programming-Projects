	.section	.rodata
	.int_wformat: .string "%d\n"
	.float_wformat: .string "%f\n"
	.str_wformat: .string "%s\n"
	.int_rformat: .string "%d"
	.float_rformat: .string "%f"
	.comm _gp, 4, 4
.string_const0: .string "You should not reach here"
	.text
	.globl t
	.type t,@function
t:	nop
	pushq %rbp
	movq %rsp, %rbp
	subq $16, %rsp
	pushq %rbx
	pushq %r12
	pushq %r13
	pushq %r14
	pushq %r15
	subq $8, %rsp
	movq $_gp,%rbx
	addq $0, %rbx
	call foo
	movl %eax, %ecx
	movl %ecx, (%rbx)
	movl $6, %ebx
	movq %rbp, %rcx
	addq $-4, %rcx
	movslq %ebx, %rbx
	imulq $-4, %rbx
	addq %rbx, %rcx
	movl $.int_rformat, %edi
	movl %ecx, %esi
	movl $0, %eax
	call scanf
	movl $7, %ebx
	movq %rbp, %rcx
	addq $-4, %rcx
	movslq %ebx, %rbx
	imulq $-4, %rbx
	addq %rbx, %rcx
	movl $.int_rformat, %edi
	movl %ecx, %esi
	movl $0, %eax
	call scanf
	movq $_gp,%rbx
	addq $0, %rbx
	movl (%rbx), %ecx
	movl %ecx, %eax
	addq $8, %rsp
	popq %r15
	popq %r14
	popq %r13
	popq %r12
	popq %rbx
	leave
	ret
	.globl main
	.type main,@function
main:	nop
	pushq %rbp
	movq %rsp, %rbp
	subq $0, %rsp
	pushq %rbx
	pushq %r12
	pushq %r13
	pushq %r14
	pushq %r15
	subq $8, %rsp
	movq $_gp,%rbx
	addq $0, %rbx
	call t
	movl %eax, %ecx
	movl %ecx, (%rbx)
	movl $.string_const0, %ebx
	movl %ebx, %esi
	movl $0, %eax
	movl $.str_wformat, %edi
	call printf
	addq $8, %rsp
	popq %r15
	popq %r14
	popq %r13
	popq %r12
	popq %rbx
	leave
	ret
