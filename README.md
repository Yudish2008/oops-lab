# oops-lab

Object-Oriented Programming lab record.

| | |
|---|---|
| **Student** | Yudish R |
| **Register No.** | 2117250020529 |
| **Department** | CSE |
| **College** | Rajalakshmi Institute of Technology |

## Experiment 1: Sum of numbers from 1 to N

[`exp1/Student.java`](exp1/Student.java) reads a limit `N` and prints the sum of the numbers from 1 to `N`. It rejects negative input.

### Run

Requires JDK 8 or later.

```bash
cd exp1
javac Student.java
java Student
```

### Output (real run)

Input `10`:

```
Enter the limit:
Sum from 1 to 10 is:55
----------------------------
Name: YUDISH R
Reg. no: 2117250020529
Department: CSE
College: Rajalakshmi Institute of Technology
----------------------------
```

Input `-5`:

```
Enter the limit:
Invalid input:N cannot be negative
----------------------------
Name: YUDISH R
Reg. no: 2117250020529
Department: CSE
College: Rajalakshmi Institute of Technology
----------------------------
```

## Attribution

Adapted from `expt1/sum.java` in [yokeshwaranarunachalam/oop-lab](https://github.com/yokeshwaranarunachalam/oop-lab). That repository has no licence file. The code has been customised with my details, and the original author's personal details have been removed.
