# Module 2 Assignment: Packages, Interfaces, Lambdas & Exceptions (Java)

Solutions to all 10 questions from the Module 2 assignment. Every program compiles
cleanly with `javac` and has been run to confirm correct output.

## How to run

Most files are standalone — just compile and run directly:
```bash
javac <filename>.java
java <ClassNameWithoutExtension>
```

**Q1 and Q2 use real Java packages**, so they need to be compiled from their
respective folders (which contain the actual `utilities/` and `shapes/` package directories):
```bash
cd 01_Packages/Q1_MathUtilsPackage
javac utilities/MathUtils.java Q1_Demo.java
java Q1_Demo
```
```bash
cd 01_Packages/Q2_ShapesPackage
javac shapes/*.java Q2_Demo.java
java Q2_Demo
```

## Structure

| Folder | Topic | Questions |
|---|---|---|
| `01_Packages` | Defining/importing packages, `ArrayList` | Q1–Q3 |
| `02_Interfaces_Lambda` | Functional interfaces, lambda expressions, method references | Q4–Q6 |
| `03_Exceptions` | try-catch-finally, custom exceptions, logging, `throw`/`throws` | Q7–Q10 |

## Notes

- All programs compiled and run with OpenJDK 21.
- Q9 writes a log entry to `invalid_age.log` using `java.util.logging` (the file
  is generated at runtime and isn't checked into the repo).
- The original assignment brief is included as `Module_2_-_Assignment.docx`.
