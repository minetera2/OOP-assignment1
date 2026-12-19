# Object-Oriented Programming - Assignment 1

**Barcode:** 261714
**Instructor:** Alexey Fedenko

A console Java program that assigns gym lockers to students.

## Classes

- `src/Student.java` - a student's name and bag size.
- `src/Locker.java` - one locker, its owner and its empty space.
- `src/LockerRoom.java` - the array of lockers, putting and taking bags, search, status and report.
- `src/Main.java` - reads the commands, creates objects, calls their methods and prints the results.

All fields are private. The rules are inside the classes. The program uses only arrays and the Java standard library (no collections, no external libraries).

## Run

From the repository root:

```bash
javac -d out src/*.java
java -cp out Main
```

The first line is the number of lockers, the second line is their sizes. Then one command per line:

```text
put <name> <size>
take <name>
where <name>
status
report
barcode <6 digits>
```

## Example

```text
6
10 20 20 30 50 80
put Aliya 15
put Dias 25
put Erlan 18
where Dias
report
```

## Task 4

The command `barcode 261714` runs the scenario for my barcode and prints the report. The last line is:

```text
Occupied volume: 210 l (bags 145 l, empty 65 l)
```
