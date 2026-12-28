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

Experiments 3, 4, 6 are not in the source repository. Experiments 11, 14 and 15 have no screenshots yet (they need MySQL / JavaFX).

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

## Screenshots

Captured from real runs of each program. The input values are shown at the top of each console window.

### exp1

![exp1 output1_valid](exp1/screenshots/output1_valid.png)

![exp1 output2_negative](exp1/screenshots/output2_negative.png)

### exp2

![exp2 output1_single](exp2/screenshots/output1_single.png)

![exp2 output2_range](exp2/screenshots/output2_range.png)

### exp5

![exp5 output1_banking](exp5/screenshots/output1_banking.png)

### exp7

![exp7 output1_quotient](exp7/screenshots/output1_quotient.png)

![exp7 output2_divide_by_zero](exp7/screenshots/output2_divide_by_zero.png)

### exp8

![exp8 output1_race](exp8/screenshots/output1_race.png)

### exp9

![exp9 output1_level_order](exp9/screenshots/output1_level_order.png)

### exp10

![exp10 output1_server](exp10/screenshots/output1_server.png)

![exp10 output2_client](exp10/screenshots/output2_client.png)

### exp12

![exp12 output1_server](exp12/screenshots/output1_server.png)

![exp12 output2_client](exp12/screenshots/output2_client.png)

### exp13

![exp13 output1_window](exp13/screenshots/output1_window.png)


## Attribution

Adapted from [yokeshwaranarunachalam/oop-lab](https://github.com/yokeshwaranarunachalam/oop-lab). That repository has no licence file. The code has been customised with my details, and the original author's personal details have been removed.
