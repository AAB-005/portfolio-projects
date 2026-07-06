.data
	promptN:       .asciiz "Enter number of elements (n): "
	promptValues:  .asciiz "Enter value: "
	newline:       .asciiz "\n"
	space:         .asciiz " "
	sumMsg:        .asciiz "\nSum = "
	avgMsg:        .asciiz "\nAverage = "

	# Reserve space for up to 100 doubles (100 * 8 bytes)
	.align 3 # To align every 8 bytes (2^3) since I'm dealing with doubles
	array: .space 800 # Since 1 double = 8 bytes
	sum: .double 0.0 # initialized to double value 0.0 

.text
.globl main

#########################################
# main
# - reads n
# - reads n double values into array
# - calls sort_desc, print_array, sum_avg
#########################################
main:
	# Prompt for n
	la   $a0, promptN
	li   $v0, 4 # print string
	syscall

	li   $v0, 5 # read int
	syscall
	move $s0, $v0 # s0 = n

	la   $s1, array # s1 = base address of array

	# Read n doubles into array
	li   $t0, 0 # i = 0

read_loop:
	beq  $t0, $s0, read_done

	# Prompt for values
	la   $a0, promptValues
	li   $v0, 4
	syscall
	
	li   $v0, 7 # read double
	syscall # result in $f0

	# Compute address: array + i*8
	sll  $t1, $t0, 3 # t1 = i * 8
	add  $t2, $s1, $t1 # t2 = base + i*8
	
	s.d  $f0, 0($t2) # store double

	addi $t0, $t0, 1
	j    read_loop

read_done:
	# Call sort_desc(array, n)
	la   $a0, array
	move $a1, $s0
	jal  sort_desc

	# Call print_array(array, n)
	la   $a0, array
	move $a1, $s0
	jal  print_array

	# Call sum_avg(array, n)
	la   $a0, array
	move $a1, $s0
	jal  sum_avg

	# Exit
	li   $v0, 10
	syscall

#################################
# sort_desc
# Input:
#   a0 = base address of array
#   a1 = n (number of elements)
# Bubble sort in descending order
#################################
sort_desc:
	# "Push" values on the stack
	addi $sp, $sp, -16
	sw   $ra, 12($sp)
	sw   $s0, 8($sp)
	sw   $s1, 4($sp)
	sw   $s2, 0($sp)

	move $s0, $a0 # s0 = base address
	move $s1, $a1 # s1 = n

	li   $t0, 0 # i = 0 (outer loop index)
 
outer_loop:
	addi $t1, $s1, -1 # t1 = n - 1
	slt  $t2, $t0, $t1 # t2 = (i < n-1) ? 1 : 0
	beq  $t2, $zero, sort_end

	li   $t1, 0 # j = 0 (inner loop index)

	inner_loop:
    		# limit = n - 1 - i
    		addi $t2, $s1, -1 # t2 = n - 1
    		sub  $t2, $t2, $t0 # t2 = n - 1 - i
    		slt  $t3, $t1, $t2 # t3 = (j < n-1-i)
    		beq  $t3, $zero, outer_next

    		# Address of A[j]
    		sll  $t4, $t1, 3 # t4 = j * 8
    		add  $t4, $t4, $s0 # t4 = base + j*8

    		# Address of A[j+1]
    		addi $t5, $t4, 8 # t5 = base + (j+1)*8

    		# Load A[j] into f0, A[j+1] into f2
    		l.d  $f0, 0($t4)
    		l.d  $f2, 0($t5)

    		# If A[j] < A[j+1] then swap (Descending order)
    		c.lt.d $f0, $f2
    		bc1f   no_swap # if NOT (A[j] < A[j+1]), skip swap

    		# swap: 
    		# first temp = A[j]  
    		# then A[j] = A[j+1]
    		# and finally A[j+1] = temp
    		mov.d $f4, $f0 # temp = A[j]
    		s.d   $f2, 0($t4) # A[j] = A[j+1]
    		s.d   $f4, 0($t5) # A[j+1] = temp
		
		# Since in cases i will do j++, I just 
		# put both the counter and the jump 
		# under the no_swap label
		no_swap:
    			addi $t1, $t1, 1 # j++
    			j    inner_loop

outer_next:
	addi $t0, $t0, 1 # i++
	j    outer_loop

sort_end:
	# "Pop" values from stack
	lw   $s2, 0($sp)
	lw   $s1, 4($sp)
	lw   $s0, 8($sp)
	lw   $ra, 12($sp)
	addi $sp, $sp, 16
	jr   $ra

#######################################################
# print_array
# Input:
#   a0 = base address of array
#   a1 = n
# Prints all doubles separated by spaces, then newline.
#######################################################
print_array:
	# "Push" values on the stack
	addi $sp, $sp, -12
	sw   $ra, 8($sp)
	sw   $s0, 4($sp)
	sw   $s1, 0($sp)

	move $s0, $a0 # s0 = base
	move $s1, $a1 # s1 = n

	li   $t0, 0 # i = 0

print_loop:
	beq  $t0, $s1, print_end
	# print double value
	sll  $t1, $t0, 3 # t1 = i * 8
	add  $t2, $s0, $t1 # t2 = base + i*8

	l.d  $f12, 0($t2) # argument to print double

	li   $v0, 3 
	syscall

	# print a space
	la   $a0, space
	li   $v0, 4
	syscall

	addi $t0, $t0, 1
	j    print_loop

print_end:
	# print newline
	la   $a0, newline
	li   $v0, 4
	syscall

	# "Pop" values from stack
	lw   $s1, 0($sp)
	lw   $s0, 4($sp)
	lw   $ra, 8($sp)
	addi $sp, $sp, 12
	jr   $ra

########################################
# sum_avg
# Input:
#   a0 = base address of array
#   a1 = n
# Computes sum and average, prints both.
########################################
sum_avg:
	# "Push" values on the stack
	addi $sp, $sp, -16
	sw   $ra, 12($sp)
	sw   $s0, 8($sp)
	sw   $s1, 4($sp)
	sw   $s2, 0($sp)

	move $s0, $a0 # s0 = base
	move $s1, $a1 # s1 = n

	# sum = 0.0
	l.d  $f0, sum # f0 = sum

	li   $t0, 0 # i = 0

sum_loop:
	beq  $t0, $s1, sum_done

	sll  $t1, $t0, 3 # t1 = i * 8
	add  $t2, $s0, $t1 # t2 = base + i*8
	l.d  $f2, 0($t2) # f2 = A[i]

	add.d $f0, $f0, $f2 # sum += A[i]

	addi $t0, $t0, 1
	j    sum_loop

sum_done:
	# Print "Sum = "
	la   $a0, sumMsg
	li   $v0, 4
	syscall

	# Print sum (f0)
	mov.d $f12, $f0
	li   $v0, 3
	syscall

	# average = sum / n
	mtc1 $s1, $f4 # move integer n to f4
	cvt.d.w $f4, $f4 # convert to double
	div.d $f6, $f0, $f4 # f6 = sum / n
	
	# Print "Average = "
	la   $a0, avgMsg
	li   $v0, 4
	syscall

	# Print average (f6)
	mov.d $f12, $f6
	li   $v0, 3
	syscall

	# newline
	la   $a0, newline
	li   $v0, 4
	syscall

	# "Pop" values from stack
	lw   $s2, 0($sp)
	lw   $s1, 4($sp)
	lw   $s0, 8($sp)
	lw   $ra, 12($sp)
	addi $sp, $sp, 16
	jr   $ra
