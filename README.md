# oops-lab

Object-Oriented Programming lab record.

| | |
|---|---|
| **Student** | Yudish R |
| **Register No.** | 2117250020529 |

## Experiments

| Exp | Folder | Main file(s) | Topic | Status |
|---|---|---|---|---|
| 1 | [exp1](exp1) | `Student.java` | Sum of numbers from 1 to N | Compiled and run |
| 2 | [exp2](exp2) | `Primenumber.java` | Prime check and primes in a range | Compiled and run |
| 5 | [exp5](exp5) | `Main11.java` | Banking with an interface (deposit/withdraw) | Compiled |
| 7 | [exp7](exp7) | `Main11.java` | Exception handling (division) | Compiled and run |
| 8 | [exp8](exp8) | `Main811.java` | Multithreading (race between two runners) | Compiled and run |
| 9 | [exp9](exp9) | `Main.java` | Generic binary tree traversal | Compiled and run |
| 10 | [exp10](exp10) | `Main11.java`, `Main11A.java` | Socket server and client | Compiled |
| 11 | [exp11](exp11) | `Main11.java` | JDBC database access | Compiled (needs MySQL) |
| 12 | [exp12](exp12) | `RemoteInterface.java`, `RMIServer.java`, `RMIClient.java` | Java RMI | Compiled |
| 13 | [exp13](exp13) | `Main4.java` | Swing GUI | Compiled |
| 14 | [exp14](exp14) | `BasicMediaPlayer.java` | JavaFX media player | Not compiled (needs JavaFX) |
| 15 | [exp15](exp15) | `RealTimeDataVisualizer.java` | JavaFX real-time chart | Not compiled (needs JavaFX) |

Experiments 3, 4, 6 are not in the source repository.

## How to run

Requires JDK 8 or later. Each folder is self-contained (no packages):

```bash
cd exp1
javac *.java
java Student
```

Replace `Student` with the main class from the table above.

- **Exp 10:** start the server (`Main11`) first, then run `Main11A` in another terminal.
- **Exp 11:** needs a MySQL server and the MySQL JDBC driver on the classpath.
- **Exp 12:** start `RMIServer` first, then `RMIClient`.
- **Exp 14 and 15:** need JavaFX, for example `javac --module-path <javafx-lib> --add-modules javafx.controls,javafx.media *.java`, and the same flags with `java`.

## Sample output (real runs)

Exp 1, input `10`:

```
Enter the limit:
Sum from 1 to 10 is:55
----------------------------
Name: YUDISH R
Reg. no: 2117250020529
----------------------------
```

Exp 2, input `10 30`:

```
Prime numbers between 10 and 30: 11 13 17 19 23 29
----------------------------
Name: YUDISH R
Reg. no: 2117250020529
----------------------------
```

## Attribution

Adapted from [yokeshwaranarunachalam/oop-lab](https://github.com/yokeshwaranarunachalam/oop-lab). That repository has no licence file. The code has been customised with my details, and the original author's personal details have been removed.
