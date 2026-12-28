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

## Screenshots (Eclipse IDE)

Captured from real runs in Eclipse IDE.

### exp1 (10 screenshots)

![exp1 tc1](exp1/screenshots/tc1.png)
![exp1 tc2](exp1/screenshots/tc2.png)
![exp1 tc3](exp1/screenshots/tc3.png)
![exp1 tc4](exp1/screenshots/tc4.png)
![exp1 tc5](exp1/screenshots/tc5.png)
![exp1 tc6](exp1/screenshots/tc6.png)
![exp1 tc7](exp1/screenshots/tc7.png)
![exp1 tc8](exp1/screenshots/tc8.png)
![exp1 tc9](exp1/screenshots/tc9.png)
![exp1 tc10](exp1/screenshots/tc10.png)

### exp2 (10 screenshots)

![exp2 tc1](exp2/screenshots/tc1.png)
![exp2 tc2](exp2/screenshots/tc2.png)
![exp2 tc3](exp2/screenshots/tc3.png)
![exp2 tc4](exp2/screenshots/tc4.png)
![exp2 tc5](exp2/screenshots/tc5.png)
![exp2 tc6](exp2/screenshots/tc6.png)
![exp2 tc7](exp2/screenshots/tc7.png)
![exp2 tc8](exp2/screenshots/tc8.png)
![exp2 tc9](exp2/screenshots/tc9.png)
![exp2 tc10](exp2/screenshots/tc10.png)

### exp5 (10 screenshots)

![exp5 tc1](exp5/screenshots/tc1.png)
![exp5 tc2](exp5/screenshots/tc2.png)
![exp5 tc3](exp5/screenshots/tc3.png)
![exp5 tc4](exp5/screenshots/tc4.png)
![exp5 tc5](exp5/screenshots/tc5.png)
![exp5 tc6](exp5/screenshots/tc6.png)
![exp5 tc7](exp5/screenshots/tc7.png)
![exp5 tc8](exp5/screenshots/tc8.png)
![exp5 tc9](exp5/screenshots/tc9.png)
![exp5 tc10](exp5/screenshots/tc10.png)

### exp7 (10 screenshots)

![exp7 tc1](exp7/screenshots/tc1.png)
![exp7 tc2](exp7/screenshots/tc2.png)
![exp7 tc3](exp7/screenshots/tc3.png)
![exp7 tc4](exp7/screenshots/tc4.png)
![exp7 tc5](exp7/screenshots/tc5.png)
![exp7 tc6](exp7/screenshots/tc6.png)
![exp7 tc7](exp7/screenshots/tc7.png)
![exp7 tc8](exp7/screenshots/tc8.png)
![exp7 tc9](exp7/screenshots/tc9.png)
![exp7 tc10](exp7/screenshots/tc10.png)

### exp8 (10 screenshots)

![exp8 tc1](exp8/screenshots/tc1.png)
![exp8 tc2](exp8/screenshots/tc2.png)
![exp8 tc3](exp8/screenshots/tc3.png)
![exp8 tc4](exp8/screenshots/tc4.png)
![exp8 tc5](exp8/screenshots/tc5.png)
![exp8 tc6](exp8/screenshots/tc6.png)
![exp8 tc7](exp8/screenshots/tc7.png)
![exp8 tc8](exp8/screenshots/tc8.png)
![exp8 tc9](exp8/screenshots/tc9.png)
![exp8 tc10](exp8/screenshots/tc10.png)

### exp9 (10 screenshots)

![exp9 tc1](exp9/screenshots/tc1.png)
![exp9 tc2](exp9/screenshots/tc2.png)
![exp9 tc3](exp9/screenshots/tc3.png)
![exp9 tc4](exp9/screenshots/tc4.png)
![exp9 tc5](exp9/screenshots/tc5.png)
![exp9 tc6](exp9/screenshots/tc6.png)
![exp9 tc7](exp9/screenshots/tc7.png)
![exp9 tc8](exp9/screenshots/tc8.png)
![exp9 tc9](exp9/screenshots/tc9.png)
![exp9 tc10](exp9/screenshots/tc10.png)

### exp10 (10 screenshots)

![exp10 tc1_server](exp10/screenshots/tc1_server.png)
![exp10 tc2_server](exp10/screenshots/tc2_server.png)
![exp10 tc3_server](exp10/screenshots/tc3_server.png)
![exp10 tc4_server](exp10/screenshots/tc4_server.png)
![exp10 tc5_server](exp10/screenshots/tc5_server.png)
![exp10 tc6_client](exp10/screenshots/tc6_client.png)
![exp10 tc7_client](exp10/screenshots/tc7_client.png)
![exp10 tc8_client](exp10/screenshots/tc8_client.png)
![exp10 tc9_client](exp10/screenshots/tc9_client.png)
![exp10 tc10_client](exp10/screenshots/tc10_client.png)

### exp12 (10 screenshots)

![exp12 tc1_server](exp12/screenshots/tc1_server.png)
![exp12 tc2_client](exp12/screenshots/tc2_client.png)
![exp12 tc3_client](exp12/screenshots/tc3_client.png)
![exp12 tc4_client](exp12/screenshots/tc4_client.png)
![exp12 tc5_client](exp12/screenshots/tc5_client.png)
![exp12 tc6_client](exp12/screenshots/tc6_client.png)
![exp12 tc7_client](exp12/screenshots/tc7_client.png)
![exp12 tc8_client](exp12/screenshots/tc8_client.png)
![exp12 tc9_client](exp12/screenshots/tc9_client.png)
![exp12 tc10_client](exp12/screenshots/tc10_client.png)

### exp13 (10 screenshots)

![exp13 tc1_window](exp13/screenshots/tc1_window.png)
![exp13 tc2](exp13/screenshots/tc2.png)
![exp13 tc3](exp13/screenshots/tc3.png)
![exp13 tc4](exp13/screenshots/tc4.png)
![exp13 tc5](exp13/screenshots/tc5.png)
![exp13 tc6](exp13/screenshots/tc6.png)
![exp13 tc7](exp13/screenshots/tc7.png)
![exp13 tc8](exp13/screenshots/tc8.png)
![exp13 tc9](exp13/screenshots/tc9.png)
![exp13 tc10](exp13/screenshots/tc10.png)


## Attribution

Adapted from [yokeshwaranarunachalam/oop-lab](https://github.com/yokeshwaranarunachalam/oop-lab). That repository has no licence file. The code has been customised with my details, and the original author's personal details have been removed.
